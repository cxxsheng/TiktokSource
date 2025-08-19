package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.BaseEpisodeMod;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IBaseEpisodeMod;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live.settings.LiveFeedAvatarJsonOptV2;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.VSStruct;
import com.ss.android.ugc.aweme.utils.GsonUtil;

/* renamed from: X.0aAR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C928760aAR {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(User user) {
        VSStruct vSStruct;
        if (user != null && (vSStruct = user.vsPersonal) != null && vSStruct.account_type == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(User user) {
        String str;
        IRoom room;
        boolean z;
        IEpisodeExtraInfo episodeExtra;
        BaseEpisodeMod episodeMod;
        IBaseEpisodeMod mod;
        if (user != null && (str = user.roomData) != null) {
            try {
                if (!LiveFeedAvatarJsonOptV2.LIZ() || (room = user.getRoom()) == null) {
                    room = (IRoom) GsonUtil.fromJson(str, Room.class);
                }
                if (room == null) {
                    return false;
                }
                if (room.isMergeVSRoom()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    IEpisodeExtraInfo episodeExtra2 = room.getEpisodeExtra();
                    if (episodeExtra2 == null || (mod = episodeExtra2.getMod()) == null || mod.getEpisodeStage() != 2) {
                        return false;
                    }
                    return true;
                }
                if (room == null || (episodeExtra = room.getEpisodeExtra()) == null || (episodeMod = episodeExtra.getEpisodeMod()) == null || episodeMod.episodeStage != 2) {
                    return false;
                }
                return true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vs.ut.vsp3", "isvsfirs", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return false;
    }
}
