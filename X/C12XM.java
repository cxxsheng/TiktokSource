package X;

import com.bytedance.android.gamecp_business_impl.service.model.GameCpInnerPushInfo;
import java.util.LinkedHashMap;

/* renamed from: X.12XM, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12XM {
    public static void LIZ(GameCpInnerPushInfo gameCpInnerPushInfo) {
        String gameId;
        String gameName;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = "";
        if (gameCpInnerPushInfo == null || (gameId = gameCpInnerPushInfo.getGameId()) == null) {
            gameId = "";
        }
        linkedHashMap.put("game_id", gameId);
        if (gameCpInnerPushInfo != null && (gameName = gameCpInnerPushInfo.getGameName()) != null) {
            str = gameName;
        }
        linkedHashMap.put("game_name", str);
        linkedHashMap.put("jump_reason", "open_file_manager");
        linkedHashMap.put("location", "{\"location\":{\"current_page\":\"push\"}}");
        linkedHashMap.put("page", "push");
        C19586411dL.LIZIZ(linkedHashMap, null);
    }
}
