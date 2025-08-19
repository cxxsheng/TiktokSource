package X;

import com.bytedance.ies.dmt.ui.widget.DmtStatusView;

/* renamed from: X.0jx5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1304880jx5 {
    public static final void LIZ(DmtStatusView dmtStatusView, Integer num) {
        if (dmtStatusView != null && num != null) {
            if (num.intValue() != 0 && num.intValue() != 2) {
                if (num.intValue() == 1) {
                    dmtStatusView.showLoading();
                    return;
                }
                if (num.intValue() == -1) {
                    dmtStatusView.showEmpty();
                    return;
                }
                if (num.intValue() == -2) {
                    dmtStatusView.showError();
                    return;
                } else if (num.intValue() == -3) {
                    dmtStatusView.showError2();
                    return;
                } else {
                    if (num.intValue() != -4) {
                        return;
                    }
                    dmtStatusView.showError3();
                    return;
                }
            }
            dmtStatusView.reset();
        }
    }
}
