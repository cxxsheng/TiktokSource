package X;

import android.os.Build;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M9K, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M9K {
    public static final Bundle LIZ(C0M9M c0m9m, C567770M8m range) {
        String strLIZ;
        String[] strArrLIZIZ;
        Bundle bundle = new Bundle();
        AbstractC567930M9c abstractC567930M9c = c0m9m.LIZJ;
        String string = null;
        if (abstractC567930M9c != null) {
            strLIZ = abstractC567930M9c.LIZ();
        } else {
            strLIZ = null;
        }
        AbstractC567930M9c abstractC567930M9c2 = c0m9m.LIZJ;
        if (abstractC567930M9c2 != null) {
            strArrLIZIZ = abstractC567930M9c2.LIZIZ();
        } else {
            strArrLIZIZ = null;
        }
        String strLIZIZ = c0m9m.LIZIZ(range);
        Intrinsics.checkNotNullParameter(range, "range");
        int i = range.LIZIZ;
        int i2 = range.LIZ;
        if (Build.VERSION.SDK_INT >= 30 && (i > 0 || i2 > 0)) {
            StringBuilder sb = new StringBuilder();
            if (i < 0) {
                i = -1;
            }
            sb.append(i);
            sb.append(" OFFSET ");
            sb.append(i2);
            string = sb.toString();
        }
        if (strLIZ != null) {
            bundle.putString("android:query-arg-sql-selection", strLIZ);
        }
        if (strLIZIZ != null) {
            bundle.putString("android:query-arg-sql-sort-order", strLIZIZ);
        }
        if (string != null) {
            bundle.putString("android:query-arg-sql-limit", string);
        }
        if (strArrLIZIZ != null) {
            bundle.putStringArray("android:query-arg-sql-selection-args", strArrLIZIZ);
        }
        return bundle;
    }
}
