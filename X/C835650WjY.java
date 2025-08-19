package X;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WjY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C835650WjY extends FrameLayout {
    public Map<Integer, View> a;
    public float b;
    public float c;
    public float d;
    public float e;

    public final void setCount(int i) {
        if (i <= 3) {
            return;
        }
        LIZ(R.id.e9d).setVisibility(0);
        ((TextView) LIZ(R.id.trq)).setText(String.valueOf(i));
    }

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.u.ui.PoiUgcPhotoItemView", "com_ss_android_ugc_aweme_poi_ugc_ui_PoiUgcPhotoItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C835650WjY(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.b = C1300104w8.LIZ(context, 4.0f);
        this.c = C1300104w8.LIZ(context, 4.0f);
        this.d = C1300104w8.LIZ(context, 4.0f);
        this.e = C1300104w8.LIZ(context, 4.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d294a, this, true);
        LIZ(R.id.e9d).setBackground(DrawableDslKt.shapeDrawable(AFLambdaS359S0000000_7.get$arr$(352)));
    }

    public final void LIZIZ(C2226408h9 c2226408h9, UrlModel url) {
        String strLJFF;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        C1IWJ c1iwj;
        C1IWJ c1iwj2;
        Intrinsics.checkNotNullParameter(url, "url");
        String strLJFF2 = null;
        if (c2226408h9 != null && (c1iwj2 = c2226408h9.LIZJ) != null) {
            strLJFF = c1iwj2.LJFF();
        } else {
            strLJFF = null;
        }
        if (!TextUtils.isEmpty(strLJFF)) {
            if (c2226408h9 != null && (c1iwj = c2226408h9.LIZJ) != null) {
                strLJFF2 = c1iwj.LJFF();
            }
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = C0W7D.LIZ(strLJFF2);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060040);
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(url));
        lightenImageRequestBuilderLoad.with(getContext());
        lightenImageRequestBuilderLoad.callerId("poi_ugc_flow_feed_photo");
        lightenImageRequestBuilderLoad.LJIIZILJ = new ColorDrawable(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        builderNewBuilder.LJFF = new C1892540zEv(this.b, this.c, this.d, this.e);
        lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
        lightenImageRequestBuilderLoad.into((ISmartImageView) LIZ(R.id.s_v_res_0x7f0a7f18));
        lightenImageRequestBuilderLoad.display();
    }
}
