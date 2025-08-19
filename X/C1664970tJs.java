package X;

import com.bytedance.ies.ugc.aweme.photos.log.PhotosALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0tJs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1664970tJs {
    public static boolean LIZ(Aweme aweme) {
        Integer num;
        if (aweme == null || !C21629519e6.LJJJIL(aweme) || (aweme.getMusic() != null && ((num = aweme.noSelectedMusic) == null || num.intValue() != 1))) {
            return false;
        }
        PhotosALog.LIZ("MusicCoverUtil", " Should Do Optimize.");
        return true;
    }
}
