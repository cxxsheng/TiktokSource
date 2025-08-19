package X;

import com.ss.android.ugc.aweme.discover.absettings.SearchAlbumStyleAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0XjP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C861040XjP {
    public static boolean LIZ(Aweme aweme) {
        if (!SearchAlbumStyleAB.LIZ() || !C21629519e6.LJJJIL(aweme) || C21629519e6.LJJJLL(aweme) || aweme == null || aweme.isAd() || aweme.getMixInfo() != null) {
            return false;
        }
        return true;
    }
}
