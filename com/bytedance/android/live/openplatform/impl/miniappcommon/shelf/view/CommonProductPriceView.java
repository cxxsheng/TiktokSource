package com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductPriceInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes34.dex */
public final class CommonProductPriceView extends LinearLayout {
    public Map<Integer, View> a;

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min26.she.v.CommonProductPriceView", "com_bytedance_android_live_openplatform_impl_miniappcommon_shelf_view_CommonProductPriceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(ProductPriceInfo priceInfo) {
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(priceInfo, "priceInfo");
        String str = priceInfo.c;
        boolean z4 = false;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            UtilityKotlinExtentionsKt.LJIJI(LIZ(R.id.fg0));
        } else {
            ((TextView) LIZ(R.id.fg0)).setText(priceInfo.c);
            UtilityKotlinExtentionsKt.LJIL(LIZ(R.id.fg0));
        }
        String str2 = priceInfo.d;
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            UtilityKotlinExtentionsKt.LJIJI(LIZ(R.id.fg1));
        } else {
            ((TextView) LIZ(R.id.fg1)).setText(priceInfo.d);
            UtilityKotlinExtentionsKt.LJIL(LIZ(R.id.fg1));
        }
        String str3 = priceInfo.b;
        if (str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z3) {
            UtilityKotlinExtentionsKt.LJIJI(LIZ(R.id.fgz));
            UtilityKotlinExtentionsKt.LJIJI(LIZ(R.id.fgy));
        } else {
            String str4 = priceInfo.b;
            Intrinsics.checkNotNull(str4);
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str4, new String[]{"."}, false, 0, 6, (Object) null);
            if (listSplit$default.size() == 1) {
                UtilityKotlinExtentionsKt.LJIJI(LIZ(R.id.fgy));
            } else {
                TextView textView = (TextView) LIZ(R.id.fgy);
                StringBuilder sb = StringBuilderCache.get();
                sb.append('.');
                sb.append((String) listSplit$default.get(1));
                textView.setText(StringBuilderCache.release(sb));
                UtilityKotlinExtentionsKt.LJIL(LIZ(R.id.fgy));
            }
            ((TextView) LIZ(R.id.fgz)).setText((CharSequence) listSplit$default.get(0));
            UtilityKotlinExtentionsKt.LJIL(LIZ(R.id.fgz));
            UtilityKotlinExtentionsKt.LJIL(LIZ(R.id.ri7));
        }
        String str5 = priceInfo.a;
        if (str5 == null || StringsKt__StringsKt.isBlank(str5)) {
            z4 = true;
        }
        if (z4) {
            UtilityKotlinExtentionsKt.LJIJI(LIZ(R.id.sq1));
            return;
        }
        ((TextView) LIZ(R.id.sq1)).setText("¥" + priceInfo.a);
        ((TextView) LIZ(R.id.sq1)).getPaint().setFlags(17);
        UtilityKotlinExtentionsKt.LJIL(LIZ(R.id.sq1));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonProductPriceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3f7e, this);
    }
}
