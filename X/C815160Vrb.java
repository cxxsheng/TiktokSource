package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0Vrb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C815160Vrb {
    public static boolean LIZ(Aweme aweme) {
        if (C21629519e6.LJJLL(aweme) && !C21629519e6.LJJLJLI(aweme) && !C21621719cq.LJJI(aweme) && !C21629519e6.LJJIJL(aweme)) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(Aweme aweme) {
        if (!TextUtils.isEmpty(aweme.getHiddenVideoInfo()) && !TextUtils.isEmpty(aweme.getHotSpot()) && !aweme.isHiddenVideoInfoClicked() && aweme.getAwemeType() != 106) {
            return true;
        }
        return false;
    }
}
