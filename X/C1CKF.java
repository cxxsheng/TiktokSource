package X;

import android.content.Context;
import android.content.res.Configuration;

/* renamed from: X.1CKF, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CKF {
    public final Context LIZ;

    public final int LIZ() {
        Configuration configuration = this.LIZ.getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        int i2 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp <= 600 && i <= 600) {
            if (i < 500) {
                if (i > 480) {
                    if (i2 > 640) {
                        return 4;
                    }
                    return 3;
                }
                if (i < 360) {
                    return 2;
                }
                return 3;
            }
            return 4;
        }
        return 5;
    }

    public C1CKF(Context context) {
        this.LIZ = context;
    }
}
