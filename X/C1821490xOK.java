package X;

import Y.AObjectS173S0100000_36;
import android.content.ComponentCallbacks2;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.business.manager.xr.XRLiveCoreController;
import com.bytedance.android.xr.fusion.view.SingleMemberDisplayDelegate;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.statemachine.RoomState;
import com.bytedance.android.xr.xrsdk_api.base.ab.XrUseSurfaceViewExp;
import com.bytedance.android.xr.xrsdk_api.business.IAvCallViewController$AvCallPreviewStyle;
import com.bytedance.android.xr.xrsdk_api.business.livecore.DisplayViewSwitchType;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xOK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1821490xOK {
    public final View LIZ;
    public final SingleMemberDisplayDelegate LIZIZ;
    public final XrRoomInfo LIZJ;
    public final TransmitHandler LIZLLL;
    public IAvCallViewController$AvCallPreviewStyle LJ;
    public final C1822220xPV LJFF;
    public final RunnableC1822020xPB LJI;

    public final void LIZ() {
        LifecycleOwner lifecycleOwner;
        ComponentCallbacks2 currentActivity = XQContextImpl.LJIIIIZZ().getCurrentActivity();
        if ((currentActivity instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) currentActivity) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("xr/switch, startAutoSwitch, observe....owner is ");
            sb.append(lifecycleOwner);
            IMLog.i(StringBuilderCache.release(sb));
            this.LIZIZ.g.observe(lifecycleOwner, new AObjectS173S0100000_36(this, 6));
        }
    }

    public final void LIZJ() {
        IAvCallViewController$AvCallPreviewStyle iAvCallViewController$AvCallPreviewStyle = this.LJ;
        if (iAvCallViewController$AvCallPreviewStyle != IAvCallViewController$AvCallPreviewStyle.TRADITIONAL && iAvCallViewController$AvCallPreviewStyle != IAvCallViewController$AvCallPreviewStyle.INIT) {
            LIZIZ("single_trySwitchToSurfaceView");
            return;
        }
        IMLog.i("xr/switch, startAutoSwitch, realSwitch delay");
        QmiHandler.removeCallbacks2(this.LIZLLL, this.LJI);
        this.LIZLLL.postDelayed(this.LJI, PageSessionHandleDelay.DEFAULT);
    }

    public final void LIZIZ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        IMLog.i("xr/switch/core, single stop switch");
        QmiHandler.removeCallbacks2(this.LIZLLL, this.LJI);
        XRLiveCoreController.a.getClass();
        IXRLiveCore iXRLiveCore = XRLiveCoreController.d;
        if (iXRLiveCore != null) {
            iXRLiveCore.switchAllDisplayView(this.LIZ, false, true, from, DisplayViewSwitchType.both);
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0xPB] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0xK4, X.0xPV] */
    public C1821490xOK(View containerView, SingleMemberDisplayDelegate singleDelegate, XrRoomInfo xrRoomInfo) {
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(singleDelegate, "singleDelegate");
        this.LIZ = containerView;
        this.LIZIZ = singleDelegate;
        this.LIZJ = xrRoomInfo;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SingleDisplaySwitchHelper_<init>_mainHandler");
        this.LIZLLL = transmitHandler;
        ?? r1 = new InterfaceC1818850xK4() { // from class: X.0xPV
            @Override // X.InterfaceC1818850xK4
            public final void onAppBackgroundSwitch(boolean z) {
                if (z) {
                    this.LIZ.LIZIZ("enter_background");
                } else {
                    this.LIZ.LIZJ();
                }
            }
        };
        this.LJFF = r1;
        if (XrUseSurfaceViewExp.LIZ()) {
            C1818670xJm.LIZ(r1);
            if (xrRoomInfo != null) {
                xrRoomInfo.LJJJI(new InterfaceC1813980xCD() { // from class: X.0xO1
                    @Override // X.InterfaceC1813980xCD
                    public final void LJ(RoomState fromState, RoomState toState, Object obj) {
                        Intrinsics.checkNotNullParameter(fromState, "fromState");
                        Intrinsics.checkNotNullParameter(toState, "toState");
                        RoomState.Companion.getClass();
                        if (C1814930xDk.LIZIZ(toState)) {
                            this.a.LIZJ.LJJJJJ(this);
                            C1818670xJm.LIZJ(this.a.LJFF);
                        }
                    }

                    @Override // X.InterfaceC1813980xCD
                    public final void LJFF(XrRoomInfo xrRoomInfo2, RoomState roomState, RoomState roomState2, Object obj) {
                        C1442905e4.LIZ(xrRoomInfo2, roomState, roomState2);
                    }
                });
            }
        }
        this.LJI = new Runnable() { // from class: X.0xPB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IMLog.i("xr/switch/core, single start switch");
                XRLiveCoreController.a.getClass();
                IXRLiveCore iXRLiveCore = XRLiveCoreController.d;
                if (iXRLiveCore != null) {
                    iXRLiveCore.switchAllDisplayView(this.a.LIZ, true, false, "DisplaySwitchHelper_switchRunnable", DisplayViewSwitchType.localOnly);
                }
            }
        };
    }
}
