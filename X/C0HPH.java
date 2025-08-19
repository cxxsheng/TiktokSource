package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scx.utils.SCXMonitor;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* renamed from: X.0HPH, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HPH {
    public static File LIZ(File file, String str) throws IOException {
        File file2 = new File(file, str);
        String canonicalPath = file.getCanonicalPath();
        String canonicalPath2 = file2.getCanonicalPath();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(canonicalPath);
        sb.append(File.separator);
        if (canonicalPath2.startsWith(StringBuilderCache.release(sb))) {
            return file2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Zip entry is outside of the target dir: ");
        sb2.append(str);
        IOException iOException = new IOException(StringBuilderCache.release(sb2));
        SCXMonitor.LIZIZ("unzipTargetFile", iOException);
        throw iOException;
    }

    public static boolean LIZIZ(File file, File file2, String str) {
        File parentFile;
        try {
            C19802412Tb.LIZ("ZipUtils", "unzipTargetFile, pref:".concat(str));
            if (!file2.exists()) {
                file2.mkdirs();
            }
            ZipFile zipFile = new ZipFile(file);
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            byte[] bArr = new byte[8192];
            while (enumerationEntries.hasMoreElements()) {
                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                String name = zipEntryNextElement.getName();
                if (name.startsWith(str)) {
                    File fileLIZ = LIZ(file2, name);
                    if (!zipEntryNextElement.isDirectory()) {
                        parentFile = fileLIZ.getParentFile();
                    } else {
                        parentFile = fileLIZ;
                    }
                    if (parentFile != null) {
                        if (!parentFile.isDirectory() && !parentFile.mkdirs()) {
                            new StringBuilder();
                            SCXMonitor.LIZ("unzipTargetFile", O.C("Failed to ensure directory:", parentFile.getAbsolutePath()));
                        }
                        if (zipEntryNextElement.isDirectory()) {
                            continue;
                        } else {
                            InputStream inputStream = zipFile.getInputStream(zipEntryNextElement);
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(fileLIZ);
                                while (true) {
                                    try {
                                        int i = inputStream.read(bArr);
                                        if (i == -1) {
                                            break;
                                        }
                                        fileOutputStream.write(bArr, 0, i);
                                    } finally {
                                    }
                                }
                                fileOutputStream.close();
                                inputStream.close();
                            } finally {
                            }
                        }
                    } else {
                        SCXMonitor.LIZ("unzipTargetFile", "dir null");
                        return false;
                    }
                }
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.scx.ut.zip", "unzipTargetFile", "java/lang/Exception", ProfileManager.VERSION);
            SCXMonitor.LIZIZ("unzipTargetFile", e);
            return false;
        }
    }
}
