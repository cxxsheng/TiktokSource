package X;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvapi.model.ChorusGuestStatus;
import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0PQL, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PQL {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(MusicPanel musicPanel) {
        Object objValueOf;
        String strLJIJJ;
        Long lValueOf;
        InteractiveSongUserInfo topUser;
        KtvMusic music;
        KtvMusic music2;
        JSONObject jSONObject = new JSONObject();
        if (musicPanel != null && (music2 = musicPanel.getMusic()) != null) {
            objValueOf = Long.valueOf(music2.LJIILIIL());
        } else {
            objValueOf = "0";
        }
        jSONObject.put("music_id", objValueOf);
        if (musicPanel == null || (music = musicPanel.getMusic()) == null || (strLJIJJ = music.LJIJJ()) == null) {
            strLJIJJ = "";
        }
        jSONObject.put("music_name", strLJIJJ);
        if (musicPanel != null && (topUser = musicPanel.getTopUser()) != null) {
            lValueOf = Long.valueOf(topUser.getId());
        } else {
            lValueOf = null;
        }
        jSONObject.put("order_user_id", String.valueOf(lValueOf));
        LJFF(jSONObject);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.RTChorus, MultiTraceData$TraceEvent.ChorusFlow, "MusicResume", 0, null, jSONObject, 88);
    }

    public static void LJFF(JSONObject jSONObject) {
        long value;
        boolean z;
        InterfaceC1702406ep<InterfaceC648780PQb> interfaceC1702406epZk1;
        InterfaceC648780PQb value2;
        ILinkPlayerInfoBridge guestInfo = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getGuestInfo(((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr(), "");
        if (guestInfo != null) {
            value = guestInfo.getChorusGuestStatus();
        } else {
            value = ChorusGuestStatus.STATUS_UNKNOWN.getValue();
        }
        int iX9 = 0;
        if (value > ChorusGuestStatus.STATUS_UNKNOWN.getValue()) {
            z = true;
        } else {
            z = false;
        }
        jSONObject.put("isLinkGuest", z);
        C311420C2n.c.getClass();
        jSONObject.put("curUserType", C648770PQa.LIZLLL());
        jSONObject.put("cur_chorus_role", C648770PQa.LIZIZ());
        C311420C2n c311420C2nLIZ = C648770PQa.LIZ();
        if (c311420C2nLIZ != null && (interfaceC1702406epZk1 = c311420C2nLIZ.Zk1()) != null && (value2 = interfaceC1702406epZk1.getValue()) != null) {
            iX9 = value2.X9();
        }
        jSONObject.put("chorus_mode", iX9);
        jSONObject.put("is_lead", C648770PQa.LJ());
    }

    public static void LJII(String streamData, String source) throws JSONException {
        Intrinsics.checkNotNullParameter(streamData, "streamData");
        Intrinsics.checkNotNullParameter(source, "source");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("streamData", streamData);
        jSONObject.put("source", source);
        LJFF(jSONObject);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.RTChorus, MultiTraceData$TraceEvent.ChorusFlow, "switchStream", 0, null, jSONObject, 88);
    }

    public static void LIZIZ(MusicPanel musicPanel, boolean z) {
        Long lValueOf;
        int i;
        String str;
        if (musicPanel == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("music_name", musicPanel.getMusic().getTitle());
        jSONObject.put("music_id", musicPanel.getMusic().LJIILIIL());
        InteractiveSongUserInfo topUser = musicPanel.getTopUser();
        if (topUser != null) {
            lValueOf = Long.valueOf(topUser.getId());
        } else {
            lValueOf = null;
        }
        jSONObject.put("order_user_id", String.valueOf(lValueOf));
        jSONObject.put("is_success", z);
        MultiTraceData$TraceBusiness multiTraceData$TraceBusiness = MultiTraceData$TraceBusiness.RTChorus;
        MultiTraceData$TraceEvent multiTraceData$TraceEvent = MultiTraceData$TraceEvent.JoinChorus;
        if (z) {
            i = 0;
        } else {
            i = -1;
        }
        if (z) {
            str = "download success";
        } else {
            str = "download fail";
        }
        C936650aNA.LIZIZ(multiTraceData$TraceBusiness, multiTraceData$TraceEvent, "MusicDownloadSuccess", i, str, jSONObject, 64);
    }

    public static void LJIIIIZZ(int i, long j, String source) throws JSONException {
        Intrinsics.checkNotNullParameter(source, "source");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("roomId", j);
        jSONObject.put("mixType", i);
        jSONObject.put("source", source);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.RTChorus, MultiTraceData$TraceEvent.ChorusCDNStream, "SwitchStreamType", 0, null, jSONObject, 88);
    }

    public static void LIZLLL(Long l, String str, String interactId, String state) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        Intrinsics.checkNotNullParameter(state, "state");
        JSONObject jSONObject = new JSONObject();
        if (str != null) {
            jSONObject.put("rtcRoomId", str);
        }
        jSONObject.put("interactId", interactId);
        jSONObject.put("state", state);
        if (l != null) {
            l.longValue();
            jSONObject.put("chorusId", l.longValue());
        }
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.RTChorus, MultiTraceData$TraceEvent.ChorusCaptureStream, "MediaCapture", 0, null, jSONObject, 88);
    }

    public static void LJ(int i, Throwable th, String msg, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(msg, "msg");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("open", z);
        if (th != null) {
            C0CKT.LJJII(th, jSONObject);
        }
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.RTChorus, MultiTraceData$TraceEvent.JoinChorus, "OpenChorusSwitch", i, msg, jSONObject, 64);
    }

    public static void LJI(int i, String chorusId, String leaderSingerId, String leaderSingerInteractId, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(chorusId, "chorusId");
        Intrinsics.checkNotNullParameter(leaderSingerId, "leaderSingerId");
        Intrinsics.checkNotNullParameter(leaderSingerInteractId, "leaderSingerInteractId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("chorusId", chorusId);
        jSONObject.put("cur_chorus_role", String.valueOf(i));
        jSONObject.put("lead_singer_uid", leaderSingerId);
        jSONObject.put("lead_singer_interactId", leaderSingerInteractId);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        jSONObject.put("is_engine_on", str);
        LJFF(jSONObject);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.RTChorus, MultiTraceData$TraceEvent.ChorusInfoUpdate, "SetBaseUid", 0, null, jSONObject, 88);
    }

    public static void LIZ(long j, long j2, int i, long j3, String chorusId, long j4, int i2) throws JSONException {
        Intrinsics.checkNotNullParameter(chorusId, "chorusId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("chorusId", chorusId);
        jSONObject.put("cur_chorus_role", String.valueOf(i));
        jSONObject.put("audio_device_loop_delay", String.valueOf(i2));
        jSONObject.put("local_ntp", String.valueOf(j));
        jSONObject.put("local_progress", String.valueOf(j2));
        jSONObject.put("progress_diff", String.valueOf(j3));
        jSONObject.put("seek_diff", String.valueOf(j4));
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.RTChorus, MultiTraceData$TraceEvent.ChorusFlow, "SeekMusic", 0, null, jSONObject, 88);
    }
}
