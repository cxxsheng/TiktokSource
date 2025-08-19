package X;

import java.io.File;

/* renamed from: X.0iti, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1264350iti {
    public static final C1264350iti LIZ = new C1264350iti();

    public static long LIZ(File file) {
        long jLIZ = 0;
        if (!file.exists()) {
            return 0L;
        }
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                jLIZ += LIZ(file2);
            }
            return jLIZ;
        }
        return file.length() / 1024;
    }
}
