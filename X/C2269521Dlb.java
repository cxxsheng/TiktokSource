package X;

import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Dlb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2269521Dlb {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, int i2, String type, String msg, String songId, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(songId, "songId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", type);
        jSONObject.put("size", i);
        jSONObject.put("is_verity", z);
        if (songId.length() > 0) {
            jSONObject.put("song_id", songId);
        }
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.AILyricsRecognize, MultiTraceData$TraceEvent.LyricsRecognize, "result_parse", i2, msg, jSONObject, 64);
    }
}
