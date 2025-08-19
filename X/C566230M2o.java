package X;

import com.ss.android.ugc.aweme.feed.ui.RollingDigitView;

/* renamed from: X.0M2o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C566230M2o {
    public static int LIZ(int i, int i2) {
        boolean z;
        if (i >= 0 && i < 10) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (i2 >= 0 && i2 < 2) {
                int i3 = RollingDigitView.e;
                return ((RollingDigitView.g.get(i).intValue() % 10) * i3) + (i2 * i3 * 10);
            }
            "Failed requirement.".toString();
            throw new IllegalArgumentException("Failed requirement.");
        }
        "Failed requirement.".toString();
        throw new IllegalArgumentException("Failed requirement.");
    }
}
