package X;

import android.os.Bundle;

/* renamed from: X.0YDB, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YDB {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Bundle bundle, Integer num) {
        boolean z;
        if (bundle != null) {
            if (num != null && num.intValue() == 3) {
                z = true;
            } else {
                z = false;
            }
            bundle.putBoolean("paidlive_direct_delivery", z);
        }
    }
}
