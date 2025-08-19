package X;

import com.ss.android.ugc.aweme.feed.detail_page_panel.ui.DetailPagePanelLayout;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hwF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1227480hwF {
    public static boolean LIZ(DetailPagePanelLayout.DetailPagePanelState detailPagePanelState) {
        if (detailPagePanelState != DetailPagePanelLayout.DetailPagePanelState.STATE_COLLAPSED && detailPagePanelState != DetailPagePanelLayout.DetailPagePanelState.STATE_HOLD) {
            return false;
        }
        return true;
    }

    public static int LIZIZ(DetailPagePanelLayout.DetailPagePanelState detailPagePanelState) {
        Intrinsics.checkNotNullParameter(detailPagePanelState, "<this>");
        switch (C1227460hwD.LIZ[detailPagePanelState.ordinal()]) {
            case 1:
                return 5;
            case 2:
                return 1;
            case 3:
                return 4;
            case 4:
                return 3;
            case 5:
                return 2;
            case 6:
                return 6;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
