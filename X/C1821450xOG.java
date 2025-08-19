package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.business.manager.xr.XRLiveCoreController;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.floating.IXrFloatWindow;
import com.bytedance.android.xr.floating.XrCallingFloatWindowController;
import com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.statemachine.RoomState;
import com.bytedance.android.xr.xrsdk_api.base.ab.XrUseSurfaceViewExp;
import com.bytedance.android.xr.xrsdk_api.business.livecore.DisplayViewSwitchType;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xOG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1821450xOG {
    public final View LIZ;
    public final XrRoomInfo LIZIZ;
    public final TransmitHandler LIZJ;
    public final RunnableC1821460xOH LIZLLL;
    public final C1821480xOJ LJ;

    public final void LIZ() {
        IMLog.i("xr/switch, FloatDisplaySwitchHelper switchToSurfaceView");
        QmiHandler.removeCallbacks2(this.LIZJ, this.LIZLLL);
        this.LIZJ.postDelayed(this.LIZLLL, PageSessionHandleDelay.DEFAULT);
    }

    public final void LIZIZ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        IMLog.i("xr/switch/core, float stop switch");
        QmiHandler.removeCallbacks2(this.LIZJ, this.LIZLLL);
        XRLiveCoreController.a.getClass();
        IXRLiveCore iXRLiveCore = XRLiveCoreController.d;
        if (iXRLiveCore != null) {
            iXRLiveCore.switchAllDisplayView(this.LIZ, false, true, from, DisplayViewSwitchType.both);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0xOH] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0xK4, X.0xOJ] */
    public C1821450xOG(View view, XrRoomInfo xrRoomInfo) {
        this.LIZ = view;
        this.LIZIZ = xrRoomInfo;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FloatDisplaySwitchHelper_<init>_mainHandler");
        this.LIZJ = transmitHandler;
        this.LIZLLL = new Runnable() { // from class: X.0xOH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                View view2;
                float scaleY;
                ViewGroup viewGroup;
                View view3 = this.a.LIZ;
                View view4 = null;
                if (view3 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.itk);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                }
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewGroup) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.itl)) != null) {
                    int childCount = viewGroup.getChildCount();
                    view2 = null;
                    for (int i = 0; i < childCount; i++) {
                        View childAt = viewGroup.getChildAt(i);
                        if (childAt instanceof C1821610xOW) {
                            C1821510xOM currentModel = ((MemberInfoDisplayView) childAt).getCurrentModel();
                            if (currentModel != null && currentModel.LIZ == XrUserManager.LIZJ()) {
                                view4 = childAt;
                            } else {
                                view2 = childAt;
                            }
                        }
                    }
                } else {
                    view2 = null;
                }
                float scaleY2 = 1.0f;
                if (view4 != null) {
                    scaleY = view4.getScaleY();
                } else {
                    scaleY = 1.0f;
                }
                if (view2 != null) {
                    scaleY2 = view2.getScaleY();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("xr/switch/core, float start switch, localScaleY = ");
                sb.append(scaleY);
                sb.append(", remoteScaleY = ");
                sb.append(scaleY2);
                IMLog.i(StringBuilderCache.release(sb));
                if (scaleY < scaleY2) {
                    XRLiveCoreController.a.getClass();
                    IXRLiveCore iXRLiveCore = XRLiveCoreController.d;
                    if (iXRLiveCore != null) {
                        iXRLiveCore.switchAllDisplayView(this.a.LIZ, true, false, "FloatDisplaySwitchHelper_switchRunnable", DisplayViewSwitchType.localOnly);
                    }
                }
            }
        };
        ?? r2 = new InterfaceC1818850xK4() { // from class: X.0xOJ
            @Override // X.InterfaceC1818850xK4
            public final void onAppBackgroundSwitch(boolean z) {
                if (z) {
                    this.LIZ.LIZIZ("enter_background");
                } else {
                    this.LIZ.LIZ();
                }
            }
        };
        this.LJ = r2;
        if (XrUseSurfaceViewExp.LIZ()) {
            InterfaceC1328140kYb interfaceC1328140kYb = new InterfaceC1328140kYb() { // from class: X.0xOI
                @Override // X.InterfaceC1328140kYb
                public final void LIZ() {
                    IMLog.i("xr/switch, FloatDisplaySwitchHelper onStartFold");
                    this.LIZ.LIZIZ("onFold");
                }

                @Override // X.InterfaceC1328140kYb
                public final void LIZIZ() {
                    IMLog.i("xr/switch, FloatDisplaySwitchHelper onEndFold");
                    this.LIZ.LIZ();
                }
            };
            XrCallingFloatWindowController.i = interfaceC1328140kYb;
            IXrFloatWindow iXrFloatWindow = XrCallingFloatWindowController.b;
            if (iXrFloatWindow != null) {
                iXrFloatWindow.LJIJI(interfaceC1328140kYb);
            }
            C1818670xJm.LIZ(r2);
            if (xrRoomInfo != null) {
                xrRoomInfo.LJJJI(new InterfaceC1813980xCD() { // from class: X.0xOF
                    @Override // X.InterfaceC1813980xCD
                    public final void LJ(RoomState fromState, RoomState toState, Object obj) {
                        Intrinsics.checkNotNullParameter(fromState, "fromState");
                        Intrinsics.checkNotNullParameter(toState, "toState");
                        RoomState.Companion.getClass();
                        if (C1814930xDk.LIZIZ(toState)) {
                            this.a.LIZIZ.LJJJJJ(this);
                            C1818670xJm.LIZJ(this.a.LJ);
                        }
                    }

                    @Override // X.InterfaceC1813980xCD
                    public final void LJFF(XrRoomInfo xrRoomInfo2, RoomState roomState, RoomState roomState2, Object obj) {
                        C1442905e4.LIZ(xrRoomInfo2, roomState, roomState2);
                    }
                });
            }
        }
    }
}
