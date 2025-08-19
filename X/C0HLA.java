package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HLA, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HLA {
    public static volatile long LIZ = -1;
    public static volatile String LIZIZ;
    public static final String LIZJ;

    public static String LIZIZ() {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext());
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir == null) {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = new File("");
        }
        String absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    static {
        String strLIZIZ = LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZIZ);
        sb.append("/tt_video");
        sb.append("/vesdk/xg/workspace/");
        LIZJ = StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0087  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.io.File LIZ(android.content.Context r5) throws java.io.IOException {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = X.C0HLA.LIZIZ
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L58
            long r3 = java.lang.System.currentTimeMillis()
            long r0 = X.C0HLA.LIZ
            long r3 = r3 - r0
            r1 = 5000(0x1388, double:2.4703E-320)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L58
            java.lang.String r1 = X.C0HLA.LIZIZ
        L1c:
            java.lang.String r0 = "mounted"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            java.lang.String r4 = "/cache/"
            if (r0 == 0) goto L87
            java.io.File r3 = new java.io.File
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = LIZIZ()
            r1.append(r0)
            java.lang.String r0 = "/Android/data/"
            r1.append(r0)
            java.lang.String r0 = r5.getPackageName()
            r1.append(r0)
            r1.append(r4)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L6d
            java.io.File r1 = new java.io.File
            r1.<init>(r2)
            boolean r0 = r1.exists()
            if (r0 != 0) goto L6d
            goto L6a
        L58:
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L67
            X.C0HLA.LIZ = r0     // Catch: java.lang.Throwable -> L67
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState()     // Catch: java.lang.Throwable -> L67
            X.C0HLA.LIZIZ = r0     // Catch: java.lang.Throwable -> L67
            java.lang.String r1 = X.C0HLA.LIZIZ     // Catch: java.lang.Throwable -> L67
            goto L1c
        L67:
            java.lang.String r1 = ""
            goto L1c
        L6a:
            r1.mkdirs()     // Catch: java.lang.Throwable -> L6d
        L6d:
            r3.<init>(r2)
            boolean r0 = r3.exists()
            if (r0 != 0) goto L88
            boolean r0 = r3.mkdirs()
            if (r0 == 0) goto L87
            java.io.File r1 = new java.io.File     // Catch: java.io.IOException -> L88
            java.lang.String r0 = ".nomedia"
            r1.<init>(r3, r0)     // Catch: java.io.IOException -> L88
            r1.createNewFile()     // Catch: java.io.IOException -> L88
            goto L88
        L87:
            r3 = 0
        L88:
            if (r3 != 0) goto L8e
            java.io.File r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(r5)
        L8e:
            if (r3 != 0) goto Lb2
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(r5)
            java.lang.String r0 = r0.getPath()
            r1.append(r0)
            java.lang.String r0 = r5.getPackageName()
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.io.File r3 = new java.io.File
            r3.<init>(r0)
        Lb2:
            java.io.File r1 = new java.io.File
            java.lang.String r0 = "crop_image"
            r1.<init>(r3, r0)
            boolean r0 = r1.exists()
            if (r0 != 0) goto Lc6
            boolean r0 = r1.mkdir()
            if (r0 != 0) goto Lc6
            return r3
        Lc6:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0HLA.LIZ(android.content.Context):java.io.File");
    }
}
