package X;

import android.content.Context;
import android.view.ViewConfiguration;

/* renamed from: X.1CTA, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CTA implements C1CTE {
    @Override // X.C1CTE
    public int LIZ(Context context, float f, float f2) {
        if (Math.hypot(f, f2) > ViewConfiguration.get(context).getScaledTouchSlop()) {
            if (Math.abs(f2) > Math.abs(f)) {
                if (f2 > 0.0f) {
                    return 4;
                }
                return 8;
            }
            if (f > 0.0f) {
                return 1;
            }
            return 2;
        }
        return -1;
    }
}
