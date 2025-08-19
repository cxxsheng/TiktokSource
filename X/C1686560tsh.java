package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.player.PlayerHelper;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;

/* renamed from: X.0tsh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1686560tsh {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Aweme aweme) {
        VideoUrlModel playAddr;
        if (aweme == null) {
            return false;
        }
        Video video = aweme.getVideo();
        if (video != null) {
            playAddr = video.getPlayAddr();
        } else {
            playAddr = null;
        }
        SimVideoUrlModel simVideoUrlModelLJIIJJI = C20055213Sh.LJIIJJI(playAddr);
        if (simVideoUrlModelLJIIJJI != null) {
            simVideoUrlModelLJIIJJI.setSourceId(aweme.getAid());
        }
        int iLJJJJZI = C13U1.LIZ().LJJJJZI(simVideoUrlModelLJIIJJI);
        PlayerHelper.LIZ.getClass();
        if (iLJJJJZI < PlayerHelper.LIZ() && !C13U1.LIZ().LJJIIZI(simVideoUrlModelLJIIJJI)) {
            return false;
        }
        return true;
    }
}
