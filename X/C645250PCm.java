package X;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0PCm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C645250PCm {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(float f) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("progress", Float.valueOf(f));
        jsonObject.addProperty("current_time", Long.valueOf(System.currentTimeMillis()));
        LIZLLL("realtime_chorus", jsonObject, "onMusicProgressUpdate");
    }

    public static void LIZJ(String status) {
        MusicPanel musicPanelCl1;
        Object objValueOf;
        String strLJIJJ;
        InteractiveSongUserInfo topUser;
        String string;
        KtvMusic music;
        KtvMusic music2;
        Intrinsics.checkNotNullParameter(status, "status");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("status", status);
        LIZLLL("realtime_chorus", jsonObject, "onMusicStatusChanged");
        int i = C648360POl.g;
        C648360POl c648360POlLIZ = C269790Ab0.LIZ();
        if (c648360POlLIZ != null) {
            musicPanelCl1 = c648360POlLIZ.cl1();
        } else {
            musicPanelCl1 = null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", status);
        String str = "";
        if (musicPanelCl1 == null || (music2 = musicPanelCl1.getMusic()) == null) {
            objValueOf = "";
        } else {
            objValueOf = Long.valueOf(music2.LJIILIIL());
        }
        jSONObject.put("music_id", objValueOf);
        if (musicPanelCl1 == null || (music = musicPanelCl1.getMusic()) == null || (strLJIJJ = music.LJIJJ()) == null) {
            strLJIJJ = "";
        }
        jSONObject.put("music_name", strLJIJJ);
        if (musicPanelCl1 != null && (topUser = musicPanelCl1.getTopUser()) != null && (string = Long.valueOf(topUser.getId()).toString()) != null) {
            str = string;
        }
        jSONObject.put("order_user_id", str);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.RTChorus, MultiTraceData$TraceEvent.JoinChorus, "MusicPlayStateChanged", 0, null, jSONObject, 88);
    }

    public static void LIZLLL(String str, JsonObject jsonObject, String str2) {
        InterfaceC314510CEk interfaceC314510CEkDynamicService;
        jsonObject.addProperty("sub_type", "karaoke");
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (interfaceC314510CEkDynamicService = iInteractService.dynamicService()) != null) {
            interfaceC314510CEkDynamicService.X3(str, jsonObject, str2, false);
        }
    }

    public static void LIZ(String musicId, String ownerId, boolean z) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("success", Boolean.valueOf(z));
        jsonObject.addProperty("id", musicId);
        jsonObject.addProperty("ownerId", ownerId);
        LIZLLL("realtime_chorus", jsonObject, "onMusicDownloadStatus");
    }
}
