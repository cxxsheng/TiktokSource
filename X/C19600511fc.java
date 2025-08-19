package X;

import com.bytedance.scene.Scene;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11fc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19600511fc {
    public static final String LIZ(String schemaString, String promoterId, String gameId, String gameName, String scene, String str, String reportParams, String roomId, String videoId) {
        Intrinsics.checkNotNullParameter(schemaString, "schemaString");
        Intrinsics.checkNotNullParameter(promoterId, "promoterId");
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(reportParams, "reportParams");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        HashMap map = new HashMap();
        map.put("promoter_id", promoterId);
        map.put("game_id", gameId);
        map.put("game_name", gameName);
        map.put(Scene.SCENE_SERVICE, scene);
        if (C1921410zzU.LIZ.getValue().booleanValue()) {
            map.put("report_params", C19548911To.LJFF(reportParams));
        }
        if (str == null) {
            str = "";
        }
        map.put("enter_from", str);
        map.put("room_id", roomId);
        map.put("video_id", videoId);
        return C19548911To.LIZLLL(schemaString, map);
    }
}
