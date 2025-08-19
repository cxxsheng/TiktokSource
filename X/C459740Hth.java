package X;

import O.O;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Hth, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C459740Hth {
    public static final char[] LIZ = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static boolean LIZIZ(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("..");
        sb.append(File.separator);
        return StringsKt__StringsKt.contains$default((CharSequence) path, (CharSequence) StringBuilderCache.release(sb), false, 2, (Object) null);
    }

    public static void LIZJ(File file) {
        if (file != null && file.isFile() && file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
    }

    public static boolean LJ(File file) {
        if (file.exists() && file.isFile() && file.length() > 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008c A[ADDED_TO_REGION, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0091 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJFF(java.io.File r10) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "file"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            boolean r0 = LJ(r10)
            java.lang.String r9 = ""
            if (r0 != 0) goto Le
            return r9
        Le:
            java.lang.String r5 = "java/io/IOException"
            java.lang.String r4 = "1"
            java.lang.String r3 = "gfimd"
            java.lang.String r2 = "c.b.bmf_mods_lite.com.FileUtils"
            r8 = 0
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L40 java.security.NoSuchAlgorithmException -> L4b
            r1.<init>(r10)     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L40 java.security.NoSuchAlgorithmException -> L4b
            java.lang.String r0 = "MD5"
            java.security.MessageDigest r0 = java.security.MessageDigest.getInstance(r0)     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L40 java.security.NoSuchAlgorithmException -> L4b
            java.security.DigestInputStream r6 = new java.security.DigestInputStream     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L40 java.security.NoSuchAlgorithmException -> L4b
            r6.<init>(r1, r0)     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L40 java.security.NoSuchAlgorithmException -> L4b
            r0 = 262144(0x40000, float:3.67342E-40)
            byte[] r1 = new byte[r0]     // Catch: java.io.IOException -> L3a java.security.NoSuchAlgorithmException -> L3c java.lang.Throwable -> L8d
        L2b:
            int r0 = r6.read(r1)     // Catch: java.io.IOException -> L3a java.security.NoSuchAlgorithmException -> L3c java.lang.Throwable -> L8d
            if (r0 > 0) goto L2b
            java.security.MessageDigest r0 = r6.getMessageDigest()     // Catch: java.io.IOException -> L3a java.security.NoSuchAlgorithmException -> L3c java.lang.Throwable -> L8d
            byte[] r8 = r0.digest()     // Catch: java.io.IOException -> L3a java.security.NoSuchAlgorithmException -> L3c java.lang.Throwable -> L8d
            goto L57
        L3a:
            r0 = move-exception
            goto L42
        L3c:
            r1 = move-exception
            goto L4d
        L3e:
            r1 = move-exception
            goto L8f
        L40:
            r0 = move-exception
            r6 = r8
        L42:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)     // Catch: java.lang.Throwable -> L8d
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L8d
            if (r6 == 0) goto L5f
            goto L57
        L4b:
            r1 = move-exception
            r6 = r8
        L4d:
            java.lang.String r0 = "java/security/NoSuchAlgorithmException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)     // Catch: java.lang.Throwable -> L8d
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)     // Catch: java.lang.Throwable -> L8d
            if (r6 == 0) goto L5f
        L57:
            r6.close()     // Catch: java.io.IOException -> L5b
            goto L5f
        L5b:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)
        L5f:
            if (r8 == 0) goto L8c
            int r7 = r8.length
            if (r7 > 0) goto L65
            return r9
        L65:
            int r0 = r7 << 1
            char[] r6 = new char[r0]
            r5 = 0
            r4 = 0
        L6b:
            if (r5 >= r7) goto L86
            int r3 = r4 + 1
            char[] r2 = X.C459740Hth.LIZ
            r1 = r8[r5]
            int r0 = r1 >> 4
            r0 = r0 & 15
            char r0 = r2[r0]
            r6[r4] = r0
            int r4 = r3 + 1
            r0 = r1 & 15
            char r0 = r2[r0]
            r6[r3] = r0
            int r5 = r5 + 1
            goto L6b
        L86:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r6)
            return r0
        L8c:
            return r9
        L8d:
            r1 = move-exception
            r8 = r6
        L8f:
            if (r8 == 0) goto L99
            r8.close()     // Catch: java.io.IOException -> L95
            throw r1
        L95:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)
        L99:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C459740Hth.LJFF(java.io.File):java.lang.String");
    }

    @JvmStatic
    public static final File LIZLLL(Context context, String dirName) {
        Intrinsics.checkNotNullParameter(dirName, "dirName");
        if (context != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).toString());
            sb.append(File.separator);
            sb.append("bmf_mods_lite_models");
            return new File(StringBuilderCache.release(sb), dirName);
        }
        return new File(new File("/data/local/tmp/bmf_mods_lite_models"), dirName);
    }

    public static boolean LIZ(File file, String md5) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(md5, "md5");
        if (LJ(file) && Intrinsics.areEqual(LJFF(file), md5)) {
            try {
                file.setLastModified(System.currentTimeMillis());
                objCreateFailure = Boolean.TRUE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bmf_mods_lite.com.FileUtils", "safeSetModified", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C461620Hwj.LIZIZ(O.C("set file ", file.getAbsolutePath(), " modified time failed, message: ", thM1869exceptionOrNullimpl.getMessage()));
            }
            return Result.m1872isFailureimpl(objCreateFailure) ? true : true;
        }
        return false;
    }
}
