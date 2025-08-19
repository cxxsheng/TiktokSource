package X;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.zip.CRC32;
import java.util.zip.ZipException;

/* renamed from: X.0Hsz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C459300Hsz {
    public static File LIZ;

    public static File LIZLLL(C1016860cSX c1016860cSX) {
        File file = LIZ;
        if (file != null) {
            return file;
        }
        File fileLIZJ = LIZJ(c1016860cSX);
        LIZ = fileLIZJ;
        if (fileLIZJ == null) {
            return null;
        }
        fileLIZJ.mkdirs();
        if (!LIZ.exists()) {
            return null;
        }
        return LIZ;
    }

    public static File LIZJ(C1016860cSX c1016860cSX) {
        ApplicationInfo applicationInfo = c1016860cSX.LIZ.getApplicationInfo();
        File file = new File(applicationInfo.dataDir, "covode");
        try {
            String str = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(c1016860cSX.LIZ.getPackageManager(), c1016860cSX.LIZ.getPackageName(), 0).versionName;
            long jLIZIZ = LIZIZ(new File(applicationInfo.sourceDir));
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(jLIZIZ);
            return new File(file, StringBuilderCache.release(sb));
        } catch (PackageManager.NameNotFoundException | IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.covode.col.Collector", "getCurrentWorkDir", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static File LJ(C1I1M c1i1m) throws Throwable {
        File file;
        File file2 = LIZ;
        if (file2 == null) {
            return null;
        }
        File[] fileArrListFiles = file2.listFiles();
        if (fileArrListFiles != null) {
            int length = fileArrListFiles.length;
            for (int i = 0; i < length; i++) {
                file = fileArrListFiles[i];
                if ("record".equals(file.getName())) {
                    break;
                }
            }
            file = null;
        } else {
            file = null;
        }
        if (file == null) {
            return null;
        }
        File file3 = new File(LIZ, "record.dat");
        try {
            LIZ(file, file3, c1i1m);
            return file3;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.covode.col.Collector", "obtainUploadingFile", "java/io/IOException", ProfileManager.VERSION);
            return null;
        }
    }

    public static long LIZIZ(File file) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            long length = randomAccessFile.length() - 22;
            if (length >= 0) {
                long j = length - 65536;
                if (j < 0) {
                    j = 0;
                }
                int iReverseBytes = Integer.reverseBytes(101010256);
                do {
                    randomAccessFile.seek(length);
                    if (randomAccessFile.readInt() == iReverseBytes) {
                        randomAccessFile.skipBytes(2);
                        randomAccessFile.skipBytes(2);
                        randomAccessFile.skipBytes(2);
                        randomAccessFile.skipBytes(2);
                        long jReverseBytes = Integer.reverseBytes(randomAccessFile.readInt()) & 4294967295L;
                        CRC32 crc32 = new CRC32();
                        randomAccessFile.seek(4294967295L & Integer.reverseBytes(randomAccessFile.readInt()));
                        byte[] bArr = new byte[8192];
                        int i = randomAccessFile.read(bArr, 0, (int) Math.min(8192L, jReverseBytes));
                        while (i != -1) {
                            crc32.update(bArr, 0, i);
                            jReverseBytes -= i;
                            if (jReverseBytes == 0) {
                                break;
                            }
                            i = randomAccessFile.read(bArr, 0, (int) Math.min(8192L, jReverseBytes));
                        }
                        return crc32.getValue();
                    }
                    length--;
                } while (length >= j);
                throw new ZipException("End Of Central Directory signature not found");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("File too short to be a zip file: ");
            sb.append(randomAccessFile.length());
            throw new ZipException(StringBuilderCache.release(sb));
        } finally {
            randomAccessFile.close();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.io.File r13, java.io.File r14, X.C1I1M r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C459300Hsz.LIZ(java.io.File, java.io.File, X.1I1M):void");
    }
}
