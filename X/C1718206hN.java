package X;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.replay.player.seekbar.ReplayProgressBarHelper;
import com.bytedance.android.livesdk.chatroom.replay.player.seekbar.ReplayProgressBarWidget;
import com.bytedance.android.livesdk.chatroom.replay.player.seekbar.ReplaySeekBar;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

@PlayerViewControl(key = PlayerViewControl.KEY.ProgressBar, needDynamicControl = true, type = PlayerViewControl.Type.BOTTOM)
/* renamed from: X.06hN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1718206hN extends ReplayProgressBarWidget implements InterfaceC1668106Yi {
    public boolean k;
    public Boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final ViewTreeObserverOnGlobalLayoutListenerC1717306hE f1219m = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.06hE
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            View view;
            final C1718206hN c1718206hN = this.a;
            c1718206hN.getClass();
            ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
            if (ReplayRoomFragmentScopeUtil.LIZ(C1701206ed.class).LJFF() && (view = c1718206hN.contentView) != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.06hD
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        final ReplaySeekBar replaySeekBarLg = c1718206hN.Lg();
                        final C1718206hN c1718206hN2 = c1718206hN;
                        TimonTransmit.android_view_View_post(replaySeekBarLg, new Runnable() { // from class: X.06fn
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                int width;
                                int iLJFF;
                                Pair pair;
                                int[] iArr = new int[2];
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(replaySeekBarLg, iArr);
                                int[] iArr2 = new int[2];
                                replaySeekBarLg.setCircleMarkHeightAppend(1.0f);
                                View view2 = c1718206hN2.contentView;
                                if (view2 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view2, iArr2);
                                }
                                ReplayFragmentScope replayFragmentScope2 = ReplayRoomFragmentScopeUtil.LIZ;
                                AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(C1701206ed.class);
                                View view3 = c1718206hN2.contentView;
                                if (view3 != null) {
                                    width = view3.getWidth();
                                } else {
                                    width = 0;
                                }
                                abstractC1711206gFLIZ.getClass();
                                if (!abstractC1711206gFLIZ.LJII()) {
                                    pair = new Pair(Integer.valueOf((-iArr[0]) + iArr2[0] + UtilityKotlinExtentionsKt.LIZJ(14)), Integer.valueOf((((-iArr[0]) + iArr2[0]) + width) - UtilityKotlinExtentionsKt.LIZJ(14)));
                                } else {
                                    if (abstractC1711206gFLIZ.LJIIIZ()) {
                                        iLJFF = C847640X6x.LIZLLL();
                                    } else {
                                        iLJFF = C847640X6x.LJFF();
                                    }
                                    pair = new Pair(Integer.valueOf((-iArr[0]) + UtilityKotlinExtentionsKt.LIZJ(18)), Integer.valueOf((iLJFF - iArr[0]) - UtilityKotlinExtentionsKt.LIZJ(18)));
                                }
                                int iIntValue = ((Number) pair.getFirst()).intValue();
                                int iIntValue2 = ((Number) pair.getSecond()).intValue();
                                replaySeekBarLg.setSlideLeft(iIntValue);
                                replaySeekBarLg.setSlideRight(iIntValue2);
                            }
                        });
                    }
                });
            }
        }
    };

    @Override // com.bytedance.android.livesdk.chatroom.replay.player.seekbar.ReplayProgressBarWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay.player.seekbar.ReplayProgressBarWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        super.onUnload();
        ViewTreeObserver viewTreeObserver = Lg().getViewTreeObserver();
        if (viewTreeObserver != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this.f1219m);
        }
    }

    @Override // X.InterfaceC1668106Yi
    public final boolean canControlByPlayer(PlayerViewControl.KEY key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (key != PlayerViewControl.KEY.ProgressBar || !Intrinsics.areEqual(this.l, Boolean.TRUE)) {
            return true;
        }
        return !this.k;
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay.player.seekbar.ReplayProgressBarWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        View view;
        super.onLoad(objArr);
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        if (ReplayRoomFragmentScopeUtil.LIZ(C1701206ed.class).LJFF() && (view = this.contentView) != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.06hQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final ReplaySeekBar replaySeekBarLg = this.a.Lg();
                    TimonTransmit.android_view_View_post(replaySeekBarLg, new Runnable() { // from class: X.06hY
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            replaySeekBarLg.setProgressHeight(C1621630sBy.LIZJ(3.0f));
                            replaySeekBarLg.setSlideStyleDiff(true);
                            ReplaySeekBar replaySeekBar = replaySeekBarLg;
                            replaySeekBar.H1 = true;
                            replaySeekBar.C1 = true;
                            replaySeekBar.L1 = false;
                            replaySeekBar.LJIIL(C1621630sBy.LIZJ(5.0f), C1621630sBy.LIZJ(24.0f));
                            replaySeekBarLg.setProgressSlideHeight(C1621630sBy.LIZJ(16.0f));
                        }
                    });
                }
            });
        }
        ViewTreeObserver viewTreeObserver = Lg().getViewTreeObserver();
        if (viewTreeObserver != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this.f1219m);
        }
        ReplayProgressBarHelper replayProgressBarHelperJg = Jg();
        if (replayProgressBarHelperJg != null) {
            replayProgressBarHelperJg.LJIIJ = true;
        }
        ReplayProgressBarHelper replayProgressBarHelperJg2 = Jg();
        if (replayProgressBarHelperJg2 != null) {
            replayProgressBarHelperJg2.LJIIIZ = new InterfaceC1717806hJ() { // from class: X.06hO
                @Override // X.InterfaceC1717806hJ
                public final void LIZ() {
                    Boolean boolValueOf;
                    C06YM c06ymProvideVSPlayerViewControlService;
                    C06YM c06ymProvideVSPlayerViewControlService2;
                    C06YM c06ymProvideVSPlayerViewControlService3;
                    C1718206hN c1718206hN = this.LIZ;
                    InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
                    if (interfaceC1669606YxLJ != null && (c06ymProvideVSPlayerViewControlService3 = interfaceC1669606YxLJ.provideVSPlayerViewControlService(this.LIZ.dataCenter)) != null) {
                        boolValueOf = Boolean.valueOf(c06ymProvideVSPlayerViewControlService3.getVisibilityStatus());
                    } else {
                        boolValueOf = null;
                    }
                    c1718206hN.l = boolValueOf;
                    this.LIZ.Lg().LJIIIZ();
                    UtilityKotlinExtentionsKt.LJIIIIZZ(this.LIZ.Ig());
                    UtilityKotlinExtentionsKt.LJIIIIZZ(this.LIZ.Kg());
                    C1718206hN c1718206hN2 = this.LIZ;
                    c1718206hN2.k = true;
                    if (Intrinsics.areEqual(c1718206hN2.l, Boolean.TRUE)) {
                        InterfaceC1669606Yx interfaceC1669606YxLJ2 = C1704906fE.LJ();
                        if (interfaceC1669606YxLJ2 != null && (c06ymProvideVSPlayerViewControlService2 = interfaceC1669606YxLJ2.provideVSPlayerViewControlService(this.LIZ.dataCenter)) != null) {
                            c06ymProvideVSPlayerViewControlService2.setVisibilityStatus(false);
                            return;
                        }
                        return;
                    }
                    InterfaceC1669606Yx interfaceC1669606YxLJ3 = C1704906fE.LJ();
                    if (interfaceC1669606YxLJ3 == null || (c06ymProvideVSPlayerViewControlService = interfaceC1669606YxLJ3.provideVSPlayerViewControlService(this.LIZ.dataCenter)) == null) {
                        return;
                    }
                    c06ymProvideVSPlayerViewControlService.LIZ(PlayerViewControl.KEY.ProgressBar, true);
                }

                @Override // X.InterfaceC1717806hJ
                public final void LIZIZ() {
                    C06YM c06ymProvideVSPlayerViewControlService;
                    C06YM c06ymProvideVSPlayerViewControlService2;
                    C1718206hN c1718206hN = this.LIZ;
                    c1718206hN.k = false;
                    c1718206hN.Lg().LJIIJ();
                    UtilityKotlinExtentionsKt.LJIIIZ(this.LIZ.Ig());
                    UtilityKotlinExtentionsKt.LJIIIZ(this.LIZ.Kg());
                    if (Intrinsics.areEqual(this.LIZ.l, Boolean.TRUE)) {
                        InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
                        if (interfaceC1669606YxLJ != null && (c06ymProvideVSPlayerViewControlService2 = interfaceC1669606YxLJ.provideVSPlayerViewControlService(this.LIZ.dataCenter)) != null) {
                            c06ymProvideVSPlayerViewControlService2.setVisibilityStatus(true);
                            return;
                        }
                        return;
                    }
                    InterfaceC1669606Yx interfaceC1669606YxLJ2 = C1704906fE.LJ();
                    if (interfaceC1669606YxLJ2 == null || (c06ymProvideVSPlayerViewControlService = interfaceC1669606YxLJ2.provideVSPlayerViewControlService(this.LIZ.dataCenter)) == null) {
                        return;
                    }
                    c06ymProvideVSPlayerViewControlService.LIZ(PlayerViewControl.KEY.ProgressBar, false);
                }
            };
        }
    }
}
