package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.BottomToolBar;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FfK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C399870FfK {
    public static final boolean LIZ(long j, Aweme aweme) {
        BottomToolBar bottomToolbarInfo;
        Long id;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        if (aweme.postReachPatch.getReplaceBottomIds().contains(Long.valueOf(j)) || ((bottomToolbarInfo = aweme.getBottomToolbarInfo()) != null && (id = bottomToolbarInfo.getId()) != null && id.longValue() == j)) {
            return true;
        }
        return false;
    }
}
