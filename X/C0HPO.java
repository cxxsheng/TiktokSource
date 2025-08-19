package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* renamed from: X.0HPO, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HPO {
    public static String LIZ(File file, String str) throws IOException {
        File file2 = new File(str);
        if (!file2.exists()) {
            file2.mkdir();
        }
        ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(file));
        Boolean bool = Boolean.FALSE;
        String name = "";
        for (ZipEntry nextEntry = zipInputStream.getNextEntry(); nextEntry != null; nextEntry = zipInputStream.getNextEntry()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(File.separator);
            sb.append(nextEntry.getName());
            String strRelease = StringBuilderCache.release(sb);
            if (!nextEntry.getName().contains("__MACOSX") && !nextEntry.getName().contains(".DS_Store") && !nextEntry.getName().contains("../")) {
                if (!nextEntry.isDirectory()) {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(strRelease));
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i = zipInputStream.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        bufferedOutputStream.write(bArr, 0, i);
                    }
                    bufferedOutputStream.close();
                } else {
                    File file3 = new File(strRelease);
                    if (!bool.booleanValue()) {
                        bool = Boolean.TRUE;
                        name = nextEntry.getName();
                    }
                    file3.mkdirs();
                }
            }
            zipInputStream.closeEntry();
        }
        zipInputStream.close();
        return name;
    }
}
