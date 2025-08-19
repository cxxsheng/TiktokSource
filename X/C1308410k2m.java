package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.TeenBottomBar;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k2m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1308410k2m {
    public static final String LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        if (C21629519e6.LJJJIL(aweme)) {
            return "picture";
        }
        TeenBottomBar teenBottomBar = aweme.teenBottomBar;
        if (teenBottomBar != null && teenBottomBar.getBarType() == 2) {
            return "album";
        }
        return UGCMonitor.TYPE_VIDEO;
    }
}
