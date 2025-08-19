package X;

import Y.AObjectS143S0100000_3;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import com.bytedance.android.livesdk.chatroom.replay.player.seekbar.ReplaySeekBar;
import com.bytedance.android.livesdk.chatroom.replay.player.seekbar.ReplayVerticalProgressBarWidget;
import com.bytedance.android.livesdk.chatroom.replay.player.tips.ReplayPlayTipsWidget;
import com.bytedance.android.livesdk.chatroom.replay.player.viewcontrol.ReplayPlayerViewLockWidget;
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
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06ec, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1701106ec extends LiveTetris {
    public boolean A;
    public ViewGroup o;
    public ViewGroup p;
    public ViewGroup q;
    public ViewGroup r;
    public ViewGroup s;

    /* renamed from: t, reason: collision with root package name */
    public ViewGroup f1213t;
    public ReplaySeekBar u;
    public ViewGroup v;
    public ViewGroup w;
    public C1819406xh x;
    public final AObjectS143S0100000_3 y = new AObjectS143S0100000_3(this, 51);
    public final C1701406ef z = new PaidReplayCallback() { // from class: X.06ef
        @Override // com.bytedance.android.livesdkapi.replay.PaidReplayCallback
        public final void onFreePlayCountDown(long j) {
            PaidReplayCallback.DefaultImpls.onFreePlayCountDown(this, j);
        }

        @Override // com.bytedance.android.livesdkapi.replay.PaidReplayCallback
        public final void onStateUpdate(int i) {
            this.a.LJJJJ();
        }
    };

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final void LJJJIL() {
        InterfaceC1702406ep<InterfaceC1732506jg> interfaceC1702406epEl1;
        InterfaceC1732506jg value;
        C1819406xh c1819406xhLIZLLL;
        MutableLiveData<Boolean> mutableLiveData;
        if (this.A) {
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
        this.A = true;
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        if (((C1701206ed) ReplayRoomFragmentScopeUtil.LIZ(C1701206ed.class)).LJIILL()) {
            ViewGroup viewGroup = this.w;
            InterfaceC1701806ej interfaceC1701806ejLIZ = C1702806et.LIZ();
            if (interfaceC1701806ejLIZ != null) {
                clsLIZ = interfaceC1701806ejLIZ.LIZ();
            }
            if (viewGroup != null && clsLIZ != null) {
                LJJIL(viewGroup, clsLIZ, true, false, null);
            }
        }
    }

    public final void LJJJJ() {
        boolean z;
        C1819406xh c1819406xh;
        MutableLiveData<Boolean> mutableLiveData;
        NextLiveData<Boolean> nextLiveData;
        InterfaceC1819206xf interfaceC1819206xfLIZJ = C1704906fE.LIZJ();
        ViewGroup viewGroup = null;
        if (interfaceC1819206xfLIZJ != null && interfaceC1819206xfLIZJ.LJJII(((C06IF) LJJIJIIJI()).LIZLLL, Boolean.FALSE)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            InterfaceC1819206xf interfaceC1819206xfLIZJ2 = C1704906fE.LIZJ();
            if (interfaceC1819206xfLIZJ2 != null && interfaceC1819206xfLIZJ2.LJIJI(((C06IF) LJJIJIIJI()).LIZLLL)) {
                ViewGroup viewGroup2 = this.s;
                if (viewGroup2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressAreaContainer");
                } else {
                    viewGroup = viewGroup2;
                }
                UtilityKotlinExtentionsKt.LJII(viewGroup);
                return;
            }
            ViewGroup viewGroup3 = this.s;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressAreaContainer");
            } else {
                viewGroup = viewGroup3;
            }
            UtilityKotlinExtentionsKt.LJIIIZ(viewGroup);
            return;
        }
        C1819406xh c1819406xh2 = this.x;
        if ((c1819406xh2 != null && (nextLiveData = c1819406xh2.LIZIZ) != null && Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE)) || ((c1819406xh = this.x) != null && (mutableLiveData = c1819406xh.LIZJ) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE))) {
            ViewGroup viewGroup4 = this.s;
            if (viewGroup4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressAreaContainer");
            } else {
                viewGroup = viewGroup4;
            }
            UtilityKotlinExtentionsKt.LJII(viewGroup);
            return;
        }
        ViewGroup viewGroup5 = this.s;
        if (viewGroup5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressAreaContainer");
        } else {
            viewGroup = viewGroup5;
        }
        UtilityKotlinExtentionsKt.LJIIIZ(viewGroup);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void LJJIJLIJ() {
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iLIZJ;
        int iLIZJ2;
        MutableLiveData<Boolean> mutableLiveData;
        NextLiveData<Boolean> nextLiveData;
        InterfaceC1702406ep<InterfaceC1732506jg> interfaceC1702406epEl1;
        InterfaceC1732506jg value;
        InterfaceC1702406ep<InterfaceC1732506jg> interfaceC1702406epEl12;
        InterfaceC1732506jg value2;
        C1819406xh c1819406xhLIZLLL;
        MutableLiveData<Boolean> mutableLiveData2;
        ReplaySeekBar replaySeekBar;
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(C1701206ed.class);
        if (abstractC1711206gFLIZ.LJII() && abstractC1711206gFLIZ.LJIIL()) {
            z = true;
        } else {
            z = false;
        }
        C1819406xh c1819406xhLIZLLL2 = null;
        if (z && (replaySeekBar = this.u) != null) {
            ViewGroup viewGroup = this.s;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressAreaContainer");
                viewGroup = null;
            }
            viewGroup.setTranslationY(0.0f);
            ViewGroup viewGroup2 = this.s;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressAreaContainer");
                viewGroup2 = null;
            }
            LJJIL(viewGroup2, ReplayVerticalProgressBarWidget.class, false, false, new Object[]{replaySeekBar});
        } else {
            ViewGroup viewGroup3 = this.s;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressAreaContainer");
                viewGroup3 = null;
            }
            ViewGroup.LayoutParams layoutParams = viewGroup3.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                AbstractC1711206gF abstractC1711206gFLIZ2 = ReplayRoomFragmentScopeUtil.LIZ(C1701206ed.class);
                if (abstractC1711206gFLIZ2.LJII() && abstractC1711206gFLIZ2.LJI()) {
                    iLIZJ = C1621630sBy.LIZJ(6.0f);
                } else {
                    iLIZJ = C1621630sBy.LIZJ(12.0f);
                }
                marginLayoutParams.setMarginStart(iLIZJ);
                AbstractC1711206gF abstractC1711206gFLIZ3 = ReplayRoomFragmentScopeUtil.LIZ(C1701206ed.class);
                if (abstractC1711206gFLIZ3.LJII() && abstractC1711206gFLIZ3.LJI()) {
                    iLIZJ2 = C1621630sBy.LIZJ(6.0f);
                } else {
                    iLIZJ2 = C1621630sBy.LIZJ(12.0f);
                }
                marginLayoutParams.setMarginEnd(iLIZJ2);
            }
            ViewGroup viewGroup4 = this.s;
            if (viewGroup4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressAreaContainer");
                viewGroup4 = null;
            }
            viewGroup4.setTranslationY(C1621630sBy.LIZJ(105.0f));
            ViewGroup viewGroup5 = this.s;
            if (viewGroup5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressAreaContainer");
                viewGroup5 = null;
            }
            LJJIL(viewGroup5, C1718206hN.class, true, false, null);
        }
        LJJJIL();
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = ((C06IF) LJJIJIIJI()).LIZLLL;
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ != null && (interfaceC1702406epEl12 = replayDataContextLIZIZ.el1()) != null && (value2 = interfaceC1702406epEl12.getValue()) != null && (c1819406xhLIZLLL = value2.LIZLLL()) != null && (mutableLiveData2 = c1819406xhLIZLLL.LJ) != null) {
            mutableLiveData2.observe(this, new AObjectS143S0100000_3(this, 50));
        }
        InterfaceC1819206xf interfaceC1819206xfLIZJ = C1704906fE.LIZJ();
        if (interfaceC1819206xfLIZJ != null) {
            interfaceC1819206xfLIZJ.LJIILLIIL(((C06IF) LJJIJIIJI()).LIZLLL, this, new PaidReplayCallback() { // from class: X.06eg
                @Override // com.bytedance.android.livesdkapi.replay.PaidReplayCallback
                public final void onFreePlayCountDown(long j) {
                    PaidReplayCallback.DefaultImpls.onFreePlayCountDown(this, j);
                }

                @Override // com.bytedance.android.livesdkapi.replay.PaidReplayCallback
                public final void onStateUpdate(int i) {
                    if (i == 2) {
                        this.a.LJJJIL();
                    }
                }
            });
        }
        ViewGroup viewGroup6 = this.r;
        if (viewGroup6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playerTipContainer");
            viewGroup6 = null;
        }
        LJJIL(viewGroup6, ReplayPlayTipsWidget.class, true, false, null);
        AbstractC1711206gF abstractC1711206gFLIZ4 = ReplayRoomFragmentScopeUtil.LIZ(C1701206ed.class);
        if (!abstractC1711206gFLIZ4.LJII() || (abstractC1711206gFLIZ4.LJII() && abstractC1711206gFLIZ4.LJ())) {
            ViewGroup viewGroup7 = this.f1213t;
            if (viewGroup7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lockScreenContainer");
                viewGroup7 = null;
            }
            LJJIL(viewGroup7, ReplayPlayerViewLockWidget.class, true, false, null);
        }
        InterfaceC1819206xf interfaceC1819206xfLIZJ2 = C1704906fE.LIZJ();
        if (interfaceC1819206xfLIZJ2 != null && interfaceC1819206xfLIZJ2.LJJII(((C06IF) LJJIJIIJI()).LIZLLL, Boolean.FALSE)) {
            LJJJJ();
            InterfaceC1819206xf interfaceC1819206xfLIZJ3 = C1704906fE.LIZJ();
            if (interfaceC1819206xfLIZJ3 != null) {
                interfaceC1819206xfLIZJ3.LJIILLIIL(((C06IF) LJJIJIIJI()).LIZLLL, this, this.z);
                return;
            }
            return;
        }
        ReplayDataContext replayDataContextLIZIZ2 = C1704406f9.LIZIZ(((C06IF) LJJIJIIJI()).LIZLLL);
        if (replayDataContextLIZIZ2 != null && (interfaceC1702406epEl1 = replayDataContextLIZIZ2.el1()) != null && (value = interfaceC1702406epEl1.getValue()) != null) {
            c1819406xhLIZLLL2 = value.LIZLLL();
        }
        this.x = c1819406xhLIZLLL2;
        LJJJJ();
        C1819406xh c1819406xh = this.x;
        if (c1819406xh != null && (nextLiveData = c1819406xh.LIZIZ) != null) {
            nextLiveData.observe(this, this.y);
        }
        C1819406xh c1819406xh2 = this.x;
        if (c1819406xh2 == null || (mutableLiveData = c1819406xh2.LIZJ) == null) {
            return;
        }
        mutableLiveData.observe(this, this.y);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        View viewLIZJ = inflater.LIZJ(((C1701206ed) ReplayRoomFragmentScopeUtil.LIZ(C1701206ed.class)).LJIIZILJ());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.th6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.o = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.sqb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.p = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.hvh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.q = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.tjg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.r = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.u2j);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.s = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.tkx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.f1213t = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.u = (ReplaySeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.syg);
        this.v = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.u28);
        this.w = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.u26);
        return viewLIZJ;
    }
}
