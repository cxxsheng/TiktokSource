package X;

import Y.ACListenerS61S0100000_24;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.pinch.experiment.PinchLargeFontExperiment;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0dtO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1071950dtO extends AbstractC1072510duI implements InterfaceC1072480duF {
    public final ViewGroup k;
    public FrameLayout l;

    /* renamed from: m, reason: collision with root package name */
    public final View f2898m;

    @Override // X.InterfaceC1072480duF
    public final void LJI() {
    }

    @Override // X.AbstractC1072510duI
    public final void LJIILLIIL() {
        this.k.setVisibility(8);
    }

    @Override // X.AbstractC1072510duI
    public final void LJIILJJIL() {
        this.k.setVisibility(0);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.f2898m, R.id.yk5);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.f2898m, R.id.dw8);
        this.l = frameLayout;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS61S0100000_24(this, 126));
        }
        FrameLayout frameLayout2 = this.l;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(frameLayout2, new ViewOnTouchListenerC2204408db(0.5f, 1.0f));
        }
        if (C1669430tR4.LIZJ()) {
            FrameLayout frameLayout3 = this.l;
            if (frameLayout3 != null) {
                LayoutParamExtensionsKt.LJI(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), frameLayout3);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.f2898m, R.id.vl4);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                LayoutParamExtensionsKt.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.f2898m, R.id.c_x_res_0x7f0a19ab);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackgroundResource(R.drawable.__res_0x7f081e58);
        }
        if (PinchLargeFontExperiment.LIZ()) {
            int i = PinchLargeFontExperiment.LIZIZ;
            int i2 = PinchLargeFontExperiment.LIZJ;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setPadding(i, i2, i, i2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1071950dtO(View rootView, ViewGroup parentView) {
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.k = parentView;
        this.f2898m = LayoutInflater.from(this.e).inflate(R.layout.__res_0x7f0d10b3, parentView);
    }
}
