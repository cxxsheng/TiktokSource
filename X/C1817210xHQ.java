package X;

import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.impl.settings.XrConfigFetchImpl;
import com.bytedance.android.xr.xrsdk_api.model.CallType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0xHQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1817210xHQ {
    public final XrRoomInfo LIZ;
    public final long LIZIZ;

    static {
        new Object() { // from class: X.0xHg
        };
    }

    public C1817210xHQ(XrRoomInfo roomInfo) {
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        this.LIZ = roomInfo;
        this.LIZIZ = System.currentTimeMillis();
    }

    public static void LIZ(C1817210xHQ c1817210xHQ, String stage, String str, String str2, int i) {
        int value;
        String callId;
        Long fromImUid;
        String str3;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        XrEvnModel xrEvnModel;
        XrEvnModel xrEvnModel2;
        XrEvnModel xrEvnModel3;
        XrEvnModel xrEvnModel4;
        Integer callType;
        String str4 = str2;
        String str5 = str;
        if ((i & 2) != 0) {
            str5 = null;
        }
        if ((i & 4) != 0) {
            str4 = null;
        }
        Intrinsics.checkNotNullParameter(stage, "stage");
        String source = c1817210xHQ.LIZ.LJI.getSource();
        XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
        ServerRoom serverRoom = c1817210xHQ.LIZ.LIZJ;
        if (serverRoom != null && (callType = serverRoom.getCallType()) != null) {
            value = callType.intValue();
        } else {
            value = CallType.Call_TYPE_NOT_USED.getValue();
        }
        String strLJI = XrRtcMonitorHelper.LJI(Integer.valueOf(value));
        ServerRoom serverRoom2 = c1817210xHQ.LIZ.LIZJ;
        if (serverRoom2 != null) {
            callId = serverRoom2.getCallId();
        } else {
            callId = null;
        }
        String strValueOf = String.valueOf(callId);
        if (serverRoom2 != null) {
            fromImUid = serverRoom2.getFromImUid();
        } else {
            fromImUid = null;
        }
        if (XrUserManager.LIZLLL(fromImUid)) {
            str3 = "caller";
        } else {
            str3 = "callee";
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - c1817210xHQ.LIZIZ;
        c1817210xHQ.getClass();
        String strLJII = XrRtcMonitorHelper.LJII(serverRoom2);
        float fLJJIJIIJIL = XrConfigFetchImpl.LJJJJI().LJJIJIIJIL();
        Integer numValueOf5 = Integer.valueOf((int) jCurrentTimeMillis);
        Float fValueOf = Float.valueOf(fLJJIJIIJIL);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject.put("room_id", strValueOf);
            if (numValueOf5 != null) {
                jSONObject.put(stage, numValueOf5.intValue());
                jSONObject3.put(stage, numValueOf5.intValue());
            }
            jSONObject.put("rtc_user_role", str3);
            jSONObject2.put("rtc_user_role", str3);
            if (strLJII != null) {
                jSONObject.put("rtc_media_type", strLJII);
                jSONObject2.put("rtc_media_type", strLJII);
            }
            jSONObject.put("chat_type", strLJI);
            jSONObject2.put("chat_type", strLJI);
            if (source != null) {
                jSONObject.put("source", source);
                jSONObject2.put("source", source);
            }
            if (fValueOf != null) {
                jSONObject.put("device_score", fValueOf);
                jSONObject2.put("device_score", fValueOf);
            }
            if (str5 != null) {
                jSONObject.put("livecore_access_type", str5);
                jSONObject2.put("livecore_access_type", str5);
            }
            if (str4 != null) {
                jSONObject.put(MiPushMessage.KEY_EXTRA, str4);
                jSONObject2.put(MiPushMessage.KEY_EXTRA, str4);
            }
            C1817510xHu c1817510xHu = C1817510xHu.LIZ;
            XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
            if (xrRoomInfoLIZJ != null && xrRoomInfoLIZJ.LJI != null) {
                XrRoomInfo xrRoomInfoLIZJ2 = C1817510xHu.LIZJ();
                if (xrRoomInfoLIZJ2 != null && (xrEvnModel4 = xrRoomInfoLIZJ2.LJI) != null) {
                    numValueOf = Integer.valueOf(xrEvnModel4.getSelfUp());
                } else {
                    numValueOf = null;
                }
                jSONObject.put("self_up", numValueOf);
                XrRoomInfo xrRoomInfoLIZJ3 = C1817510xHu.LIZJ();
                if (xrRoomInfoLIZJ3 != null && (xrEvnModel3 = xrRoomInfoLIZJ3.LJI) != null) {
                    numValueOf2 = Integer.valueOf(xrEvnModel3.getSelfUp());
                } else {
                    numValueOf2 = null;
                }
                jSONObject.put("self_down", numValueOf2);
                XrRoomInfo xrRoomInfoLIZJ4 = C1817510xHu.LIZJ();
                if (xrRoomInfoLIZJ4 != null && (xrEvnModel2 = xrRoomInfoLIZJ4.LJI) != null) {
                    numValueOf3 = Integer.valueOf(xrEvnModel2.getOtherUp());
                } else {
                    numValueOf3 = null;
                }
                jSONObject.put("other_up", numValueOf3);
                XrRoomInfo xrRoomInfoLIZJ5 = C1817510xHu.LIZJ();
                if (xrRoomInfoLIZJ5 != null && (xrEvnModel = xrRoomInfoLIZJ5.LJI) != null) {
                    numValueOf4 = Integer.valueOf(xrEvnModel.getOtherDown());
                } else {
                    numValueOf4 = null;
                }
                jSONObject.put("other_down", numValueOf4);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xrr", "lvicaldev1jorotra", "org/json/JSONException", ProfileManager.VERSION);
        }
        XrRtcMonitorHelper.LJJJI("video_call_dev_join_room_track", jSONObject, jSONObject2, jSONObject3);
    }
}
