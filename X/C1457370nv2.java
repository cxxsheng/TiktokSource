package X;

import android.content.Context;
import bytedance.io.BdFileSystem;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nv2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1457370nv2 {
    public static final C1457360nv1 LIZ(Context context, String sourceFilePath) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sourceFilePath, "sourceFilePath");
        File file = new File(sourceFilePath);
        if (!file.exists()) {
            return new C1457360nv1(false, "source file not exists");
        }
        if (!file.isFile()) {
            return new C1457360nv1(false, "source file is not a file");
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context).getCanonicalPath();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context).getAbsolutePath());
        sb.append(File.separator);
        sb.append(file.getName());
        String strRelease = StringBuilderCache.release(sb);
        BdFileSystem.LIZJ(file, new File(strRelease));
        return new C1457360nv1(true, strRelease);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0074 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZIZ(int r10, android.graphics.Bitmap.CompressFormat r11, android.graphics.Bitmap r12, java.io.File r13) {
        /*
            java.lang.String r8 = "1"
            java.lang.String r7 = "java/lang/Throwable"
            java.lang.String r6 = "saimbit"
            java.lang.String r5 = "c.b.a.ann.uti.FileUtilKt"
            java.lang.String r0 = "bitmap"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "format"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            r9 = 0
            boolean r0 = r12.isRecycled()     // Catch: java.lang.Throwable -> L43
            if (r0 == 0) goto L1a
            return r9
        L1a:
            java.io.BufferedOutputStream r4 = new java.io.BufferedOutputStream     // Catch: java.lang.Throwable -> L43
            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L43
            r0.<init>(r13)     // Catch: java.lang.Throwable -> L43
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L43
            r3 = 0
            r12.compress(r11, r10, r4)     // Catch: java.lang.Throwable -> L35
            r4.flush()     // Catch: java.lang.Throwable -> L35
            r2 = 1
            kotlin.io.CloseableKt.closeFinally(r4, r3)     // Catch: java.lang.Throwable -> L46
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L46
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L46
            goto L51
        L35:
            r1 = move-exception
            r2 = 0
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L3e
            throw r1     // Catch: java.lang.Throwable -> L3b
        L3b:
            r0 = move-exception
            r3 = r1
            goto L3f
        L3e:
            r0 = move-exception
        L3f:
            kotlin.io.CloseableKt.closeFinally(r4, r3)     // Catch: java.lang.Throwable -> L46
            throw r0     // Catch: java.lang.Throwable -> L46
        L43:
            r0 = move-exception
            r2 = 0
            goto L47
        L46:
            r0 = move-exception
        L47:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r7, r8)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r0)
        L51:
            java.lang.Throwable r4 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r4 == 0) goto L74
            com.bytedance.ies.bullet.base.utils.logger.HybridLogger r3 = com.bytedance.ies.bullet.base.utils.logger.HybridLogger.INSTANCE
            java.lang.String r2 = "FileUtil"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "saveImageBitmap error:"
            r1.append(r0)
            java.lang.String r0 = r4.getMessage()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 0
            r3.e(r2, r1, r0, r0)
            return r9
        L74:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1457370nv2.LIZIZ(int, android.graphics.Bitmap$CompressFormat, android.graphics.Bitmap, java.io.File):boolean");
    }
}
