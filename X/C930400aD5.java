package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.GsonUtil;

/* renamed from: X.0aD5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C930400aD5 {
    public static Room LIZJ(User user) {
        String str;
        String str2 = user.roomData;
        if (str2 != null && str2.length() != 0 && (str = user.roomData) != null) {
            return (Room) GsonUtil.fromJson(str, Room.class);
        }
        return null;
    }

    public static int LIZIZ(User user) {
        EpisodeMod episodeMod;
        Integer numValueOf;
        Room roomLIZJ = LIZJ(user);
        if (roomLIZJ == null) {
            return 0;
        }
        if (roomLIZJ.isMergeVSRoom()) {
            EpisodeExtraInfo episodeExtraInfo = roomLIZJ.episodeExtra;
            if (episodeExtraInfo == null || (episodeMod = episodeExtraInfo.mod) == null || (numValueOf = Integer.valueOf(episodeMod.episodeStage)) == null) {
                return 0;
            }
            if (numValueOf.intValue() == 1) {
                return 1;
            }
            if (numValueOf.intValue() != 2) {
                return 0;
            }
            return 2;
        }
        if (roomLIZJ.liveTypeVsLive) {
            return 1;
        }
        if (!roomLIZJ.liveTypeVsPremiere) {
            return 0;
        }
        return 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x019e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.HashMap LIZ(com.ss.android.ugc.aweme.profile.model.User r10) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C930400aD5.LIZ(com.ss.android.ugc.aweme.profile.model.User):java.util.HashMap");
    }
}
