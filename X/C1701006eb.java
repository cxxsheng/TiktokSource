package X;

import Y.AObjectS143S0100000_3;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.commonui.LiveSettingKeys;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import com.bytedance.android.livesdk.chatroom.replay.element.ReplayOrientationControlWidget;
import com.bytedance.android.livesdk.chatroom.replay.element.ReplayPlayControlWidget;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.ReplayDanmakuSendWidget;
import com.bytedance.android.livesdk.chatroom.replay.player.seekbar.ReplaySeekBar;
import com.bytedance.android.livesdk.chatroom.replay.player.seekbar.ReplayVerticalProgressBarWidget;
import com.bytedance.android.livesdk.chatroom.replay.player.seekbar.thumbprogress.ThumbProcessWidget;
import com.bytedance.android.livesdk.chatroom.replay.player.tips.ReplayPlayTipsWidget;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdkapi.replay.PaidReplayCallback;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06eb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1701006eb extends LiveTetris implements InterfaceC1631406Kf {
    public ViewGroup A;
    public ViewGroup B;
    public ViewGroup C;
    public C1819406xh D;
    public final AObjectS143S0100000_3 E = new AObjectS143S0100000_3(this, 54);
    public final C1701606eh F = new PaidReplayCallback() { // from class: X.06eh
        @Override // com.bytedance.android.livesdkapi.replay.PaidReplayCallback
        public final void onFreePlayCountDown(long j) {
            PaidReplayCallback.DefaultImpls.onFreePlayCountDown(this, j);
        }

        @Override // com.bytedance.android.livesdkapi.replay.PaidReplayCallback
        public final void onStateUpdate(int i) {
            this.a.LJJJJI();
        }
    };
    public boolean G;
    public View o;
    public ViewGroup p;
    public ViewGroup q;
    public ViewGroup r;
    public ViewGroup s;

    /* renamed from: t, reason: collision with root package name */
    public ViewGroup f1212t;
    public ViewGroup u;
    public ViewGroup v;
    public ReplaySeekBar w;
    public ViewGroup x;
    public ViewGroup y;
    public ViewGroup z;

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1631406Kf
    public final List<Class<? extends C1528505rs>> Cc() {
        return CollectionsKt__CollectionsJVMKt.listOf(C1701306ee.class);
    }

    public static C1701206ed LJJJIL() {
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        return (C1701206ed) ReplayRoomFragmentScopeUtil.LIZ(C1701206ed.class);
    }

    public final void LJJJJ() {
        InterfaceC1702406ep<InterfaceC1732506jg> interfaceC1702406epEl1;
        InterfaceC1732506jg value;
        C1819406xh c1819406xhLIZLLL;
        MutableLiveData<Boolean> mutableLiveData;
        if (this.G) {
            return;
        }
        InterfaceC1819206xf interfaceC1819206xfLIZJ = C1704906fE.LIZJ();
        Class<? extends Widget> clsLIZ = null;
        if (interfaceC1819206xfLIZJ != null && interfaceC1819206xfLIZJ.LJJII(((C06IF) LJJIJIIJI()).LIZLLL, Boolean.FALSE)) {
            InterfaceC1819206xf interfaceC1819206xfLIZJ2 = C1704906fE.LIZJ();
            if (interfaceC1819206xfLIZJ2 != null && !interfaceC1819206xfLIZJ2.LJIIIZ(((C06IF) LJJIJIIJI()).LIZLLL, PaidSceneEnum.ALL, CollectionsKt__CollectionsJVMKt.listOf(PaidSceneEnum.PAID_REPLAY_PRIVILEGE_CLARITY))) {
                return;
            }
        } else {
            C1704406f9 c1704406f9 = ReplayDataContext.Q;
            DataCenter dataCenter = ((C06IF) LJJIJIIJI()).LIZLLL;
            c1704406f9.getClass();
            ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
            if (replayDataContextLIZIZ != null && (interfaceC1702406epEl1 = replayDataContextLIZIZ.el1()) != null && (value = interfaceC1702406epEl1.getValue()) != null && (c1819406xhLIZLLL = value.LIZLLL()) != null && (mutableLiveData = c1819406xhLIZLLL.LJ) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.FALSE)) {
                return;
            }
        }
        this.G = true;
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        if (((C1701206ed) ReplayRoomFragmentScopeUtil.LIZ(C1701206ed.class)).LJIILL()) {
            ViewGroup viewGroup = this.A;
            InterfaceC1701806ej interfaceC1701806ejLIZ = C1702806et.LIZ();
            if (interfaceC1701806ejLIZ != null) {
                clsLIZ = interfaceC1701806ejLIZ.LIZ();
            }
            if (viewGroup != null && clsLIZ != null) {
                LJJIL(viewGroup, clsLIZ, true, false, null);
            }
        }
    }

    public final void LJJJJI() {
        boolean z;
        C1819406xh c1819406xh;
        MutableLiveData<Boolean> mutableLiveData;
        NextLiveData<Boolean> nextLiveData;
        InterfaceC1819206xf interfaceC1819206xfLIZJ = C1704906fE.LIZJ();
        View view = null;
        if (interfaceC1819206xfLIZJ != null && interfaceC1819206xfLIZJ.LJJII(((C06IF) LJJIJIIJI()).LIZLLL, Boolean.FALSE)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            InterfaceC1819206xf interfaceC1819206xfLIZJ2 = C1704906fE.LIZJ();
            if (interfaceC1819206xfLIZJ2 != null && interfaceC1819206xfLIZJ2.LJIJI(((C06IF) LJJIJIIJI()).LIZLLL)) {
                View view2 = this.o;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRootView");
                } else {
                    view = view2;
                }
                UtilityKotlinExtentionsKt.LJII(view);
                return;
            }
            View view3 = this.o;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            } else {
                view = view3;
            }
            UtilityKotlinExtentionsKt.LJIIIZ(view);
            return;
        }
        C1819406xh c1819406xh2 = this.D;
        if ((c1819406xh2 != null && (nextLiveData = c1819406xh2.LIZIZ) != null && Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE)) || ((c1819406xh = this.D) != null && (mutableLiveData = c1819406xh.LIZJ) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE))) {
            View view4 = this.o;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            } else {
                view = view4;
            }
            UtilityKotlinExtentionsKt.LJII(view);
            return;
        }
        View view5 = this.o;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
        } else {
            view = view5;
        }
        UtilityKotlinExtentionsKt.LJIIIZ(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v2 */
    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void LJJIJLIJ() {
        boolean z;
        MutableLiveData<Boolean> mutableLiveData;
        NextLiveData<Boolean> nextLiveData;
        InterfaceC1702406ep<InterfaceC1732506jg> interfaceC1702406epEl1;
        InterfaceC1732506jg value;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        float f;
        ViewGroup.LayoutParams layoutParams;
        InterfaceC1819206xf interfaceC1819206xfLIZJ;
        InterfaceC1819206xf interfaceC1819206xfLIZJ2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        InterfaceC1702406ep<InterfaceC1732506jg> interfaceC1702406epEl12;
        InterfaceC1732506jg value2;
        C1819406xh c1819406xhLIZLLL;
        MutableLiveData<Boolean> mutableLiveData2;
        ViewGroup viewGroup;
        ViewGroup viewGroup2 = this.p;
        C1819406xh c1819406xhLIZLLL2 = null;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playControlContainer");
            viewGroup2 = null;
        }
        boolean z2 = 0;
        LJJIL(viewGroup2, ReplayPlayControlWidget.class, true, false, null);
        if (LJJJIL().LJI() && (viewGroup = this.v) != null) {
            LJJIL(viewGroup, ReplayDanmakuSendWidget.class, true, false, null);
        }
        C1701206ed c1701206edLJJJIL = LJJJIL();
        if (!c1701206edLJJJIL.LJII() && ((!LiveSettingKeys.LIVE_VS_FOLD_FIX_CONFIG.getValue().getEnable() || !c1701206edLJJJIL.LIZIZ()) && c1701206edLJJJIL.LJI())) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ViewGroup viewGroup3 = this.q;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("orientationControlContainer");
                viewGroup3 = null;
            }
            z2 = 0;
            LJJIL(viewGroup3, ReplayOrientationControlWidget.class, true, false, null);
        } else {
            ViewGroup viewGroup4 = this.q;
            if (viewGroup4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("orientationControlContainer");
                viewGroup4 = null;
            }
            viewGroup4.setVisibility(8);
        }
        ViewGroup viewGroup5 = this.s;
        if (viewGroup5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playerTipContainer");
            viewGroup5 = null;
        }
        LJJIL(viewGroup5, ReplayPlayTipsWidget.class, true, z2, null);
        LJJJJ();
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = ((C06IF) LJJIJIIJI()).LIZLLL;
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ != null && (interfaceC1702406epEl12 = replayDataContextLIZIZ.el1()) != null && (value2 = interfaceC1702406epEl12.getValue()) != null && (c1819406xhLIZLLL = value2.LIZLLL()) != null && (mutableLiveData2 = c1819406xhLIZLLL.LJ) != null) {
            mutableLiveData2.observe(this, new AObjectS143S0100000_3(this, 53));
        }
        InterfaceC1819206xf interfaceC1819206xfLIZJ3 = C1704906fE.LIZJ();
        if (interfaceC1819206xfLIZJ3 != null) {
            interfaceC1819206xfLIZJ3.LJIILLIIL(((C06IF) LJJIJIIJI()).LIZLLL, this, new PaidReplayCallback() { // from class: X.06ei
                @Override // com.bytedance.android.livesdkapi.replay.PaidReplayCallback
                public final void onFreePlayCountDown(long j) {
                    PaidReplayCallback.DefaultImpls.onFreePlayCountDown(this, j);
                }

                @Override // com.bytedance.android.livesdkapi.replay.PaidReplayCallback
                public final void onStateUpdate(int i) {
                    if (i == 2) {
                        this.a.LJJJJ();
                    }
                }
            });
        }
        if (LJJJIL().LJIIL()) {
            ReplaySeekBar replaySeekBar = this.w;
            if (replaySeekBar != null) {
                ViewGroup viewGroup6 = this.f1212t;
                if (viewGroup6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressAreaContainer");
                    viewGroup6 = null;
                }
                Object[] objArr = new Object[1];
                objArr[z2] = replaySeekBar;
                LJJIL(viewGroup6, ReplayVerticalProgressBarWidget.class, true, z2, objArr);
            }
            ViewGroup viewGroup7 = this.x;
            if (viewGroup7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("verticalThumbProcessContainer");
                viewGroup7 = null;
            }
            LJJIL(viewGroup7, ThumbProcessWidget.class, true, z2, null);
            ReplaySeekBar replaySeekBar2 = this.w;
            if (replaySeekBar2 != null) {
                layoutParams = replaySeekBar2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
                marginLayoutParams3.bottomMargin = C1621630sBy.LIZJ(((C1739906ks) ReplayRoomFragmentScopeUtil.LIZ(C1739906ks.class)).LJIILLIIL() - 19.0f);
            }
            ViewGroup viewGroup8 = this.B;
            if (viewGroup8 != null && !AnonymousClass0701.LIZLLL().isSaas() && (interfaceC1819206xfLIZJ = C1704906fE.LIZJ()) != null && interfaceC1819206xfLIZJ.LJJII(((C06IF) LJJIJIIJI()).LIZLLL, Boolean.FALSE) && (interfaceC1819206xfLIZJ2 = C1704906fE.LIZJ()) != null) {
                LJJIL(viewGroup8, interfaceC1819206xfLIZJ2.LJIIJ().getClass(), true, z2, null);
                LJJIL(viewGroup8, interfaceC1819206xfLIZJ2.LJIILJJIL().getClass(), true, z2, null);
            }
        } else {
            ViewGroup viewGroup9 = this.f1212t;
            if (viewGroup9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressAreaContainer");
                viewGroup9 = null;
            }
            LJJIL(viewGroup9, C1718106hM.class, true, z2, null);
            ViewGroup viewGroup10 = this.u;
            if (viewGroup10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("thumbProcessContainer");
                viewGroup10 = null;
            }
            LJJIL(viewGroup10, ThumbProcessWidget.class, true, z2, null);
        }
        C1666106Xo c1666106XoLIZ = C06Y0.LIZ(((C06IF) LJJIJIIJI()).LIZLLL);
        ViewGroup viewGroup11 = this.f1212t;
        if (viewGroup11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressAreaContainer");
            viewGroup11 = null;
        }
        ViewGroup.LayoutParams layoutParams2 = viewGroup11.getLayoutParams();
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            int iLIZ = c1666106XoLIZ.LIZ();
            if (iLIZ != 3 && iLIZ != 7) {
                f = 0.0f;
            } else {
                f = 6.0f;
            }
            marginLayoutParams2.leftMargin = C1621630sBy.LIZJ(f);
        }
        ViewGroup viewGroup12 = this.y;
        if (viewGroup12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playBottomArea");
            viewGroup12 = null;
        }
        ViewGroup.LayoutParams layoutParams3 = viewGroup12.getLayoutParams();
        if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
            ReplayFragmentScope replayFragmentScope2 = ReplayRoomFragmentScopeUtil.LIZ;
            marginLayoutParams.bottomMargin = (int) UtilityKotlinExtentionsKt.LIZIZ(((C1739906ks) ReplayRoomFragmentScopeUtil.LIZ(C1739906ks.class)).LJIILLIIL());
        }
        InterfaceC1819206xf interfaceC1819206xfLIZJ4 = C1704906fE.LIZJ();
        if (interfaceC1819206xfLIZJ4 != null && interfaceC1819206xfLIZJ4.LJJII(((C06IF) LJJIJIIJI()).LIZLLL, Boolean.FALSE)) {
            LJJJJI();
            InterfaceC1819206xf interfaceC1819206xfLIZJ5 = C1704906fE.LIZJ();
            if (interfaceC1819206xfLIZJ5 != null) {
                interfaceC1819206xfLIZJ5.LJIILLIIL(((C06IF) LJJIJIIJI()).LIZLLL, this, this.F);
                return;
            }
            return;
        }
        ReplayDataContext replayDataContextLIZIZ2 = C1704406f9.LIZIZ(((C06IF) LJJIJIIJI()).LIZLLL);
        if (replayDataContextLIZIZ2 != null && (interfaceC1702406epEl1 = replayDataContextLIZIZ2.el1()) != null && (value = interfaceC1702406epEl1.getValue()) != null) {
            c1819406xhLIZLLL2 = value.LIZLLL();
        }
        this.D = c1819406xhLIZLLL2;
        LJJJJI();
        C1819406xh c1819406xh = this.D;
        if (c1819406xh != null && (nextLiveData = c1819406xh.LIZIZ) != null) {
            nextLiveData.observe(this, this.E);
        }
        C1819406xh c1819406xh2 = this.D;
        if (c1819406xh2 == null || (mutableLiveData = c1819406xh2.LIZJ) == null) {
            return;
        }
        mutableLiveData.observe(this, this.E);
    }

    @Override // X.InterfaceC1631406Kf
    public void onEvent(C1528505rs event) {
        int i;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C1701306ee) {
            if (((C1701306ee) event).LIZ) {
                i = 4;
            } else {
                i = 0;
            }
            ViewGroup viewGroup = this.p;
            ViewGroup viewGroup2 = null;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playControlContainer");
                viewGroup = null;
            }
            viewGroup.setVisibility(i);
            ViewGroup viewGroup3 = this.v;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(i);
            }
            ViewGroup viewGroup4 = this.q;
            if (viewGroup4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("orientationControlContainer");
            } else {
                viewGroup2 = viewGroup4;
            }
            viewGroup2.setVisibility(i);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewLIZJ = inflater.LIZJ(LJJJIL().LJIIZILJ());
        this.o = viewLIZJ;
        if (viewLIZJ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            viewLIZJ = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.th6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.p = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.o;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sqb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.q = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view2 = this.o;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.hvh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.r = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View view3 = this.o;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view3 = null;
        }
        this.z = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.u28);
        View view4 = this.o;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view4 = null;
        }
        this.A = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.u26);
        View view5 = this.o;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view5 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.tjg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.s = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View view6 = this.o;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view6 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.u2j);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f1212t = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        if (LJJJIL().LJIIL()) {
            View view7 = this.o;
            if (view7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRootView");
                view7 = null;
            }
            this.w = (ReplaySeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id._4ae_res_0x7f0ac4ba);
            View view8 = this.o;
            if (view8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRootView");
                view8 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id._4af_res_0x7f0ac4bb);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
            this.x = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        }
        View view9 = this.o;
        if (view9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view9 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id._0hw_res_0x7f0aaca4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.u = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View view10 = this.o;
        if (view10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view10 = null;
        }
        this.v = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.xr6);
        View view11 = this.o;
        if (view11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view11 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view11, R.id.th0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.y = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View view12 = this.o;
        if (view12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view12 = null;
        }
        this.C = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view12, R.id._44o_res_0x7f0ac97f);
        View view13 = this.o;
        if (view13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view13 = null;
        }
        this.B = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view13, R.id.s0m);
        View view14 = this.o;
        if (view14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            return null;
        }
        return view14;
    }
}
