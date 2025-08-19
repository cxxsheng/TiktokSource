package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.SeriesCommentTopBar;
import com.ss.ugc.aweme.SeriesStructV2;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16bO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20848316bO {
    @JvmStatic
    public static boolean LIZ(Aweme aweme, String str) {
        SeriesStructV2 seriesStructV2;
        SeriesCommentTopBar seriesCommentTopBar;
        SeriesCommentTopBar seriesCommentTopBar2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!Intrinsics.areEqual(str, "playlet") && (seriesStructV2 = aweme.seriesInfo) != null && seriesStructV2.seriesCommentTopBar != null) {
            SeriesStructV2 seriesStructV22 = aweme.seriesInfo;
            if (seriesStructV22 == null || (seriesCommentTopBar2 = seriesStructV22.seriesCommentTopBar) == null || seriesCommentTopBar2.preTitle == null) {
                SeriesStructV2 seriesStructV23 = aweme.seriesInfo;
                if (seriesStructV23 != null && (seriesCommentTopBar = seriesStructV23.seriesCommentTopBar) != null && seriesCommentTopBar.subTitle != null) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }
}
