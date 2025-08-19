package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.utils.CloseableUtils;
import com.bytedance.geckox.utils.MD5Utils;
import com.bytedance.iesgurd.core.EventSubType;
import com.bytedance.iesgurd.meta.ChannelMeta;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.RandomAccessFile;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qbF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1560420qbF {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(File file) {
        if (file.exists()) {
            if (file.isFile()) {
                throw new RuntimeException("create dir failed: path is a file");
            }
        } else if (!file.mkdirs()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create dir failed: ");
            sb.append(file.getPath());
            throw new RuntimeException(StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZLLL(java.io.File r6) {
        /*
            r5 = 1
            if (r6 == 0) goto L34
            boolean r0 = r6.exists()
            if (r0 == 0) goto L34
            boolean r0 = r6.isDirectory()
            if (r0 == 0) goto L2c
            java.io.File[] r4 = r6.listFiles()
            if (r4 == 0) goto L2c
            int r3 = r4.length
            r2 = 1
            r1 = 0
        L18:
            if (r1 >= r3) goto L2a
            r0 = r4[r1]
            if (r2 == 0) goto L28
            boolean r0 = LIZLLL(r0)
            if (r0 == 0) goto L28
            r2 = 1
        L25:
            int r1 = r1 + 1
            goto L18
        L28:
            r2 = 0
            goto L25
        L2a:
            if (r2 == 0) goto L33
        L2c:
            boolean r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r6)
            if (r0 == 0) goto L33
            return r5
        L33:
            r5 = 0
        L34:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1560420qbF.LIZLLL(java.io.File):boolean");
    }

    public static long LJ(File file) {
        if (file.isFile()) {
            return file.length();
        }
        File[] fileArrListFiles = file.listFiles();
        long jLJ = 0;
        if (fileArrListFiles != null) {
            for (File child : fileArrListFiles) {
                Intrinsics.checkExpressionValueIsNotNull(child, "child");
                jLJ += LJ(child);
            }
        }
        return jLJ;
    }

    public static void LIZ(File file) throws Throwable {
        RandomAccessFile randomAccessFile;
        if (!file.exists() || (!Intrinsics.areEqual(file.getName(), "template.js"))) {
            return;
        }
        if (file.length() >= 4) {
            try {
                randomAccessFile = new RandomAccessFile(file, "r");
                int i = 0;
                while (randomAccessFile.readByte() == 0) {
                    try {
                        i++;
                        if (i > 3) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("file start with 4 zero: ");
                            sb.append(file.getName());
                            throw new RuntimeException(StringBuilderCache.release(sb));
                        }
                    } catch (Throwable th) {
                        th = th;
                        CloseableUtils.close(randomAccessFile);
                        throw th;
                    }
                }
                CloseableUtils.close(randomAccessFile);
            } catch (Throwable th2) {
                th = th2;
                randomAccessFile = null;
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("file size less than 4: ");
            sb2.append(file.getName());
            throw new RuntimeException(StringBuilderCache.release(sb2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0022 A[DONT_GENERATE] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZJ(java.io.File r5) {
        /*
            if (r5 == 0) goto L49
            boolean r0 = r5.exists()
            if (r0 == 0) goto L49
            boolean r0 = com.bytedance.geckox.GkFSUtils.LIZJ()     // Catch: java.lang.Throwable -> L13
            if (r0 == 0) goto L22
            boolean r2 = com.bytedance.gkfs.GeckoFileSystem.LIZ(r5)     // Catch: java.lang.Throwable -> L13
            goto L20
        L13:
            r4 = move-exception
            java.lang.String r3 = "c.b.gec5.ut.FileUtils"
            java.lang.String r2 = "del"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L44
            goto L22
        L20:
            if (r2 != 0) goto L26
        L22:
            boolean r2 = LIZLLL(r5)
        L26:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "delete file: "
            r1.<init>(r0)
            r1.append(r2)
            java.lang.String r0 = ", "
            r1.append(r0)
            java.lang.String r0 = r5.getAbsolutePath()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            com.bytedance.geckox.logger.GeckoLogger.LIZ(r0)
            return r2
        L44:
            r0 = move-exception
            LIZLLL(r5)
            throw r0
        L49:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1560420qbF.LIZJ(java.io.File):boolean");
    }

    public static void LJFF(File file, String str, String str2, String str3) {
        Object objCreateFailure;
        boolean z;
        try {
            objCreateFailure = MD5Utils.INSTANCE.getMD5$geckox_noasanRelease(file);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gec5.ut.FileUtils", "uploadFileBrokenEvent", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Long updateTime = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str4 = "path: " + str3 + ", length: " + file.length() + ", md5: " + ((String) objCreateFailure);
        ChannelMeta channelMetaLIZJ = C1560340qb7.LIZJ(str, str2);
        if (channelMetaLIZJ != null) {
            updateTime = channelMetaLIZJ.getUpdateTime();
        }
        long jLastModified = file.lastModified();
        if (updateTime != null && updateTime.longValue() < jLastModified) {
            z = true;
        } else {
            z = false;
        }
        new C1560430qbG(EventSubType.FILE_BROKEN, str, str2, "updateTime: " + updateTime + ", lastModified: " + jLastModified + ", isModified: " + z, str4, 32).LIZIZ();
    }
}
