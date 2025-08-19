package X;

import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.ReplayABSettingKeys;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;

/* renamed from: X.06JY, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06JY extends AbstractC1711206gF {
    public final boolean LJIILL(int i) {
        C1819006xd c1819006xdLIZ;
        Episode episode;
        IRoomAuthStatus roomAuthStatus;
        switch (i) {
            case 2:
            case 3:
                return LJFF();
            case 4:
                if (ReplayABSettingKeys.REPLAY_GESTURE_CONFIG.getValue().LIZIZ() && (c1819006xdLIZ = C06JH.LIZ()) != null && (episode = c1819006xdLIZ.a) != null && (roomAuthStatus = episode.getRoomAuthStatus()) != null && roomAuthStatus.getVideoAmplificationType() == 1 && LJFF() && LJIIIIZZ()) {
                    return true;
                }
                return false;
            case 5:
                return ReplayABSettingKeys.REPLAY_GESTURE_CONFIG.getValue().LIZJ();
            case 6:
            case 7:
                return ReplayABSettingKeys.REPLAY_GESTURE_CONFIG.getValue().LIZ();
            default:
                return true;
        }
    }
}
