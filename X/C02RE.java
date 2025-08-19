package X;

import java.io.File;

/* renamed from: X.02RE, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02RE {
    public static long LIZ(File file, long j, int i) {
        File[] fileArrListFiles;
        if (file != null && file.exists()) {
            j = Math.max(j, file.lastModified());
            int i2 = i + 1;
            if (i2 >= 50) {
                return j;
            }
            if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                for (File file2 : fileArrListFiles) {
                    j = Math.max(j, LIZ(file2, j, i2));
                }
            }
        }
        return j;
    }
}
