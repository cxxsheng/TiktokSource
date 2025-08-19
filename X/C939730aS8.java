package X;

import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.ui.LiveCircleView;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0aS8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C939730aS8 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(User user) {
        String str;
        boolean z;
        EpisodeExtraInfo episodeExtraInfo;
        EpisodeMod episodeMod;
        EpisodeExtraInfo episodeExtraInfo2;
        EpisodeMod episodeMod2;
        if (user != null && (str = user.roomData) != null) {
            try {
                Room room = (Room) GsonUtil.fromJson(str, Room.class);
                if (room == null) {
                    return false;
                }
                if (room.isMergeVSRoom()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (room == null || (episodeExtraInfo2 = room.episodeExtra) == null || (episodeMod2 = episodeExtraInfo2.mod) == null || episodeMod2.episodeStage != 2) {
                        return false;
                    }
                } else if (room == null || (episodeExtraInfo = room.episodeExtra) == null || (episodeMod = episodeExtraInfo.episodeMod) == null || episodeMod.episodeStage != 2) {
                    return false;
                }
                return true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rec7.co.ut.VSUtils", "isvsfirs", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return false;
    }

    @JvmStatic
    public static final void LIZIZ(User user, LiveCircleView liveCircleView) {
        if (liveCircleView == null) {
            return;
        }
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF1764");
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ED3495");
        if (LIZ(user)) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0075FF");
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#15B1F4");
        }
        liveCircleView.LIZJ(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2);
    }
}
