package X;

import Y.ACListenerS61S0100000_24;
import Y.AObjectS162S0100000_24;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.experiment.FollowUpPlaybackSequenceExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.pinch.ui.PinchPlayPauseView;
import com.ss.android.ugc.aweme.pinch.ui.PinchSpeedView;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import kotlin.Triple;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0duB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1072440duB extends AbstractC1072510duI implements InterfaceC1072480duF {
    public final ViewGroup k;
    public FrameLayout l;

    /* renamed from: m, reason: collision with root package name */
    public String f2902m;
    public final View n;
    public PinchSpeedView o;
    public PinchPlayPauseView p;
    public boolean q;
    public final AObjectS162S0100000_24 r;

    @Override // X.InterfaceC1072480duF
    public final void LJI() {
    }

    @Override // X.AbstractC1072510duI
    public final void LJIILL() {
        C1658270t94 c1658270t94 = this.b;
        if (c1658270t94 != null) {
            LJIJ(c1658270t94);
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
            interfaceC1658360t9D.pm0(fragment, new AObjectS162S0100000_24(this, 106));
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
            c1658410t9I.V30(fragment, new AObjectS162S0100000_24(this, 107));
        }
    }

    public final boolean LJIIZILJ() {
        if (C21620319cc.LIZIZ.LIZIZ().getValue() >= FeedFontMode.SCALE_115.getValue()) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1072510duI
    public final void LJIILJJIL() {
        int iDp2px;
        WeakHandler weakHandler;
        PinchPlayPauseView pinchPlayPauseView;
        FrameLayout frameLayout;
        this.k.setVisibility(0);
        this.o = (PinchSpeedView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.n, R.id.yr3);
        this.p = (PinchPlayPauseView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.n, R.id.tjm);
        this.l = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.n, R.id.dw8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.n, R.id.onr);
        FrameLayout frameLayout2 = this.l;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout2, new ACListenerS61S0100000_24(this, 122));
        }
        if (C1669430tR4.LIZJ() && (frameLayout = this.l) != null) {
            C1072340du1.LIZJ(frameLayout, (int) C085A.LIZIZ(12));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.n, R.id.c_x_res_0x7f0a19ab);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS61S0100000_24(this, 123));
        }
        float f = 1.0f;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ViewOnTouchListenerC2204408db(0.5f, 1.0f));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.n, R.id.rje);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ALambdaS908S0100000_24(this, 576));
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ViewOnTouchListenerC2204408db(0.5f, 1.0f));
        }
        if (LJIIZILJ()) {
            iDp2px = (int) DuxUnitExtensionKt.dp2px(7.5f);
        } else {
            iDp2px = DuxUnitExtensionKt.dp2px(9);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(iDp2px, iDp2px, iDp2px, iDp2px);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding(iDp2px, iDp2px, iDp2px, iDp2px);
        }
        C1658270t94 c1658270t94 = this.b;
        if (c1658270t94 != null && (weakHandler = c1658270t94.LIZLLL) != null && (pinchPlayPauseView = this.p) != null) {
            pinchPlayPauseView.LIZJ(weakHandler, false);
        }
        C1658270t94 c1658270t942 = this.b;
        if (c1658270t942 != null) {
            this.h = c1658270t942.LJII;
            this.f2902m = c1658270t942.LJ;
            LJIJ(c1658270t942);
            InterfaceC1658360t9D pinchItemViewModel = FeedPinchService.INSTANCE.getPinchItemViewModel(c1658270t942.LIZIZ);
            if (pinchItemViewModel != null) {
                pinchItemViewModel.c4(c1658270t942.LIZIZ, this.r);
            }
        }
        if (LJIIZILJ()) {
            DuxUnitExtensionKt.dp2px(7.5f);
        } else {
            DuxUnitExtensionKt.dp2px(9);
        }
        if (LJIIZILJ()) {
            f = 1.2f;
        }
        PinchPlayPauseView pinchPlayPauseView2 = this.p;
        if (pinchPlayPauseView2 != null) {
            pinchPlayPauseView2.setPauseIcon(R.drawable.__res_0x7f081e53);
            pinchPlayPauseView2.setPlayIcon(R.drawable.__res_0x7f081e54);
            UIUtils uIUtils = UIUtils.INSTANCE;
            Context context = pinchPlayPauseView2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ViewExtensionFunctionsKt.updateLayoutSize(uIUtils.dp2px(context, 38.0d), -1, pinchPlayPauseView2);
            Context context2 = pinchPlayPauseView2.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            LayoutParamExtensionsKt.LJFF(pinchPlayPauseView2, uIUtils.dp2px(context2, 12.0d));
            pinchPlayPauseView2.setBackground(null);
            pinchPlayPauseView2.setScaleType(ImageView.ScaleType.FIT_XY);
            int iLIZ = (int) C085A.LIZ(5 / f);
            pinchPlayPauseView2.setPadding(iLIZ, iLIZ, iLIZ, iLIZ);
        }
        PinchSpeedView pinchSpeedView = this.o;
        if (pinchSpeedView != null) {
            UIUtils uIUtils2 = UIUtils.INSTANCE;
            Context context3 = pinchSpeedView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            ViewExtensionFunctionsKt.updateLayoutSize(uIUtils2.dp2px(context3, 38.0d), -1, pinchSpeedView);
            pinchSpeedView.setBackgroundResource(R.drawable.__res_0x7f081e5a);
            pinchSpeedView.setScaleType(ImageView.ScaleType.FIT_XY);
            int iLIZ2 = (int) C085A.LIZ(6 / f);
            pinchSpeedView.setPadding(iLIZ2, iLIZ2, iLIZ2, iLIZ2);
        }
    }

    public final void LJIJI(boolean z) {
        this.q = z;
        if (z) {
            PinchPlayPauseView pinchPlayPauseView = this.p;
            if (pinchPlayPauseView != null) {
                pinchPlayPauseView.LJIIIIZZ();
                return;
            }
            return;
        }
        PinchPlayPauseView pinchPlayPauseView2 = this.p;
        if (pinchPlayPauseView2 == null) {
            return;
        }
        pinchPlayPauseView2.LJIIJ(R.color.ConstTextInverse);
    }

    public final void LJIJ(C1658270t94 c1658270t94) {
        float fFloatValue;
        C1658270t94 c1658270t942;
        FragmentActivity fragmentActivity;
        Triple<String, String, Float> value;
        Aweme aweme;
        IPlayerManager iPlayerManagerLJIIJ;
        ISimPlayer iSimPlayerLLIIJLIL;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        FeedPlayerContext feedPlayerContext = c1658270t94.LJIILLIIL;
        if (feedPlayerContext != null && (iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ()) != null && (iSimPlayerLLIIJLIL = iPlayerManagerLJIIJ.LLIIJLIL()) != null && (videoInfoProvider = iSimPlayerLLIIJLIL.getVideoInfoProvider()) != null) {
            fFloatValue = videoInfoProvider.getSpeed();
        } else {
            fFloatValue = 1.0f;
        }
        if ((FamiliarFeedService.INSTANCE.getFeedMixService().isSpeedContinuationEnabled(c1658270t94.LJ, this.h) || ((c1658270t94.LJJIIJ && (aweme = this.h) != null && aweme.isStory()) || (FollowUpPlaybackSequenceExperiment.LIZIZ() && Intrinsics.areEqual(c1658270t94.LJ, "watch_later_play")))) && (c1658270t942 = this.b) != null && (fragmentActivity = c1658270t942.LIZ) != null && (value = ((C1656390t62) ViewModelProviders.of(fragmentActivity).get(C1656390t62.class)).a.getValue()) != null) {
            fFloatValue = value.getThird().floatValue();
        }
        PinchSpeedView pinchSpeedView = this.o;
        if (pinchSpeedView != null) {
            pinchSpeedView.LIZJ(fFloatValue, this.h, this.f2902m, false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1072440duB(View rootView, ViewGroup parentView) {
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.k = parentView;
        this.n = LayoutInflater.from(this.e).inflate(R.layout.__res_0x7f0d1083, parentView);
        this.r = new AObjectS162S0100000_24(this, 108);
    }
}
