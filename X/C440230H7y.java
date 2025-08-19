package X;

import android.text.TextUtils;
import java.io.File;
import java.io.FileFilter;

/* renamed from: X.0H7y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C440230H7y {
    public static String LIZ(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() == 1) {
                sb.append('0');
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    public static String LIZIZ(String str) {
        File parentFile;
        File file = new File(str);
        if (!file.exists() || (parentFile = file.getParentFile()) == null || !parentFile.exists() || !parentFile.isDirectory()) {
            return null;
        }
        final String name = file.getName();
        File[] fileArrListFiles = parentFile.listFiles(new FileFilter() { // from class: X.0H7x
            @Override // java.io.FileFilter
            public final boolean accept(File file2) {
                if (!TextUtils.equals(file2.getName(), name) && file2.getName().matches("[a-fA-F0-9]{32}")) {
                    return true;
                }
                return false;
            }
        });
        if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
            return null;
        }
        return fileArrListFiles[0].getPath();
    }
}
