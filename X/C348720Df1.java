package X;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.impl.sku.SkuViewModel;
import com.bytedance.android.ec.common.impl.sku.model.SkuInfoVO;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.ec.model.sku.TradeModeComponent;
import com.bytedance.android.ec.model.sku.TradeModeSelection;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Df1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C348720Df1 extends FrameLayout {
    public final SkuViewModel a;
    public final View b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final View f;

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
                CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.v.SkuTradeModeItemView", "com_bytedance_android_ec_common_impl_sku_view_SkuTradeModeItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setItemSelectBackground(boolean z) {
        if (z) {
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF3B52");
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(DimensUtilKt.getDpFloat(4));
            gradientDrawable.setColor(C349340Dg1.LIZ(0.05f, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor));
            gradientDrawable.setStroke(com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(1), C349340Dg1.LIZ(0.5f, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor));
            this.f.setBackgroundDrawable(gradientDrawable);
        } else {
            this.f.setBackgroundResource(R.drawable.__res_0x7f085a9d);
        }
        this.f.setSelected(z);
    }

    private final void setSelectedStatus(boolean z) {
        if (!z) {
            TextView textView = this.c;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setTextColor(PluginResourcesKt.color(context, R.color.__res_0x7f061928));
            this.c.setTypeface(Typeface.defaultFromStyle(0));
            TextView textView2 = this.d;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView2.setTextColor(PluginResourcesKt.color(context2, R.color.__res_0x7f06194a));
        } else {
            TextView textView3 = this.c;
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            textView3.setTextColor(PluginResourcesKt.color(context3, R.color.__res_0x7f060aac));
            this.c.setTypeface(Typeface.defaultFromStyle(1));
            TextView textView4 = this.d;
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            textView4.setTextColor(PluginResourcesKt.color(context4, R.color.__res_0x7f060a98));
        }
        setItemSelectBackground(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setSelectStatus(int i) {
        TradeModeComponent tradeModeComponent;
        List<TradeModeSelection> selections;
        setSelectedStatus(false);
        Object orNull = null;
        this.a.f5292Y.setValue(null);
        Integer value = this.a.f5291X.getValue();
        if (value != null && i == value.intValue()) {
            setSelectedStatus(true);
            SkuInfoVO value2 = this.a.a.getValue();
            if (value2 != null && (tradeModeComponent = value2.getTradeModeComponent()) != null && (selections = tradeModeComponent.getSelections()) != null) {
                orNull = CollectionsKt___CollectionsKt.getOrNull(selections, i);
            }
            this.a.f5292Y.setValue(orNull);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C348720Df1(SkuViewModel viewModel, Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = viewModel;
        View viewInflate = PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d34ba, this, true);
        this.b = viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2___res_0x7f0abe3d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2___res_0x7f0abe3c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2___res_0x7f0abe3b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.dsl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
    }
}
