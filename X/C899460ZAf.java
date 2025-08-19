package X;

import android.view.KeyEvent;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.discover.ui.status.SearchStatusName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZAf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C899460ZAf {
    @JvmStatic
    public static void LIZ(DmtStatusView statusView, DmtDefaultStatus status) {
        Intrinsics.checkNotNullParameter(statusView, "statusView");
        Intrinsics.checkNotNullParameter(status, "status");
        if (status.LJIJJLI == SearchStatusName.EMPTY.getType()) {
            KeyEvent.Callback statusView2 = statusView.getStatusView(1);
            if (statusView2 instanceof C0ZAZ) {
                ((C0ZAZ) statusView2).setStatus(status);
            }
            statusView.showEmpty();
            return;
        }
        KeyEvent.Callback statusView3 = statusView.getStatusView(2);
        Intrinsics.checkNotNull(statusView3, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.IDmtDefaultView");
        ((C0ZAZ) statusView3).setStatus(status);
        statusView.showError();
    }
}
