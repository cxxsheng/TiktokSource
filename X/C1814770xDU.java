package X;

import android.os.SystemClock;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.fusion.AvCallViewDelegate;
import com.bytedance.android.xr.fusion.XrAvCallManager;
import com.bytedance.android.xr.fusion.presenter.AVCallPresenter;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.xrsdk_api.model.InitState;
import com.bytedance.android.xr.xrsdk_api.model.XrSceneEnum;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.rocket.android.rtc.ui.util.XrPrecompileViewUtil;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0xDU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1814770xDU extends XrAvCallManager {
    public static Long L0;
    public static volatile boolean P0;
    public static volatile boolean V0;

    /* renamed from: Y, reason: collision with root package name */
    public static final C1814770xDU f3758Y = new C1814770xDU();
    public static final String Z = "AwemeFusionCallManager";
    public static boolean H0 = true;

    @Override // com.bytedance.android.xr.business.manager.xr.XrBaseManager
    public final C1814780xDV LJIILIIL() {
        return new C1814780xDV();
    }

    @Override // com.bytedance.android.xr.fusion.XrAvCallManager, com.bytedance.android.xr.business.manager.xr.XrBaseManager
    public final void LJIJJLI(Object obj) {
        C1814780xDV c1814780xDV;
        super.LJIJJLI(obj);
        XrPrecompileViewUtil.LIZ.getClass();
        C2234501CQz.LIZ = null;
        InterfaceC1814810xDY interfaceC1814810xDY = (InterfaceC1814810xDY) this.f7371t.getValue();
        if (interfaceC1814810xDY instanceof C1814780xDV) {
            c1814780xDV = (C1814780xDV) interfaceC1814810xDY;
        } else {
            c1814780xDV = null;
        }
        if (c1814780xDV != null) {
            c1814780xDV.LIZ = false;
        }
        P0 = false;
        V0 = false;
        L0 = null;
    }

    @Override // com.bytedance.android.xr.fusion.XrAvCallManager
    public final void LJJIL(C1811500x8D rtcEnterData) throws JSONException {
        Intrinsics.checkNotNullParameter(rtcEnterData, "rtcEnterData");
        super.LJJIL(rtcEnterData);
        V0 = true;
        if (P0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Long l = L0;
            XrRoomInfo xrRoomInfo = this.c;
            if (xrRoomInfo != null && xrRoomInfo.LJJIJL() && !xrRoomInfo.LJI.isFromWindow() && l != null) {
                boolean zLIZLLL = true ^ xrRoomInfo.LJIIIZ().LIZLLL();
                long jLongValue = jElapsedRealtime - l.longValue();
                if (!zLIZLLL && jLongValue > 0) {
                    XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
                    XrRtcMonitorHelper.LJJII(xrRoomInfo, Integer.valueOf((int) jLongValue), "click_to_local_video_first_frame_new", Boolean.valueOf(H0));
                }
            }
        }
    }

    @Override // com.bytedance.android.xr.business.manager.xr.XrBaseManager, X.InterfaceC1823600xRj
    public final void LLILII(StreamIndex streamIndex, VideoFrameInfo videoFrameInfo) throws JSONException {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Integer callType;
        Integer serverRoomType;
        Integer numValueOf;
        InitState initState;
        XrEvnModel xrEvnModel;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFirstLocalVideoFrameCaptured currentRoomInfo?.isVideoCall() = ");
        XrRoomInfo xrRoomInfo = this.c;
        if (xrRoomInfo != null) {
            boolValueOf = Boolean.valueOf(xrRoomInfo.LJJIJL());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(",currentRoomInfo?.xrEvnModel?.isFromWindow = ");
        XrRoomInfo xrRoomInfo2 = this.c;
        if (xrRoomInfo2 != null && (xrEvnModel = xrRoomInfo2.LJI) != null) {
            boolValueOf2 = Boolean.valueOf(xrEvnModel.isFromWindow());
        } else {
            boolValueOf2 = null;
        }
        sb.append(boolValueOf2);
        sb.append(" startCallMillis = ");
        sb.append(L0);
        sb.append(", hasAddLocalTextureView = ");
        sb.append(V0);
        sb.append("， ThreadId = ");
        sb.append(ThreadMethodProxy.currentThread());
        StringBuilderCache.release(sb);
        P0 = true;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Long l = L0;
        XrRoomInfo xrRoomInfo3 = this.c;
        if (xrRoomInfo3 != null && xrRoomInfo3.LJJIJL() && !xrRoomInfo3.LJI.isFromWindow() && l != null) {
            boolean zLIZLLL = true ^ xrRoomInfo3.LJIIIZ().LIZLLL();
            long jLongValue = jElapsedRealtime - l.longValue();
            if (!zLIZLLL && jLongValue > 0) {
                XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
                XrRtcMonitorHelper.LJJII(xrRoomInfo3, Integer.valueOf((int) (SystemClock.elapsedRealtime() - l.longValue())), "click_to_local_video_first_frame", Boolean.valueOf(H0));
            }
            if (V0) {
                XrRtcMonitorHelper xrRtcMonitorHelper2 = XrRtcMonitorHelper.LIZ;
                XrRtcMonitorHelper.LJJII(xrRoomInfo3, Integer.valueOf((int) jLongValue), "click_to_local_video_first_frame_new", Boolean.valueOf(H0));
                Long lValueOf = Long.valueOf(SystemClock.elapsedRealtime());
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                if (XrRtcMonitorHelper.LIZLLL > 0) {
                    String strLJII = XrRtcMonitorHelper.LJII(xrRoomInfo3.LIZJ);
                    ServerRoom serverRoom = xrRoomInfo3.LIZJ;
                    if (serverRoom != null) {
                        callType = serverRoom.getCallType();
                    } else {
                        callType = null;
                    }
                    String strLJI = XrRtcMonitorHelper.LJI(callType);
                    String enterFrom = xrRoomInfo3.LJI.getEnterFrom();
                    ServerRoom serverRoom2 = xrRoomInfo3.LIZJ;
                    if (serverRoom2 != null) {
                        serverRoomType = serverRoom2.getServerRoomType();
                    } else {
                        serverRoomType = null;
                    }
                    ServerRoom serverRoom3 = xrRoomInfo3.LIZJ;
                    if (serverRoom3 != null && (initState = serverRoom3.getInitState()) != null) {
                        numValueOf = Integer.valueOf(initState.getEntrance_type());
                    } else {
                        numValueOf = null;
                    }
                    if (strLJII != null) {
                        try {
                            jSONObject.put("rtc_media_type", strLJII);
                            jSONObject2.put("rtc_media_type", strLJII);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xrr", "lvicallocste1pre4", "org/json/JSONException", ProfileManager.VERSION);
                        }
                    }
                    jSONObject.put("chat_type", strLJI);
                    jSONObject2.put("chat_type", strLJI);
                    if (lValueOf != null) {
                        long jLongValue2 = lValueOf.longValue() - XrRtcMonitorHelper.LIZLLL;
                        jSONObject.put("duration", jLongValue2);
                        jSONObject2.put("duration", jLongValue2);
                    }
                    jSONObject.put("cached", 0);
                    jSONObject2.put("cached", 0);
                    if (enterFrom != null) {
                        jSONObject.put("enter_from", enterFrom);
                    }
                    if (serverRoomType != null) {
                        jSONObject.put("room_type", serverRoomType.intValue());
                        jSONObject2.put("room_type", serverRoomType.intValue());
                    }
                    if (numValueOf != null) {
                        jSONObject.put("entrance_type", numValueOf.intValue());
                    }
                    xrRtcMonitorHelper2.getClass();
                    XrRtcMonitorHelper.LJJJI("video_call_local_stream_preview", jSONObject, jSONObject2, null);
                }
            }
        }
        if (H0) {
            H0 = false;
        }
    }

    @Override // com.bytedance.android.xr.fusion.XrAvCallManager
    public final boolean LJJIJ(C1811500x8D rtcEnterData, AVCallPresenter aVCallPresenter, AvCallViewDelegate avCallViewDelegate, XrSceneEnum scene, XrRoomInfo xrRoomInfo) {
        C1814780xDV c1814780xDV;
        Intrinsics.checkNotNullParameter(rtcEnterData, "rtcEnterData");
        Intrinsics.checkNotNullParameter(scene, "scene");
        L0 = rtcEnterData.LJFF;
        boolean zLJJIJ = super.LJJIJ(rtcEnterData, aVCallPresenter, avCallViewDelegate, scene, xrRoomInfo);
        InterfaceC1814810xDY interfaceC1814810xDY = (InterfaceC1814810xDY) this.f7371t.getValue();
        if ((interfaceC1814810xDY instanceof C1814780xDV) && (c1814780xDV = (C1814780xDV) interfaceC1814810xDY) != null) {
            c1814780xDV.LIZ = false;
        }
        return zLJJIJ;
    }
}
