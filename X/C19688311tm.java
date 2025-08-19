package X;

import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.IHostUserService;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.11tm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19688311tm {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ() {
        InterfaceC19642211mL interfaceC19642211mLUser;
        String currentUserId;
        IHostUserService userService = HostProxy.getHostService().getUserService();
        if (userService != null && (interfaceC19642211mLUser = userService.user()) != null && (currentUserId = interfaceC19642211mLUser.getCurrentUserId()) != null) {
            return currentUserId;
        }
        return null;
    }

    public static String LJFF(String eventName, boolean z) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (!z) {
            return eventName;
        }
        return StringsKt__StringsJVMKt.replaceFirst$default(eventName, "user", "anchor", false, 4, (Object) null);
    }

    public static void LIZJ(String gameId, int i, String gameName, long j, boolean z, String level, String tagName) {
        String str;
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(tagName, "tagName");
        String strLJFF = LJFF("livesdk_game_promote_user_reply_comment_page_publish", z);
        HashMap map = new HashMap();
        map.put("game_id", gameId);
        map.put("game_name", gameName);
        String strLIZ = LIZ();
        if (strLIZ == null) {
            strLIZ = "";
        }
        map.put("user_id", strLIZ);
        if (z) {
            str = "anchor";
        } else {
            str = "user";
        }
        map.put("identity", str);
        map.put("reply_comment_level", level);
        map.put("comment_keyword", tagName);
        map.put("comment_count", String.valueOf(j));
        C19602411fv.LIZIZ(z, i, strLJFF, map, null);
    }

    public static void LIZLLL(String gameId, String gameName, String commentId, int i, String replyId, boolean z, boolean z2, String level) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        Intrinsics.checkNotNullParameter(commentId, "commentId");
        Intrinsics.checkNotNullParameter(replyId, "replyId");
        Intrinsics.checkNotNullParameter(level, "level");
        String strLJFF = LJFF("livesdk_game_promote_user_comment_replay_comment_like", z2);
        HashMap map = new HashMap();
        map.put("game_id", gameId);
        map.put("game_name", gameName);
        String strLIZ = LIZ();
        if (strLIZ == null) {
            strLIZ = "";
        }
        map.put("user_id", strLIZ);
        if (z2) {
            str = "anchor";
        } else {
            str = "user";
        }
        map.put("identity", str);
        map.put("evaluation_id", commentId);
        map.put("comment_id", replyId);
        if (z) {
            str2 = "like";
        } else {
            str2 = "unlike";
        }
        map.put("action", str2);
        map.put("reply_level", level);
        C19602411fv.LIZIZ(z2, i, strLJFF, map, null);
    }

    public static void LJ(String gameId, long j, String gameName, String anchorId, String level, boolean z, int i, String tagName) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(tagName, "tagName");
        String strLJFF = LJFF("livesdk_game_promote_user_reply_write_comment_page_show", z);
        HashMap map = new HashMap();
        map.put("game_id", gameId);
        map.put("game_name", gameName);
        String strLIZ = LIZ();
        if (strLIZ == null) {
            strLIZ = "";
        }
        map.put("user_id", strLIZ);
        map.put("anchor_id", anchorId);
        map.put("reply_comment_level", level);
        map.put("comment_keyword", tagName);
        map.put("comment_count", String.valueOf(j));
        C19602411fv.LIZIZ(z, i, strLJFF, map, null);
    }

    public static void LIZIZ(boolean z, String gameId, String gameName, String commentId, String str, String tagName, long j, boolean z2, int i) {
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        Intrinsics.checkNotNullParameter(commentId, "commentId");
        Intrinsics.checkNotNullParameter(tagName, "tagName");
        String strLJFF = LJFF("livesdk_game_promote_user_comment_like", z2);
        HashMap map = new HashMap();
        map.put("game_id", gameId);
        map.put("game_name", gameName);
        String strLIZ = LIZ();
        if (strLIZ == null) {
            strLIZ = "";
        }
        map.put("user_id", strLIZ);
        if (z2) {
            str2 = "anchor";
        } else {
            str2 = "user";
        }
        map.put("identity", str2);
        map.put("evaluation_id", commentId);
        if (z) {
            str3 = "like";
        } else {
            str3 = "unlike";
        }
        map.put("action", str3);
        map.put("enter_from", str);
        map.put("comment_keyword", tagName);
        map.put("comment_count", String.valueOf(j));
        C19602411fv.LIZIZ(z2, i, strLJFF, map, null);
    }
}
