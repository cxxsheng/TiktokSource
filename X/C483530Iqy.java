package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.base.path.MglPathUtil;
import com.tt.miniapp.base.path.DirType;
import com.tt.miniapphost.AppBrandLogger;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0Iqy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C483530Iqy {
    public static final C483530Iqy LIZ = new C483530Iqy();
    public static final ConcurrentHashMap<DirType, String> LIZIZ = new ConcurrentHashMap<>();

    public static boolean LIZ(File file) {
        if (file.exists()) {
            return true;
        }
        file.mkdirs();
        return file.exists();
    }

    public final boolean LJ(BdpAppContext appContext, File localFile) throws IOException {
        String schemeToAbsolutePath;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(localFile, "localFile");
        try {
            schemeToAbsolutePath = localFile.getCanonicalPath();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.ba.pat.MiniGamePathUtils", "iswri", "java/io/IOException", ProfileManager.VERSION);
            AppBrandLogger.e("MiniGamePathUtils", e);
        }
        if (TextUtils.isEmpty(schemeToAbsolutePath)) {
            return false;
        }
        if (!TextUtils.equals(schemeToAbsolutePath, LIZIZ(appContext, DirType.DIR_USER))) {
            Intrinsics.checkNotNullExpressionValue(schemeToAbsolutePath, "schemeToAbsolutePath");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZIZ(appContext, DirType.DIR_USER));
            sb.append(File.separator);
            if (!StringsKt__StringsJVMKt.startsWith$default(schemeToAbsolutePath, StringBuilderCache.release(sb), false, 2, null)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJFF(com.bytedance.bdp.appbase.context.BdpAppContext r8, java.lang.String r9) throws org.json.JSONException {
        /*
            r7 = this;
            java.lang.String r4 = "ttfile://temp"
            java.lang.String r1 = "ttfile://user"
            java.lang.String r0 = "appContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "schemePath"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r6 = 1
            r5 = 0
            boolean r0 = android.text.TextUtils.isEmpty(r9)     // Catch: java.lang.Throwable -> Ldc
            if (r0 == 0) goto L1d
            com.tt.miniapp.base.path.DirType r0 = com.tt.miniapp.base.path.DirType.DIR_CODE_ROOT     // Catch: java.lang.Throwable -> Ldc
            java.lang.String r0 = r7.LIZIZ(r8, r0)     // Catch: java.lang.Throwable -> Ldc
            return r0
        L1d:
            r3 = 0
            r2 = 2
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r9, r1, r5, r2, r3)     // Catch: java.lang.Throwable -> Ldc
            if (r0 == 0) goto L30
            com.tt.miniapp.base.path.DirType r0 = com.tt.miniapp.base.path.DirType.DIR_USER     // Catch: java.lang.Throwable -> Ldc
            java.lang.String r0 = r7.LIZIZ(r8, r0)     // Catch: java.lang.Throwable -> Ldc
            java.lang.String r9 = LIZJ(r9, r0, r1)     // Catch: java.lang.Throwable -> Ldc
            return r9
        L30:
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r9, r4, r5, r2, r3)     // Catch: java.lang.Throwable -> Ldc
            if (r0 == 0) goto L41
            com.tt.miniapp.base.path.DirType r0 = com.tt.miniapp.base.path.DirType.DIR_TEMP     // Catch: java.lang.Throwable -> Ldc
            java.lang.String r0 = r7.LIZIZ(r8, r0)     // Catch: java.lang.Throwable -> Ldc
            java.lang.String r9 = LIZJ(r9, r0, r4)     // Catch: java.lang.Throwable -> Ldc
            return r9
        L41:
            java.lang.String r0 = "http"
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r9, r0, r5, r2, r3)     // Catch: java.lang.Throwable -> Ldc
            if (r0 != 0) goto Ldb
            com.tt.miniapp.base.path.DirType r0 = com.tt.miniapp.base.path.DirType.DIR_CODE_ROOT     // Catch: java.lang.Throwable -> Ldc
            java.lang.String r0 = r7.LIZIZ(r8, r0)     // Catch: java.lang.Throwable -> Ldc
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r9, r0, r5, r2, r3)     // Catch: java.lang.Throwable -> Ldc
            if (r0 != 0) goto Ldb
            com.tt.miniapp.base.path.DirType r0 = com.tt.miniapp.base.path.DirType.DIR_USER     // Catch: java.lang.Throwable -> Ldc
            java.lang.String r0 = r7.LIZIZ(r8, r0)     // Catch: java.lang.Throwable -> Ldc
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r9, r0, r5, r2, r3)     // Catch: java.lang.Throwable -> Ldc
            if (r0 != 0) goto Ldb
            com.tt.miniapp.base.path.DirType r0 = com.tt.miniapp.base.path.DirType.DIR_TEMP     // Catch: java.lang.Throwable -> Ldc
            java.lang.String r0 = r7.LIZIZ(r8, r0)     // Catch: java.lang.Throwable -> Ldc
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r9, r0, r5, r2, r3)     // Catch: java.lang.Throwable -> Ldc
            if (r0 != 0) goto Ldb
            com.tt.miniapp.base.path.DirType r0 = com.tt.miniapp.base.path.DirType.DIR_SDCARD_ROOT     // Catch: java.lang.Throwable -> Ldc
            java.lang.String r0 = r7.LIZIZ(r8, r0)     // Catch: java.lang.Throwable -> Ldc
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r9, r0, r5, r2, r3)     // Catch: java.lang.Throwable -> Ldc
            if (r0 != 0) goto Ldb
            java.lang.String r0 = "ttfile://sc"
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r9, r0, r5, r2, r3)     // Catch: java.lang.Throwable -> Ldc
            if (r0 == 0) goto L8d
            r0 = 11
            java.lang.String r9 = r9.substring(r0)     // Catch: java.lang.Throwable -> Ldc
            java.lang.String r0 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r0)     // Catch: java.lang.Throwable -> Ldc
            return r9
        L8d:
            android.app.Application r0 = r8.getApplicationContext()     // Catch: java.lang.Throwable -> Ldc
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(r0)     // Catch: java.lang.Throwable -> Ldc
            java.lang.String r1 = r0.getCanonicalPath()     // Catch: java.lang.Throwable -> Ldc
            java.lang.String r0 = "appContext.applicationCo…xt.cacheDir.canonicalPath"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> Ldc
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r9, r1, r5, r2, r3)     // Catch: java.lang.Throwable -> Ldc
            if (r0 != 0) goto Ldb
            android.app.Application r0 = r8.getApplicationContext()     // Catch: java.lang.Throwable -> Ldc
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(r0)     // Catch: java.lang.Throwable -> Ldc
            if (r0 == 0) goto Lbf
            java.lang.String r1 = r0.getCanonicalPath()     // Catch: java.lang.Throwable -> Ldc
            java.lang.String r0 = "it.canonicalPath"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> Ldc
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r9, r1, r5, r2, r3)     // Catch: java.lang.Throwable -> Ldc
            if (r0 != r6) goto Lbf
            r0 = 1
            goto Lc0
        Lbf:
            r0 = 0
        Lc0:
            if (r0 != 0) goto Ldb
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Ldc
            com.tt.miniapp.base.path.DirType r0 = com.tt.miniapp.base.path.DirType.DIR_CODE_ROOT     // Catch: java.lang.Throwable -> Ldc
            java.lang.String r0 = r7.LIZIZ(r8, r0)     // Catch: java.lang.Throwable -> Ldc
            r1.append(r0)     // Catch: java.lang.Throwable -> Ldc
            java.lang.String r0 = java.io.File.separator     // Catch: java.lang.Throwable -> Ldc
            r1.append(r0)     // Catch: java.lang.Throwable -> Ldc
            r1.append(r9)     // Catch: java.lang.Throwable -> Ldc
            java.lang.String r9 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Ldc
        Ldb:
            return r9
        Ldc:
            r4 = move-exception
            java.lang.String r3 = "c.mi.me.m.ba.pat.MiniGamePathUtils"
            java.lang.String r2 = "trea1pat"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object[] r1 = new java.lang.Object[r6]
            r1[r5] = r4
            java.lang.String r0 = "MiniGamePathUtils"
            com.tt.miniapphost.AppBrandLogger.e(r0, r1)
            java.lang.String r0 = "schemeToReal"
            X.C483540Iqz.LIZ(r8, r0, r4)
            java.lang.String r0 = ""
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C483530Iqy.LJFF(com.bytedance.bdp.appbase.context.BdpAppContext, java.lang.String):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZIZ(com.bytedance.bdp.appbase.context.BdpAppContext r18, com.tt.miniapp.base.path.DirType r19) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C483530Iqy.LIZIZ(com.bytedance.bdp.appbase.context.BdpAppContext, com.tt.miniapp.base.path.DirType):java.lang.String");
    }

    public final boolean LIZLLL(BdpAppContext appContext, File localFile) throws IOException {
        String schemeToAbsolutePath;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(localFile, "localFile");
        try {
            schemeToAbsolutePath = localFile.getCanonicalPath();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.ba.pat.MiniGamePathUtils", "isrea4", "java/io/IOException", ProfileManager.VERSION);
            AppBrandLogger.e("MiniGamePathUtils", e);
        }
        if (TextUtils.isEmpty(schemeToAbsolutePath)) {
            return false;
        }
        if (!TextUtils.equals(schemeToAbsolutePath, LIZIZ(appContext, DirType.DIR_USER))) {
            Intrinsics.checkNotNullExpressionValue(schemeToAbsolutePath, "schemeToAbsolutePath");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZIZ(appContext, DirType.DIR_USER));
            String str = File.separator;
            sb.append(str);
            if (!StringsKt__StringsJVMKt.startsWith$default(schemeToAbsolutePath, StringBuilderCache.release(sb), false, 2, null) && !TextUtils.equals(schemeToAbsolutePath, LIZIZ(appContext, DirType.DIR_TEMP))) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(LIZIZ(appContext, DirType.DIR_TEMP));
                sb2.append(str);
                if (!StringsKt__StringsJVMKt.startsWith$default(schemeToAbsolutePath, StringBuilderCache.release(sb2), false, 2, null) && !TextUtils.equals(schemeToAbsolutePath, LIZIZ(appContext, DirType.DIR_CODE_ROOT))) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(LIZIZ(appContext, DirType.DIR_CODE_ROOT));
                    sb3.append(str);
                    if (StringsKt__StringsJVMKt.startsWith$default(schemeToAbsolutePath, StringBuilderCache.release(sb3), false, 2, null) || (localFile.exists() && localFile.canRead() && MglPathUtil.LIZLLL(appContext.getApplicationContext(), schemeToAbsolutePath))) {
                        return true;
                    }
                    if (localFile.exists() && localFile.canRead() && MglPathUtil.LJ(appContext.getApplicationContext(), schemeToAbsolutePath)) {
                        return true;
                    }
                    if (localFile.exists() && localFile.canRead()) {
                        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(appContext.getApplicationContext());
                        Intrinsics.checkNotNullExpressionValue(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir, "appContext.applicationContext.cacheDir");
                        if (FilesKt__UtilsKt.startsWith(localFile, fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir)) {
                            return true;
                        }
                    }
                    if (localFile.exists() && localFile.canRead() && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(appContext.getApplicationContext())) != null) {
                        if (FilesKt__UtilsKt.startsWith(localFile, fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir)) {
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public static String LIZJ(String str, String str2, String str3) {
        String strSubstring = str.substring(str3.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        if (!TextUtils.isEmpty(strSubstring)) {
            String separator = File.separator;
            Intrinsics.checkNotNullExpressionValue(separator, "separator");
            if (StringsKt__StringsJVMKt.startsWith$default(strSubstring, separator, false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                String strSubstring2 = str.substring(str3.length());
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                sb.append(strSubstring2);
                return StringBuilderCache.release(sb);
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str2);
        sb2.append(File.separator);
        String strSubstring3 = str.substring(str3.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        sb2.append(strSubstring3);
        return StringBuilderCache.release(sb2);
    }
}
