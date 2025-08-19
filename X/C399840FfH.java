package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.BottomToolBar;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FfH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C399840FfH {
    public static final int LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        BottomToolBar bottomToolbarInfo = aweme.getBottomToolbarInfo();
        if (bottomToolbarInfo != null) {
            return bottomToolbarInfo.getUpdateType();
        }
        return 0;
    }
}
