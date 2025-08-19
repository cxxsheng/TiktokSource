package X;

import Y.ACListenerS61S0100000_24;
import Y.AObjectS162S0100000_24;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.back_ground_play.settings.PinchMoreButtonExp;
import com.ss.android.ugc.aweme.control.speed.experiment.PinchLongPressHotAreaOptAB;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.pinch.experiment.PinchLargeFontExperiment;
import com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelUtils;
import com.ss.android.ugc.aweme.pinch.ui.VideoPinchBar;
import com.ss.android.ugc.aweme.pinch.ui.VideoPlayPinchBar;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0duC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1072450duC extends AbstractC1072510duI implements InterfaceC1072480duF {
    public final ViewGroup k;
    public VideoPinchBar l;

    /* renamed from: m, reason: collision with root package name */
    public FrameLayout f2903m;
    public VideoPlayPinchBar n;
    public final View o;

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
            interfaceC1658360t9D.pm0(fragment, new AObjectS162S0100000_24(this, 111));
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
            c1658410t9I.V30(fragment, new AObjectS162S0100000_24(this, 112));
        }
    }

    @Override // X.InterfaceC1072480duF
    public final void LJI() {
        int i = C14HE.LJIIL;
        if (C920003bv.LIZ.LJIIIIZZ) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.o, R.id.vl4);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f081e58);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.o, R.id.c_x_res_0x7f0a19ab);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundResource(R.drawable.__res_0x7f081e58);
                return;
            }
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.o, R.id.vl4);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackgroundResource(R.drawable.__res_0x7f081e59);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.o, R.id.c_x_res_0x7f0a19ab);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 == null) {
            return;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setBackgroundResource(R.drawable.__res_0x7f081e59);
    }

    @Override // X.AbstractC1072510duI
    public final void LJIILJJIL() {
        float fDp2px;
        VideoPlayPinchBar videoPlayPinchBar;
        Fragment fragment;
        WeakHandler weakHandler;
        VideoPlayPinchBar videoPlayPinchBar2;
        VideoPinchBar videoPinchBar;
        WeakHandler weakHandler2;
        VideoPinchBar videoPinchBar2;
        this.k.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.o, R.id.yk5).setVisibility(8);
        this.l = (VideoPinchBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.o, R.id._4g7_res_0x7f0ac5ca);
        this.n = (VideoPlayPinchBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.o, R.id._4hc_res_0x7f0ac5d3);
        VideoPinchBar videoPinchBar3 = this.l;
        if (videoPinchBar3 != null) {
            videoPinchBar3.setVisibility(0);
        }
        VideoPlayPinchBar videoPlayPinchBar3 = this.n;
        if (videoPlayPinchBar3 != null) {
            videoPlayPinchBar3.setVisibility(0);
        }
        C1658270t94 c1658270t94 = this.b;
        if (c1658270t94 != null && (weakHandler2 = c1658270t94.LIZLLL) != null && (videoPinchBar2 = this.l) != null) {
            videoPinchBar2.f.LIZJ(weakHandler2, true);
            videoPinchBar2.LIZJ(weakHandler2);
        }
        C1658270t94 c1658270t942 = this.b;
        if (c1658270t942 != null && (videoPinchBar = this.l) != null) {
            videoPinchBar.LIZIZ(c1658270t942);
        }
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.o, R.id.dw8);
        this.f2903m = frameLayout;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS61S0100000_24(this, 124));
        }
        FrameLayout frameLayout2 = this.f2903m;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(frameLayout2, new ViewOnTouchListenerC2204408db(0.5f, 1.0f));
        }
        if (C1669430tR4.LIZJ()) {
            FrameLayout frameLayout3 = this.f2903m;
            if (frameLayout3 != null) {
                C1072340du1.LIZJ(frameLayout3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.o, R.id.vl4);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                LayoutParamExtensionsKt.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        }
        if (PinchLargeFontExperiment.LIZ()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.o, R.id.c_x_res_0x7f0a19ab);
            int i = PinchLargeFontExperiment.LIZIZ;
            int i2 = PinchLargeFontExperiment.LIZJ;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding(i, i2, i, i2);
        }
        C1658270t94 c1658270t943 = this.b;
        if (c1658270t943 != null && (weakHandler = c1658270t943.LIZLLL) != null && (videoPlayPinchBar2 = this.n) != null) {
            videoPlayPinchBar2.f.LIZJ(weakHandler, true);
        }
        C1658270t94 c1658270t944 = this.b;
        if (c1658270t944 != null && (videoPlayPinchBar = this.n) != null) {
            videoPlayPinchBar.d = c1658270t944;
            videoPlayPinchBar.b = c1658270t944.LJII;
            videoPlayPinchBar.c = c1658270t944.LJ;
            C1658270t94 pinchParams = videoPlayPinchBar.getPinchParams();
            if (pinchParams != null && (fragment = pinchParams.LIZIZ) != null) {
                FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
                InterfaceC1658360t9D pinchItemViewModel = feedPinchService.getPinchItemViewModel(fragment);
                videoPlayPinchBar.getClass();
                if (pinchItemViewModel != null) {
                    pinchItemViewModel.c4(fragment, videoPlayPinchBar.h);
                }
                videoPlayPinchBar.g = feedPinchService.getPinchViewModel(c1658270t944.LIZ, c1658270t944.LJ);
            }
        }
        FrameLayout frameLayout4 = this.f2903m;
        if (frameLayout4 != null) {
            float f = 12;
            float f2 = 7;
            frameLayout4.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            if (C21620319cc.LIZIZ.LIZIZ().getValue() >= FeedFontMode.SCALE_115.getValue()) {
                fDp2px = DuxUnitExtensionKt.dp2px(9.0f);
            } else {
                fDp2px = DuxUnitExtensionKt.dp2px(11.0f);
            }
            int i3 = (int) fDp2px;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout4, R.id.c_x_res_0x7f0a19ab);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setPadding(i3, i3, i3, i3);
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
                layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams.height = -1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, layoutParams);
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.o, R.id.vl4);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            UIUtils uIUtils = UIUtils.INSTANCE;
            Context context = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            LayoutParamExtensionsKt.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, uIUtils.dp2px(context, 12.0d));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.o, R.id.q_u_res_0x7f0a7221);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
            UIUtils uIUtils2 = UIUtils.INSTANCE;
            Context context2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            LayoutParamExtensionsKt.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, uIUtils2.dp2px(context2, 12.0d));
        }
        VideoPinchBar videoPinchBar4 = this.l;
        if (videoPinchBar4 != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(videoPinchBar4, R.id.tdz);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setPadding(0, 0, 0, 0);
            }
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(videoPinchBar4, R.id.tjm);
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            if (((Boolean) PinchMoreButtonExp.LIZ.getValue()).booleanValue()) {
                ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(videoPinchBar4, R.id.yr3);
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                }
                ImageView imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(videoPinchBar4, R.id.rk_);
                if (imageView3 != null) {
                    imageView3.setVisibility(8);
                }
            } else if (PinchLongPressHotAreaOptAB.LIZ()) {
                ImageView imageView4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(videoPinchBar4, R.id.yr3);
                if (imageView4 != null) {
                    imageView4.setVisibility(8);
                }
                ImageView imageView5 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(videoPinchBar4, R.id.rk_);
                if (imageView5 != null) {
                    imageView5.setVisibility(0);
                }
            } else {
                ImageView imageView6 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(videoPinchBar4, R.id.yr3);
                if (imageView6 != null) {
                    imageView6.setVisibility(0);
                }
                ImageView imageView7 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(videoPinchBar4, R.id.rk_);
                if (imageView7 != null) {
                    imageView7.setVisibility(8);
                }
            }
        }
        VideoPlayPinchBar videoPlayPinchBar4 = this.n;
        if (videoPlayPinchBar4 != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(videoPlayPinchBar4, R.id.tjm);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
                LongPressPanelUtils longPressPanelUtils = LongPressPanelUtils.LIZ;
                int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                longPressPanelUtils.getClass();
                LongPressPanelUtils.LJIJ(longPressPanelUtils, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, Integer.valueOf(LongPressPanelUtils.LJIIJ(iRoundToInt)), null, null, 12);
                float f3 = 0;
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(videoPlayPinchBar4, R.id.bl__res_0x7f0a0ecd);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 != null) {
                LongPressPanelUtils longPressPanelUtils2 = LongPressPanelUtils.LIZ;
                int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                longPressPanelUtils2.getClass();
                LongPressPanelUtils.LJIJ(longPressPanelUtils2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, Integer.valueOf(LongPressPanelUtils.LJIIJ(iRoundToInt2)), null, null, 12);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(videoPlayPinchBar4, R.id.jh7);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 != null) {
                LongPressPanelUtils longPressPanelUtils3 = LongPressPanelUtils.LIZ;
                int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                longPressPanelUtils3.getClass();
                LongPressPanelUtils.LJIJ(longPressPanelUtils3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, Integer.valueOf(LongPressPanelUtils.LJIIJ(iRoundToInt3)), null, null, 12);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1072450duC(View rootView, ViewGroup parentView) {
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.k = parentView;
        this.o = LayoutInflater.from(this.e).inflate(R.layout.__res_0x7f0d10b4, parentView);
    }
}
