package X;

import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0PQC, reason: invalid class name */
/* loaded from: classes8.dex */
public abstract class C0PQC extends BaseMonitor {
    public static final /* synthetic */ int LIZ = 0;

    public static JSONObject LJIJ(long j, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        JSONObject jSONObjectPut = jSONObject.put("duration", j);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    public static JSONObject LJIJI(JSONObject jSONObject, Number errorCode) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        JSONObject jSONObjectPut = jSONObject.put("error_code", errorCode);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    public static JSONObject LJIJJ(String errorMsg, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        JSONObject jSONObjectPut = jSONObject.put("error_msg", errorMsg);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    public static JSONObject LJIJJLI(int i, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        JSONObject jSONObjectPut = jSONObject.put("lyrics_type", i);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    public static JSONObject LJIL(String lyricsUrl, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(lyricsUrl, "lyricsUrl");
        JSONObject jSONObjectPut = jSONObject.put("lyrics_url", lyricsUrl);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    public static JSONObject LJJ(long j, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        JSONObject jSONObjectPut = jSONObject.put("music_id", String.valueOf(j));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    public static JSONObject LJJI(String musicName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(musicName, "musicName");
        JSONObject jSONObjectPut = jSONObject.put("music_name", musicName);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    public static JSONObject LJJIFFI(String path, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(path, "path");
        JSONObject jSONObjectPut = jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, path);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    public static JSONObject LJJII(String process, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(process, "process");
        JSONObject jSONObjectPut = jSONObject.put("in_process", process);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    public static void LJIIZILJ(MusicPanel musicPanel, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (musicPanel != null) {
            jSONObject.put("full_track_path", musicPanel.getFullTrackLocalPath());
            jSONObject.put("accompaniment_track_path", musicPanel.getAccompanimentTrackLocalPath());
            jSONObject.put("midi_path", musicPanel.getMidiLocalPath());
            jSONObject.put("lyrics_path", musicPanel.getLrcLocalPath());
        }
    }
}
