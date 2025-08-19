package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoMuteStruct;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.ugc.aweme.LVideoAdChargeInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0toF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1683800toF {
    public static final boolean LIZ(Aweme aweme) {
        VideoMuteStruct videoMuteStatus;
        if (aweme == null || aweme.getMusic() == null) {
            return false;
        }
        Music music = aweme.getMusic();
        Intrinsics.checkNotNull(music);
        if (music.getId() == 0 || aweme.getVideoMuteStatus() == null || (videoMuteStatus = aweme.getVideoMuteStatus()) == null || !videoMuteStatus.isMute()) {
            return false;
        }
        return true;
    }

    public static final boolean LIZIZ(Aweme aweme) {
        LVideoAdChargeInfo lVideoAdChargeInfo;
        if (aweme == null) {
            return false;
        }
        if (!C21629519e6.LJJI(aweme) && ((lVideoAdChargeInfo = aweme.lvideoAdChargeConfig) == null || lVideoAdChargeInfo.unlockType == 1 || aweme.getVideoMuteStatus() == null || !aweme.getVideoMuteStatus().isMute())) {
            return false;
        }
        return true;
    }
}
