package X;

import com.GlobalProxyLancet;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.02Qa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C627302Qa {
    public static boolean LIZ(File file) {
        if (!file.exists()) {
            return true;
        }
        if (!file.isDirectory()) {
            return false;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null && fileArrListFiles.length != 0) {
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2)) {
                        return false;
                    }
                } else if (file2.isDirectory() && !LIZ(file2)) {
                    return false;
                }
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
    }

    public static List<File> LIZIZ(String str, boolean z) {
        File file;
        if (str != null) {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                if (!Character.isWhitespace(str.charAt(i))) {
                    file = new File(str);
                    break;
                }
            }
            file = null;
        } else {
            file = null;
        }
        return LIZJ(file, new C627402Qb(), z);
    }

    public static List LIZJ(File file, C627402Qb c627402Qb, boolean z) {
        if (file != null && file.exists() && file.isDirectory()) {
            ArrayList arrayList = new ArrayList();
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                for (File file2 : fileArrListFiles) {
                    arrayList.add(file2);
                    if (z && file2.isDirectory()) {
                        arrayList.addAll(LIZJ(file2, c627402Qb, true));
                    }
                }
            }
            return arrayList;
        }
        return null;
    }
}
