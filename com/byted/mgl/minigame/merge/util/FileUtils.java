package com.byted.mgl.minigame.merge.util;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class FileUtils {
    public static final FileUtils INSTANCE = new FileUtils();

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0063: MOVE (r5 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:17104995), block:B:31:0x0063 */
    @JvmStatic
    public static final byte[] readFile(String filePath) {
        boolean z;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        if (filePath.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        FileInputStream fileInputStream3 = null;
        if (z) {
            return null;
        }
        File file = new File(filePath);
        try {
            if (!file.exists()) {
                return null;
            }
            try {
                fileInputStream2 = new FileInputStream(file);
                try {
                    byte[] bArr = new byte[1024];
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        int i = fileInputStream2.read(bArr);
                        if (i != -1) {
                            byteArrayOutputStream.write(bArr, 0, i);
                        } else {
                            fileInputStream2.close();
                            byteArrayOutputStream.close();
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            fileInputStream2.close();
                            return byteArray;
                        }
                    }
                } catch (Exception e) {
                    e = e;
                    BdpLogger.w("FileUtils", "readFile has exception", e);
                    if (fileInputStream2 != null) {
                        fileInputStream2.close();
                    }
                    return null;
                }
            } catch (Exception e2) {
                e = e2;
                fileInputStream2 = null;
            } catch (Throwable th) {
                th = th;
                if (fileInputStream3 != null) {
                    fileInputStream3.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStream3 = fileInputStream;
        }
    }

    @JvmStatic
    public static final byte[] readFiles(List<String> filePaths) {
        Intrinsics.checkNotNullParameter(filePaths, "filePaths");
        if (filePaths.isEmpty()) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            Iterator<T> it = filePaths.iterator();
            while (it.hasNext()) {
                byte[] file = readFile((String) it.next());
                if (file != null) {
                    byteArrayOutputStream.write(file);
                }
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e) {
            BdpLogger.w("FileUtils", "readFiles has exception", e);
            return null;
        } finally {
            byteArrayOutputStream.close();
        }
    }
}
