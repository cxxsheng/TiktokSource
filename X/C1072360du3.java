package X;

import Y.ACListenerS61S0100000_24;
import Y.AObjectS162S0100000_24;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.back_ground_play.settings.PinchMoreButtonExp;
import com.ss.android.ugc.aweme.familiar.feed.api.pinch.model.PinchDetailFeedParam;
import com.ss.android.ugc.aweme.familiar.feed.pinch.experiment.PinchLargeFontExperiment;
import com.ss.android.ugc.aweme.pinch.ui.VideoPinchBar;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0du3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1072360du3 extends AbstractC1072510duI implements InterfaceC1072480duF {
    public final ViewGroup k;
    public VideoPinchBar l;

    /* renamed from: m, reason: collision with root package name */
    public FrameLayout f2899m;
    public final View n;

    @Override // X.AbstractC1072510duI
    public final void LJIILL() {
        VideoPinchBar videoPinchBar = this.l;
        if (videoPinchBar != null) {
            videoPinchBar.LIZLLL();
        }
    }

    @Override // X.AbstractC1072510duI
    public final void LJIILLIIL() {
        this.k.setVisibility(8);
    }

    @Override // X.AbstractC1072510duI
    public final void LJIIJJI() {
        Fragment fragment;
        InterfaceC1658360t9D interfaceC1658360t9D = this.g;
        if (interfaceC1658360t9D != null) {
            C1658270t94 c1658270t94 = this.b;
            if (c1658270t94 != null) {
                fragment = c1658270t94.LIZIZ;
            } else {
                fragment = null;
            }
            interfaceC1658360t9D.pm0(fragment, new AObjectS162S0100000_24(this, 109));
        }
    }

    @Override // X.AbstractC1072510duI
    public final void LJIIL() {
        Fragment fragment;
        C1658410t9I c1658410t9I = this.f;
        if (c1658410t9I != null) {
            C1658270t94 c1658270t94 = this.b;
            if (c1658270t94 != null) {
                fragment = c1658270t94.LIZIZ;
            } else {
                fragment = null;
            }
            c1658410t9I.V30(fragment, new AObjectS162S0100000_24(this, 110));
        }
    }

    @Override // X.InterfaceC1072480duF
    public final void LJI() {
        int iLJIIJ;
        Activity activity;
        Intent intent;
        Bundle extras;
        PinchDetailFeedParam pinchDetailFeedParam;
        int i = C14HE.LJIIL;
        if (C920003bv.LIZ.LJIIIIZZ) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.n, R.id.vl4);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f081e58);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.n, R.id.c_x_res_0x7f0a19ab);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundResource(R.drawable.__res_0x7f081e58);
            }
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.n, R.id.vl4);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackgroundResource(R.drawable.__res_0x7f081e59);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.n, R.id.c_x_res_0x7f0a19ab);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setBackgroundResource(R.drawable.__res_0x7f081e59);
            }
        }
        Context context = this.e;
        if ((context instanceof FragmentActivity) && (activity = (Activity) context) != null && (intent = activity.getIntent()) != null && (extras = intent.getExtras()) != null && (pinchDetailFeedParam = (PinchDetailFeedParam) extras.getParcelable("pinch_detail_param")) != null) {
            iLJIIJ = C14HE.LJIIIIZZ(Boolean.valueOf(pinchDetailFeedParam.n));
        } else {
            iLJIIJ = C14HE.LJIIJ(this.e);
        }
        if (iLJIIJ < 49) {
            FrameLayout frameLayout = this.f2899m;
            if (frameLayout != null) {
                C1072340du1.LJFF(0, 0, frameLayout);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.n, R.id.onr);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                C552300Leb.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.n, R.id.vl4);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
                C552300Leb.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.n, R.id.tdz);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
                C552300Leb.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.n, R.id.q_u_res_0x7f0a7221);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 != null) {
                C552300Leb.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        }
    }

    @Override // X.AbstractC1072510duI
    public final void LJIILJJIL() {
        VideoPinchBar videoPinchBar;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        VideoPinchBar videoPinchBar2;
        WeakHandler weakHandler;
        VideoPinchBar videoPinchBar3;
        this.k.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.n, R.id.yk5).setVisibility(8);
        VideoPinchBar videoPinchBar4 = (VideoPinchBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.n, R.id._4g7_res_0x7f0ac5ca);
        this.l = videoPinchBar4;
        if (videoPinchBar4 != null) {
            videoPinchBar4.setVisibility(0);
        }
        C1658270t94 c1658270t94 = this.b;
        if (c1658270t94 != null && (weakHandler = c1658270t94.LIZLLL) != null && (videoPinchBar3 = this.l) != null) {
            videoPinchBar3.f.LIZJ(weakHandler, true);
            videoPinchBar3.LIZJ(weakHandler);
        }
        C1658270t94 c1658270t942 = this.b;
        if (c1658270t942 != null && (videoPinchBar2 = this.l) != null) {
            videoPinchBar2.LIZIZ(c1658270t942);
        }
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.n, R.id.dw8);
        this.f2899m = frameLayout;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS61S0100000_24(this, BuildConfig.VERSION_CODE));
        }
        FrameLayout frameLayout2 = this.f2899m;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(frameLayout2, new ViewOnTouchListenerC2204408db(0.5f, 1.0f));
        }
        if (C1669430tR4.LIZJ()) {
            FrameLayout frameLayout3 = this.f2899m;
            if (frameLayout3 != null) {
                C1072340du1.LIZJ(frameLayout3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.n, R.id.vl4);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                LayoutParamExtensionsKt.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        }
        if (PinchLargeFontExperiment.LIZ()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.n, R.id.c_x_res_0x7f0a19ab);
            int i = PinchLargeFontExperiment.LIZIZ;
            int i2 = PinchLargeFontExperiment.LIZJ;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setPadding(i, i2, i, i2);
        }
        if (((Boolean) PinchMoreButtonExp.LIZJ.getValue()).booleanValue() && (videoPinchBar = this.l) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(videoPinchBar, R.id.rk_)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1072360du3(View rootView, ViewGroup parentView) {
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.k = parentView;
        this.n = LayoutInflater.from(this.e).inflate(R.layout.__res_0x7f0d10b3, parentView);
    }
}
