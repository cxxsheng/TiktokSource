package X;

import com.bytedance.ies.dmt.ui.widget.DmtRefreshLimited;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kXp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1327660kXp {
    public static final C1327660kXp LIZ = new C1327660kXp();

    public static void LIZ(FeedSwipeRefreshLayout refreshLayout, boolean z) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        if (z) {
            refreshLayout.setCanTouchForLimit(true);
            return;
        }
        DmtRefreshLimited.LIZ.getClass();
        if (!((Boolean) DmtRefreshLimited.LIZIZ.invoke()).booleanValue()) {
            return;
        }
        refreshLayout.setCanTouchForLimit(false);
    }
}
