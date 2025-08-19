package X;

import com.bytedance.android.live.broadcastgame.opengame.sonicgame.GameCastStrategy;
import com.bytedance.android.live.profit.miniplay.SupportLiveScene;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.0o6I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1464350o6I {
    public static final /* synthetic */ int LIZ = 0;

    public static GameCastStrategy LIZ(DataCenter dataCenter, boolean z) {
        GameCastStrategy gameCastStrategy = GameCastStrategy.NONE;
        if (z && dataCenter != null) {
            int iLIZ = C1951107dq.LIZ();
            if (iLIZ != SupportLiveScene.VIDEO_SINGLE_BROADCAST.getValue() && iLIZ != SupportLiveScene.VIDEO_EQUAL_CHAT_ROOM.getValue() && iLIZ != SupportLiveScene.VIDEO_LINK_ROOM.getValue()) {
                if (iLIZ == SupportLiveScene.VIDEO_CHAT_ROOM.getValue()) {
                    return GameCastStrategy.VIDEO_CHATROOM;
                }
                return gameCastStrategy;
            }
            return GameCastStrategy.VIDEO_SINGLE;
        }
        return gameCastStrategy;
    }
}
