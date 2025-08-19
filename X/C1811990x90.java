package X;

import android.view.View;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.business.ab.XrCallLayoutOpt;
import com.bytedance.android.xr.business.ab.XrClearInnerPush;
import com.bytedance.android.xr.business.ab.XrEffectIconOpt;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.business.event.interceptor.XrtcCommonParamInterceptor;
import com.bytedance.android.xr.business.manager.xr.device.XrCollectDeviceManager;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.fusion.business.XrGameSceneManager;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.group.room.RoomRole;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.impl.settings.XrConfigFetchImpl;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.SafeNotifyHelper;
import com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi;
import com.bytedance.android.xr.xrsdk_api.model.EBizInfo;
import com.bytedance.android.xrsdk.api.model.AwemeCallExtraParam;
import com.bytedance.android.xrtc.host.XrtcHostServiceImpl;
import com.bytedance.android.xrtc.host.XrtcImProxyImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.rocket.android.rtc.ui.component.AvCallComponentStateHelper$xrConfigFetchApi$2;
import com.rocket.android.rtc.ui.component.XrComponentController$2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0x90, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1811990x90 extends AbstractC1811940x8v {
    public final Function0<List<InterfaceC1812000x91>> LJI;
    public final String LJII;
    public boolean LJIIIIZZ;
    public final Lazy LJIIIZ;

    static {
        new Object() { // from class: X.0x96
        };
    }

    public final void LJIIIZ() {
        RoomRole roomRole;
        AbstractC1814990xDq abstractC1814990xDq;
        XrRoomInfo xrRoomInfo = this.LIZJ;
        if (xrRoomInfo != null) {
            roomRole = xrRoomInfo.LIZ;
        } else {
            roomRole = null;
        }
        if (roomRole == RoomRole.CALLEE && xrRoomInfo != null && (abstractC1814990xDq = xrRoomInfo.LJJIIZ) != null && abstractC1814990xDq.LJI()) {
            LJI();
        }
    }

    public final int LJIIIIZZ() {
        XrEvnModel xrEvnModel;
        XrRoomInfo xrRoomInfo;
        XrGameSceneManager xrGameSceneManagerLJIJJLI;
        XrRoomInfo xrRoomInfo2 = this.LIZJ;
        if (xrRoomInfo2 == null || (xrEvnModel = xrRoomInfo2.LJI) == null || xrEvnModel.isFloatWindow()) {
            return 0;
        }
        XrFeedShareSceneManager.a.getClass();
        if ((!XrFeedShareSceneManager.LJIILLIIL() && ((xrRoomInfo = this.LIZJ) == null || (xrGameSceneManagerLJIJJLI = xrRoomInfo.LJIJJLI()) == null || !xrGameSceneManagerLJIJJLI.LJII() || !C1820480xMh.LIZ(this.LIZJ))) || XrFeedShareSceneManager.LJI()) {
            return 0;
        }
        return 8;
    }

    @Override // X.AbstractC1811940x8v
    public final void LIZLLL() {
        boolean zLJJIJIL;
        XrEvnModel xrEvnModel;
        View view;
        View view2;
        View view3;
        View view4;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "AvCallComponentStateHelper", "onStateAccept. ", 1);
        for (InterfaceC1812000x91 interfaceC1812000x91 : this.LJI.invoke()) {
            C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "AvCallComponentStateHelper", "onStateAccept.. ", 1);
            XrRoomInfo xrRoomInfo = this.LIZJ;
            if (xrRoomInfo != null) {
                zLJJIJIL = xrRoomInfo.LJJIJIL();
            } else {
                zLJJIJIL = true;
            }
            if (!zLJJIJIL) {
                LJIIZILJ(interfaceC1812000x91, 0);
                LJIIJJI(interfaceC1812000x91);
                XrRoomInfo xrRoomInfo2 = this.LIZJ;
                if (xrRoomInfo2 != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfo2.LJIIIZ()) != null && !xrCollectDeviceManagerLJIIIZ.LIZLLL()) {
                    LJIJJLI(interfaceC1812000x91);
                } else {
                    LJIL(interfaceC1812000x91);
                }
            }
            LJIJ(interfaceC1812000x91, LJIIIIZZ());
            InterfaceC1811970x8y interfaceC1811970x8y = interfaceC1812000x91.LIZJ().LIZ.LIZLLL;
            if (interfaceC1811970x8y != null && (view4 = interfaceC1811970x8y.getView()) != null) {
                view4.setAlpha(1.0f);
            }
            InterfaceC1811970x8y interfaceC1811970x8y2 = interfaceC1812000x91.LIZJ().LIZ.LIZLLL;
            if (interfaceC1811970x8y2 != null && (view3 = interfaceC1811970x8y2.getView()) != null) {
                view3.setClickable(true);
            }
            LJIJI(interfaceC1812000x91);
            InterfaceC1811970x8y interfaceC1811970x8y3 = interfaceC1812000x91.LIZJ().LIZ.LJFF;
            if (interfaceC1811970x8y3 != null && (view2 = interfaceC1811970x8y3.getView()) != null) {
                C1822360xPj.LJI(view2);
            }
            InterfaceC1811970x8y interfaceC1811970x8y4 = interfaceC1812000x91.LIZIZ().LIZ.LJIIJJI;
            if (interfaceC1811970x8y4 != null && (view = interfaceC1811970x8y4.getView()) != null) {
                C1822360xPj.LJFF(view);
            }
            InterfaceC1811970x8y interfaceC1811970x8y5 = interfaceC1812000x91.LIZIZ().LIZ.LJIIL;
            if (interfaceC1811970x8y5 != null) {
                View view5 = interfaceC1811970x8y5.getView();
                if (view5 != null) {
                    C1822360xPj.LJI(view5);
                }
                interfaceC1811970x8y5.LIZIZ(null, XQContext.INSTANCE.getContextSecurity().getResources().getText(R.string.__res_0x7f11ba01).toString());
            }
            XrRoomInfo xrRoomInfo3 = this.LIZJ;
            if (xrRoomInfo3 != null && (xrEvnModel = xrRoomInfo3.LJI) != null && xrEvnModel.getEnableZoom()) {
                LJIILLIIL(interfaceC1812000x91, 0);
            } else {
                LJIILLIIL(interfaceC1812000x91, 8);
            }
        }
    }

    @Override // X.AbstractC1811940x8v
    public final void LJII() {
        View view;
        View view2;
        View view3;
        View view4;
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "AvCallComponentStateHelper", "onStateWaitClose. ", 1);
        for (InterfaceC1812000x91 interfaceC1812000x91 : this.LJI.invoke()) {
            C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "AvCallComponentStateHelper", "onStateWaitClose.. ", 1);
            InterfaceC1811970x8y interfaceC1811970x8y = interfaceC1812000x91.LIZIZ().LIZ.LJIIL;
            if (interfaceC1811970x8y != null) {
                interfaceC1811970x8y.LIZIZ(Integer.valueOf(R.string.__res_0x7f11ba05), null);
            }
            InterfaceC1811970x8y interfaceC1811970x8y2 = interfaceC1812000x91.LIZIZ().LIZ.LJIIJJI;
            if (interfaceC1811970x8y2 != null && (view4 = interfaceC1811970x8y2.getView()) != null) {
                C1822360xPj.LJFF(view4);
            }
            LJIIZILJ(interfaceC1812000x91, 8);
            InterfaceC1811970x8y interfaceC1811970x8y3 = interfaceC1812000x91.LIZJ().LIZ.LJIILLIIL;
            C1812410x9g c1812410x9g = C1812410x9g.LIZ;
            if (interfaceC1811970x8y3 != null) {
                view = interfaceC1811970x8y3.getView();
            } else {
                view = null;
            }
            c1812410x9g.getClass();
            C1812410x9g.LIZLLL(8, view);
            InterfaceC1811970x8y interfaceC1811970x8y4 = interfaceC1812000x91.LIZJ().LIZ.LJIJI;
            if (interfaceC1811970x8y4 != null && (view3 = interfaceC1811970x8y4.getView()) != null) {
                C1822360xPj.LJFF(view3);
            }
            InterfaceC1811970x8y interfaceC1811970x8y5 = interfaceC1812000x91.LIZJ().LIZ.LJIILL;
            if (interfaceC1811970x8y5 != null && (view2 = interfaceC1811970x8y5.getView()) != null) {
                C1822360xPj.LJFF(view2);
            }
            LJIIL(interfaceC1812000x91, 8);
            LJIILIIL(interfaceC1812000x91, 8);
        }
    }

    @Override // X.AbstractC1811940x8v
    public final void LJI() throws JSONException {
        boolean zIsAutoAccept;
        int i;
        boolean z;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        XrEvnModel xrEvnModel;
        XrEvnModel xrEvnModel2;
        ServerRoomParticipant serverRoomParticipantLJIIJ;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        View view;
        View view2;
        View view3;
        XrEvnModel xrEvnModel3;
        XrRoomInfo xrRoomInfo = this.LIZJ;
        if (xrRoomInfo != null && (xrEvnModel3 = xrRoomInfo.LJI) != null) {
            zIsAutoAccept = xrEvnModel3.isAutoAccept();
        } else {
            zIsAutoAccept = false;
        }
        XrFeedShareSceneManager.a.getClass();
        boolean zLJIILLIIL = XrFeedShareSceneManager.LJIILLIIL();
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStateRinging. isAutoAccept=");
        sb.append(zIsAutoAccept);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallComponentStateHelper", StringBuilderCache.release(sb), 1);
        if (!zIsAutoAccept) {
            if (zLJIILLIIL) {
                Lazy lazy = SafeNotifyHelper.LIZ;
                if (!SafeNotifyHelper.LIZ(this.LIZJ) && !C1816950xH0.LJII(this.LIZJ)) {
                    return;
                }
            }
            for (InterfaceC1812000x91 interfaceC1812000x91 : this.LJI.invoke()) {
                C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "AvCallComponentStateHelper", "onStateRinging.. ", 1);
                InterfaceC1811970x8y interfaceC1811970x8y = interfaceC1812000x91.LIZIZ().LIZ.LJIIJJI;
                if (interfaceC1811970x8y != null && (view3 = interfaceC1811970x8y.getView()) != null) {
                    C1822360xPj.LJI(view3);
                }
                InterfaceC1811970x8y interfaceC1811970x8y2 = interfaceC1812000x91.LIZIZ().LIZ.LJIIL;
                if (interfaceC1811970x8y2 != null) {
                    View view4 = interfaceC1811970x8y2.getView();
                    if (view4 != null) {
                        C1822360xPj.LJI(view4);
                    }
                    interfaceC1811970x8y2.LIZIZ(null, XQContext.INSTANCE.getContextSecurity().getResources().getText(R.string.__res_0x7f11ba06).toString());
                }
                LJIJJ(interfaceC1812000x91);
                LJIILJJIL(interfaceC1812000x91, 8);
                LJIJ(interfaceC1812000x91, LJIIIIZZ());
                InterfaceC1811970x8y interfaceC1811970x8y3 = interfaceC1812000x91.LIZJ().LIZ.LIZLLL;
                if (interfaceC1811970x8y3 != null && (view2 = interfaceC1811970x8y3.getView()) != null) {
                    view2.setAlpha(0.5f);
                }
                InterfaceC1811970x8y interfaceC1811970x8y4 = interfaceC1812000x91.LIZJ().LIZ.LIZLLL;
                if (interfaceC1811970x8y4 != null && (view = interfaceC1811970x8y4.getView()) != null) {
                    view.setClickable(false);
                }
                LJIIZILJ(interfaceC1812000x91, 8);
                LJIIJJI(interfaceC1812000x91);
                LJIJI(interfaceC1812000x91);
                XrRoomInfo xrRoomInfo2 = this.LIZJ;
                if (xrRoomInfo2 != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfo2.LJIIIZ()) != null && !xrCollectDeviceManagerLJIIIZ.LIZLLL()) {
                    LJIIJ(interfaceC1812000x91, 8);
                    LJIJJLI(interfaceC1812000x91);
                } else {
                    LJIL(interfaceC1812000x91);
                    LJIIJ(interfaceC1812000x91, 0);
                }
                XrRoomInfo xrRoomInfo3 = this.LIZJ;
                if (xrRoomInfo3 != null && (serverRoomParticipantLJIIJ = xrRoomInfo3.LJIIJ()) != null && serverRoomParticipantLJIIJ.isCameraOff()) {
                    if (XrCallLayoutOpt.LIZ()) {
                        i = R.drawable.__res_0x7f087520;
                    } else {
                        i = R.drawable.__res_0x7f080197;
                    }
                } else if (XrCallLayoutOpt.LIZ()) {
                    i = R.drawable.__res_0x7f087521;
                } else {
                    i = R.drawable.__res_0x7f080198;
                }
                if (interfaceC1811970x8y != null) {
                    interfaceC1811970x8y.LIZJ(Integer.valueOf(i));
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("xr/innerpush, show Zoom Icon ExpOpen = ");
                boolean z2 = XrClearInnerPush.LIZJ;
                sb2.append(z2);
                sb2.append(", enableZoom = ");
                if (xrRoomInfo3 != null && (xrEvnModel2 = xrRoomInfo3.LJI) != null && xrEvnModel2.getEnableZoom()) {
                    z = true;
                } else {
                    z = false;
                }
                sb2.append(z);
                sb2.append(", roomInfo.isCoPlayWatch() = ");
                if (xrRoomInfo3 != null) {
                    boolValueOf = Boolean.valueOf(xrRoomInfo3.LJJIIJ());
                } else {
                    boolValueOf = null;
                }
                sb2.append(boolValueOf);
                sb2.append(" roomInfo.isCoPlayGame() = ");
                if (xrRoomInfo3 != null) {
                    boolValueOf2 = Boolean.valueOf(xrRoomInfo3.LJJIII());
                } else {
                    boolValueOf2 = null;
                }
                sb2.append(boolValueOf2);
                IMLog.i(StringBuilderCache.release(sb2));
                if (z2 && xrRoomInfo3 != null && (xrEvnModel = xrRoomInfo3.LJI) != null && xrEvnModel.getEnableZoom() && !xrRoomInfo3.LJJIIJ() && !xrRoomInfo3.LJJIII()) {
                    LJIILLIIL(interfaceC1812000x91, 0);
                } else {
                    LJIILLIIL(interfaceC1812000x91, 8);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0182  */
    @Override // X.AbstractC1811940x8v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 525
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1811990x90.LJ():void");
    }

    @Override // X.AbstractC1811940x8v
    public final void LJFF() throws JSONException {
        boolean z;
        boolean z2;
        String strLJIIZILJ;
        View view;
        View view2;
        Boolean boolValueOf;
        View view3;
        XrEvnModel xrEvnModel;
        AwemeCallExtraParam.CustomerCallParams customerCallParams;
        XrRoomInfo xrRoomInfo;
        View view4;
        ServerRoom serverRoom;
        C1816900xGv roomMetaData;
        EBizInfo eBizInfoLJFF;
        ServerRoom serverRoom2;
        C1816900xGv roomMetaData2;
        EBizInfo eBizInfoLJFF2;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        View view5;
        String strLJIIZILJ2;
        View view6;
        View view7;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ2;
        View view8;
        View view9;
        View view10;
        XrEvnModel xrEvnModel2;
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "AvCallComponentStateHelper", "onStateOnCall. ", 1);
        for (InterfaceC1812000x91 interfaceC1812000x91 : this.LJI.invoke()) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallComponentStateHelper", "onStateOnCall.. ", 1);
            LJIIZILJ(interfaceC1812000x91, 0);
            LJIJI(interfaceC1812000x91);
            XrRoomInfo xrRoomInfo2 = this.LIZJ;
            if (xrRoomInfo2 != null && (xrEvnModel2 = xrRoomInfo2.LJI) != null && xrEvnModel2.getEnableZoom()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                LJIILLIIL(interfaceC1812000x91, 0);
            } else {
                LJIILLIIL(interfaceC1812000x91, 8);
            }
            InterfaceC1811970x8y interfaceC1811970x8y = interfaceC1812000x91.LIZJ().LIZ.LJFF;
            if (interfaceC1811970x8y != null && (view10 = interfaceC1811970x8y.getView()) != null) {
                C1822360xPj.LJI(view10);
            }
            LJIJ(interfaceC1812000x91, LJIIIIZZ());
            InterfaceC1811970x8y interfaceC1811970x8y2 = interfaceC1812000x91.LIZJ().LIZ.LIZLLL;
            if (interfaceC1811970x8y2 != null && (view9 = interfaceC1811970x8y2.getView()) != null) {
                view9.setAlpha(1.0f);
            }
            InterfaceC1811970x8y interfaceC1811970x8y3 = interfaceC1812000x91.LIZJ().LIZ.LIZLLL;
            if (interfaceC1811970x8y3 != null && (view8 = interfaceC1811970x8y3.getView()) != null) {
                view8.setClickable(true);
            }
            LJIIJJI(interfaceC1812000x91);
            XrRoomInfo xrRoomInfo3 = this.LIZJ;
            if (xrRoomInfo3 != null && (xrCollectDeviceManagerLJIIIZ2 = xrRoomInfo3.LJIIIZ()) != null && !xrCollectDeviceManagerLJIIIZ2.LJ()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                XrRoomInfo xrRoomInfo4 = this.LIZJ;
                if (xrRoomInfo4 != null) {
                    strLJIIZILJ2 = xrRoomInfo4.LJIIZILJ();
                } else {
                    strLJIIZILJ2 = null;
                }
                C1814480xD1.LIZLLL(strLJIIZILJ2);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallComponentStateHelper", "update2MicrophoneOffUI. ", 1);
                InterfaceC1811970x8y interfaceC1811970x8y4 = interfaceC1812000x91.LIZJ().LIZ.LIZLLL;
                InterfaceC1811970x8y interfaceC1811970x8y5 = interfaceC1812000x91.LIZJ().LIZ.LJ;
                if (interfaceC1811970x8y4 != null) {
                    interfaceC1811970x8y4.LIZ(false);
                }
                if (interfaceC1811970x8y5 != null) {
                    interfaceC1811970x8y5.LIZ(false);
                }
                if (interfaceC1811970x8y4 != null) {
                    interfaceC1811970x8y4.LIZJ(Integer.valueOf(R.drawable.__res_0x7f087527));
                }
                if (interfaceC1811970x8y5 != null) {
                    interfaceC1811970x8y5.LIZJ(Integer.valueOf(R.drawable.__res_0x7f087527));
                }
                C1812410x9g c1812410x9g = C1812410x9g.LIZ;
                if (interfaceC1811970x8y4 != null) {
                    view6 = interfaceC1811970x8y4.getView();
                } else {
                    view6 = null;
                }
                XQContext xQContext = XQContext.INSTANCE;
                C1812410x9g.LJFF(c1812410x9g, 2, view6, false, xQContext.getContextSecurity().getResources().getString(R.string.__res_0x7f11bae7), this.LJII, false, 68);
                if (interfaceC1811970x8y5 != null) {
                    view7 = interfaceC1811970x8y5.getView();
                } else {
                    view7 = null;
                }
                C1812410x9g.LJFF(c1812410x9g, 2, view7, false, xQContext.getContextSecurity().getResources().getString(R.string.__res_0x7f11bae7), this.LJII, false, 68);
            } else {
                XrRoomInfo xrRoomInfo5 = this.LIZJ;
                if (xrRoomInfo5 != null) {
                    strLJIIZILJ = xrRoomInfo5.LJIIZILJ();
                } else {
                    strLJIIZILJ = null;
                }
                C1814480xD1.LIZLLL(strLJIIZILJ);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallComponentStateHelper", "update2MicrophoneOnUI. ", 1);
                InterfaceC1811970x8y interfaceC1811970x8y6 = interfaceC1812000x91.LIZJ().LIZ.LIZLLL;
                InterfaceC1811970x8y interfaceC1811970x8y7 = interfaceC1812000x91.LIZJ().LIZ.LJ;
                if (interfaceC1811970x8y6 != null) {
                    interfaceC1811970x8y6.LIZ(true);
                }
                if (interfaceC1811970x8y7 != null) {
                    interfaceC1811970x8y7.LIZ(true);
                }
                if (interfaceC1811970x8y6 != null) {
                    interfaceC1811970x8y6.LIZJ(Integer.valueOf(R.drawable.__res_0x7f087526));
                }
                if (interfaceC1811970x8y7 != null) {
                    interfaceC1811970x8y7.LIZJ(Integer.valueOf(R.drawable.__res_0x7f087526));
                }
                C1812410x9g c1812410x9g2 = C1812410x9g.LIZ;
                if (interfaceC1811970x8y6 != null) {
                    view = interfaceC1811970x8y6.getView();
                } else {
                    view = null;
                }
                XQContext xQContext2 = XQContext.INSTANCE;
                C1812410x9g.LJFF(c1812410x9g2, 2, view, false, xQContext2.getContextSecurity().getResources().getString(R.string.__res_0x7f11bae7), this.LJII, false, 100);
                if (interfaceC1811970x8y7 != null) {
                    view2 = interfaceC1811970x8y7.getView();
                } else {
                    view2 = null;
                }
                C1812410x9g.LJFF(c1812410x9g2, 2, view2, false, xQContext2.getContextSecurity().getResources().getString(R.string.__res_0x7f11bae7), this.LJII, false, 100);
            }
            InterfaceC1811970x8y interfaceC1811970x8y8 = interfaceC1812000x91.LIZIZ().LIZ.LJIIL;
            if (interfaceC1811970x8y8 != null) {
                View view11 = interfaceC1811970x8y8.getView();
                if (view11 != null) {
                    C1822360xPj.LJI(view11);
                }
                interfaceC1811970x8y8.LIZIZ(Integer.valueOf(R.string.__res_0x7f11ba01), null);
            }
            InterfaceC1811970x8y interfaceC1811970x8y9 = interfaceC1812000x91.LIZIZ().LIZ.LJIIJJI;
            if (interfaceC1811970x8y9 != null && (view5 = interfaceC1811970x8y9.getView()) != null) {
                C1822360xPj.LJFF(view5);
            }
            XrRoomInfo xrRoomInfo6 = this.LIZJ;
            if (xrRoomInfo6 != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfo6.LJIIIZ()) != null && !xrCollectDeviceManagerLJIIIZ.LIZLLL()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("hasSystemUser = ");
                sb.append(C1816950xH0.LJI(this.LIZJ));
                sb.append(", exp = ");
                sb.append(XrEffectIconOpt.LIZ());
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "effectTag", StringBuilderCache.release(sb), 1);
                if (XrEffectIconOpt.LIZ() && !C1816950xH0.LJI(this.LIZJ)) {
                    LJIILJJIL(interfaceC1812000x91, 0);
                } else {
                    LJIILJJIL(interfaceC1812000x91, 8);
                }
                LJIJJLI(interfaceC1812000x91);
                LJIIJ(interfaceC1812000x91, 8);
            } else {
                LJIILJJIL(interfaceC1812000x91, 0);
                LJIIJ(interfaceC1812000x91, 0);
                LJIL(interfaceC1812000x91);
            }
            XrtcImProxyImpl xrtcImProxyImplLJIIIZ = XrtcHostServiceImpl.LJIJJLI().LJIIIZ();
            if (xrtcImProxyImplLJIIIZ != null) {
                boolValueOf = Boolean.valueOf(xrtcImProxyImplLJIIIZ.LJJJ());
            } else {
                boolValueOf = null;
            }
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(boolValueOf, bool)) {
                C1812070x98.LIZ.getClass();
                XrRoomInfo xrRoomInfo7 = this.LIZJ;
                if (xrRoomInfo7 == null || (serverRoom2 = xrRoomInfo7.LIZJ) == null || (roomMetaData2 = serverRoom2.getRoomMetaData()) == null || (eBizInfoLJFF2 = roomMetaData2.LJFF()) == null || eBizInfoLJFF2.getEbiz_type() != XrtcCommonParamInterceptor.CallBusinessType.CUSTOMER_SERVICE_CALL.getValue()) {
                    LJIILL(interfaceC1812000x91);
                }
            }
            InterfaceC1811970x8y interfaceC1811970x8y10 = interfaceC1812000x91.LIZJ().LIZ.LJIILLIIL;
            if (!Intrinsics.areEqual(boolValueOf, bool) || !XrConfigFetchImpl.LJJJJI().LIZJ() || ((xrRoomInfo = this.LIZJ) != null && (serverRoom = xrRoomInfo.LIZJ) != null && (roomMetaData = serverRoom.getRoomMetaData()) != null && (eBizInfoLJFF = roomMetaData.LJFF()) != null && eBizInfoLJFF.getEbiz_type() == XrtcCommonParamInterceptor.CallBusinessType.CUSTOMER_SERVICE_CALL.getValue())) {
                C1812410x9g c1812410x9g3 = C1812410x9g.LIZ;
                if (interfaceC1811970x8y10 != null) {
                    view3 = interfaceC1811970x8y10.getView();
                } else {
                    view3 = null;
                }
                c1812410x9g3.getClass();
                C1812410x9g.LIZLLL(8, view3);
            } else {
                C1812410x9g c1812410x9g4 = C1812410x9g.LIZ;
                if (interfaceC1811970x8y10 != null) {
                    view4 = interfaceC1811970x8y10.getView();
                } else {
                    view4 = null;
                }
                c1812410x9g4.getClass();
                C1812410x9g.LIZLLL(0, view4);
            }
            interfaceC1812000x91.LLILZLL();
            ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
            XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(this.LJII);
            if (xrRoomInfoLIZJ != null && (xrEvnModel = xrRoomInfoLIZJ.LJI) != null && (customerCallParams = xrEvnModel.getCustomerCallParams()) != null && customerCallParams.getNumPadSchema() != null) {
                LJIILIIL(interfaceC1812000x91, 0);
            } else {
                LJIILIIL(interfaceC1812000x91, 8);
            }
        }
    }

    public static void LJIIJJI(InterfaceC1812000x91 interfaceC1812000x91) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setCameraVisibility. visible=");
        sb.append(true);
        sb.append(' ');
        View view = null;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallComponentStateHelper", StringBuilderCache.release(sb), 1);
        InterfaceC1811970x8y interfaceC1811970x8y = interfaceC1812000x91.LIZJ().LIZ.LIZJ;
        C1812410x9g c1812410x9g = C1812410x9g.LIZ;
        if (interfaceC1811970x8y != null) {
            view = interfaceC1811970x8y.getView();
        }
        c1812410x9g.getClass();
        C1812410x9g.LIZLLL(0, view);
    }

    public static void LJIILL(InterfaceC1812000x91 interfaceC1812000x91) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setFeedShareVisiable. visible=");
        sb.append(true);
        sb.append(' ');
        View view = null;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallComponentStateHelper", StringBuilderCache.release(sb), 1);
        InterfaceC1811970x8y interfaceC1811970x8y = interfaceC1812000x91.LIZJ().LIZ.LJIILL;
        C1812410x9g c1812410x9g = C1812410x9g.LIZ;
        if (interfaceC1811970x8y != null) {
            view = interfaceC1811970x8y.getView();
        }
        c1812410x9g.getClass();
        C1812410x9g.LIZLLL(0, view);
    }

    public static void LJIJI(InterfaceC1812000x91 interfaceC1812000x91) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setReverseVisibility. visible=");
        sb.append(true);
        sb.append(' ');
        View view = null;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallComponentStateHelper", StringBuilderCache.release(sb), 1);
        InterfaceC1811970x8y interfaceC1811970x8y = interfaceC1812000x91.LIZJ().LIZ.LJII;
        C1812410x9g c1812410x9g = C1812410x9g.LIZ;
        if (interfaceC1811970x8y != null) {
            view = interfaceC1811970x8y.getView();
        }
        c1812410x9g.getClass();
        C1812410x9g.LIZLLL(0, view);
    }

    public static void LJIJJ(InterfaceC1812000x91 interfaceC1812000x91) {
        View view;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSpeakerVisibility. visible=");
        sb.append(true);
        sb.append(' ');
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallComponentStateHelper", StringBuilderCache.release(sb), 1);
        InterfaceC1811970x8y interfaceC1811970x8y = interfaceC1812000x91.LIZJ().LIZ.LJFF;
        if (interfaceC1811970x8y != null && (view = interfaceC1811970x8y.getView()) != null) {
            view.setVisibility(0);
        }
    }

    public final void LJIJJLI(InterfaceC1812000x91 interfaceC1812000x91) {
        String strLJIIZILJ;
        View view;
        View view2;
        XrRoomInfo xrRoomInfo = this.LIZJ;
        View view3 = null;
        if (xrRoomInfo != null) {
            strLJIIZILJ = xrRoomInfo.LJIIZILJ();
        } else {
            strLJIIZILJ = null;
        }
        C1814480xD1.LIZJ(strLJIIZILJ);
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "AvCallComponentStateHelper", "update2CameraOffUI. ", 1);
        InterfaceC1811970x8y interfaceC1811970x8y = interfaceC1812000x91.LIZJ().LIZ.LIZJ;
        InterfaceC1811970x8y interfaceC1811970x8y2 = interfaceC1812000x91.LIZJ().LIZ.LJII;
        if (interfaceC1811970x8y2 != null && (view2 = interfaceC1811970x8y2.getView()) != null) {
            view2.setAlpha(0.5f);
        }
        if (interfaceC1811970x8y != null) {
            interfaceC1811970x8y.LIZJ(Integer.valueOf(R.drawable.__res_0x7f087524));
        }
        C1812410x9g c1812410x9g = C1812410x9g.LIZ;
        if (interfaceC1811970x8y != null) {
            view = interfaceC1811970x8y.getView();
        } else {
            view = null;
        }
        C1812410x9g.LJFF(c1812410x9g, 3, view, false, XQContext.INSTANCE.getContextSecurity().getResources().getString(R.string.__res_0x7f11ba08), this.LJII, false, 100);
        if (interfaceC1811970x8y2 != null) {
            view3 = interfaceC1811970x8y2.getView();
        }
        C1812410x9g.LJFF(c1812410x9g, 1, view3, false, null, this.LJII, false, 104);
    }

    public final void LJIL(InterfaceC1812000x91 interfaceC1812000x91) {
        String strLJIIZILJ;
        View view;
        XrRoomInfo xrRoomInfo = this.LIZJ;
        if (xrRoomInfo != null) {
            strLJIIZILJ = xrRoomInfo.LJIIZILJ();
        } else {
            strLJIIZILJ = null;
        }
        C1814480xD1.LIZJ(strLJIIZILJ);
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "AvCallComponentStateHelper", "update2CameraOnUI. ", 1);
        InterfaceC1811970x8y interfaceC1811970x8y = interfaceC1812000x91.LIZJ().LIZ.LIZJ;
        InterfaceC1811970x8y interfaceC1811970x8y2 = interfaceC1812000x91.LIZJ().LIZ.LJII;
        if (interfaceC1811970x8y2 != null && (view = interfaceC1811970x8y2.getView()) != null) {
            view.setAlpha(1.0f);
        }
        if (interfaceC1811970x8y != null) {
            interfaceC1811970x8y.LIZJ(Integer.valueOf(R.drawable.__res_0x7f087525));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1811990x90(String callId, XrComponentController$2 getComponent) {
        super(callId, getComponent);
        Intrinsics.checkNotNullParameter(getComponent, "getComponent");
        Intrinsics.checkNotNullParameter(callId, "callId");
        this.LJI = getComponent;
        this.LJII = callId;
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy((AvCallComponentStateHelper$xrConfigFetchApi$2) new Function0<IXrConfigFetchApi>() { // from class: com.rocket.android.rtc.ui.component.AvCallComponentStateHelper$xrConfigFetchApi$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ IXrConfigFetchApi invoke() {
                return XrConfigFetchImpl.LJJJJI();
            }
        });
    }

    public static void LJIIJ(InterfaceC1812000x91 interfaceC1812000x91, int i) {
        boolean z;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setBeautyVisibility. visible=");
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(' ');
        View view = null;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallComponentStateHelper", StringBuilderCache.release(sb), 1);
        InterfaceC1811970x8y interfaceC1811970x8y = interfaceC1812000x91.LIZJ().LIZ.LJIILJJIL;
        C1812410x9g c1812410x9g = C1812410x9g.LIZ;
        if (interfaceC1811970x8y != null) {
            view = interfaceC1811970x8y.getView();
        }
        c1812410x9g.getClass();
        C1812410x9g.LIZLLL(i, view);
    }

    public static void LJIIL(InterfaceC1812000x91 interfaceC1812000x91, int i) {
        boolean z;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setKeyboardEntranceVisibility. visible=");
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(' ');
        View view = null;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallComponentStateHelper", StringBuilderCache.release(sb), 1);
        InterfaceC1811970x8y interfaceC1811970x8y = interfaceC1812000x91.LIZJ().LIZ.LJIIZILJ;
        C1812410x9g c1812410x9g = C1812410x9g.LIZ;
        if (interfaceC1811970x8y != null) {
            view = interfaceC1811970x8y.getView();
        }
        c1812410x9g.getClass();
        C1812410x9g.LIZLLL(i, view);
    }

    public static void LJIILIIL(InterfaceC1812000x91 interfaceC1812000x91, int i) {
        boolean z;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setDailPadEntranceVisibility. visible=");
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(' ');
        View view = null;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallComponentStateHelper", StringBuilderCache.release(sb), 1);
        InterfaceC1811970x8y interfaceC1811970x8y = interfaceC1812000x91.LIZJ().LIZ.LJIJ;
        C1812410x9g c1812410x9g = C1812410x9g.LIZ;
        if (interfaceC1811970x8y != null) {
            view = interfaceC1811970x8y.getView();
        }
        c1812410x9g.getClass();
        C1812410x9g.LIZLLL(i, view);
    }

    public static void LJIIZILJ(InterfaceC1812000x91 interfaceC1812000x91, int i) {
        boolean z;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setInviteVisibility. visible=");
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(' ');
        View view = null;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallComponentStateHelper", StringBuilderCache.release(sb), 1);
        InterfaceC1811970x8y interfaceC1811970x8y = interfaceC1812000x91.LIZJ().LIZ.LJIIIIZZ;
        C1812410x9g c1812410x9g = C1812410x9g.LIZ;
        if (interfaceC1811970x8y != null) {
            view = interfaceC1811970x8y.getView();
        }
        c1812410x9g.getClass();
        C1812410x9g.LIZLLL(i, view);
    }

    public static void LJIJ(InterfaceC1812000x91 interfaceC1812000x91, int i) {
        boolean z;
        View view;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setMicrophoneVisibility. visible=");
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(' ');
        View view2 = null;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallComponentStateHelper", StringBuilderCache.release(sb), 1);
        InterfaceC1811970x8y interfaceC1811970x8y = interfaceC1812000x91.LIZJ().LIZ.LIZLLL;
        InterfaceC1811970x8y interfaceC1811970x8y2 = interfaceC1812000x91.LIZJ().LIZ.LJ;
        C1812410x9g c1812410x9g = C1812410x9g.LIZ;
        if (interfaceC1811970x8y != null) {
            view = interfaceC1811970x8y.getView();
        } else {
            view = null;
        }
        c1812410x9g.getClass();
        C1812410x9g.LIZLLL(i, view);
        if (interfaceC1811970x8y2 != null) {
            view2 = interfaceC1811970x8y2.getView();
        }
        C1812410x9g.LIZLLL(i, view2);
    }

    public final void LJIILJJIL(InterfaceC1812000x91 interfaceC1812000x91, int i) throws JSONException {
        boolean z;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEffectVisibility. visible=");
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(' ');
        View view = null;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallComponentStateHelper", StringBuilderCache.release(sb), 1);
        InterfaceC1811970x8y interfaceC1811970x8y = interfaceC1812000x91.LIZJ().LIZ.LJIILIIL;
        if (i == 0) {
            String str = C1817500xHt.LIZ;
            C1817500xHt.LJJIII(this.LIZJ);
        }
        C1812410x9g c1812410x9g = C1812410x9g.LIZ;
        if (interfaceC1811970x8y != null) {
            view = interfaceC1811970x8y.getView();
        }
        c1812410x9g.getClass();
        C1812410x9g.LIZLLL(i, view);
    }

    public final void LJIILLIIL(InterfaceC1812000x91 interfaceC1812000x91, int i) {
        boolean z;
        View view;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setFloatWindowVisibility. visible=");
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(' ');
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallComponentStateHelper", StringBuilderCache.release(sb), 1);
        InterfaceC1811970x8y interfaceC1811970x8y = interfaceC1812000x91.LIZJ().LIZ.LJIJI;
        if (interfaceC1811970x8y != null && (view = interfaceC1811970x8y.getView()) != null) {
            view.setVisibility(i);
        }
        if (i == 0 && !this.LJIIIIZZ) {
            XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
            JSONObject jSONObject = new JSONObject();
            xrRtcMonitorHelper.getClass();
            XrRtcMonitorHelper.LJJJI("video_call_dev_expose_float_window", jSONObject, null, null);
            this.LJIIIIZZ = true;
        }
    }

    @Override // X.AbstractC1811940x8v
    public final void LIZJ(Integer num, String str) {
        String imSchema;
        XrRoomInfo xrRoomInfo;
        XrEvnModel xrEvnModel;
        AwemeCallExtraParam.CustomerCallParams customerCallParams;
        String imSchema2;
        XrEvnModel xrEvnModel2;
        AwemeCallExtraParam.CustomerCallParams customerCallParams2;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onExternalStageChanged. uid=");
        sb.append(str);
        sb.append(", stage=");
        sb.append(num);
        sb.append(",imSchema=");
        XrRoomInfo xrRoomInfo2 = this.LIZJ;
        if (xrRoomInfo2 != null && (xrEvnModel2 = xrRoomInfo2.LJI) != null && (customerCallParams2 = xrEvnModel2.getCustomerCallParams()) != null) {
            imSchema = customerCallParams2.getImSchema();
        } else {
            imSchema = null;
        }
        sb.append(imSchema);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallComponentStateHelper", StringBuilderCache.release(sb), 1);
        XrRoomInfo xrRoomInfo3 = this.LIZJ;
        if (xrRoomInfo3 != null && xrRoomInfo3.LJJI()) {
            for (InterfaceC1812000x91 interfaceC1812000x91 : this.LJI.invoke()) {
                if (num != null) {
                    if (num.intValue() == 0) {
                        LJIIL(interfaceC1812000x91, 8);
                    } else if (num.intValue() == 1 && (xrRoomInfo = this.LIZJ) != null && (xrEvnModel = xrRoomInfo.LJI) != null && (customerCallParams = xrEvnModel.getCustomerCallParams()) != null && (imSchema2 = customerCallParams.getImSchema()) != null && imSchema2.length() != 0) {
                        LJIIL(interfaceC1812000x91, 0);
                    }
                }
            }
        }
    }
}
