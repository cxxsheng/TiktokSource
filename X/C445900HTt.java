package X;

import android.content.Context;
import android.content.res.AssetManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0HTt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C445900HTt {
    public static final C445900HTt LIZ = new C445900HTt();

    public static void LIZJ(Context context, String targetDir) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(targetDir, "targetDir");
        try {
            C1898770zOy.LIZ(targetDir, false).mkdirs();
            InputStream inputStreamOpen = context.getAssets().open("empty_subtitle_text_template.zip");
            Throwable th = null;
            try {
                ZipInputStream zipInputStream = new ZipInputStream(inputStreamOpen);
                try {
                    LIZIZ(zipInputStream, targetDir);
                    CloseableKt.closeFinally(zipInputStream, null);
                    CloseableKt.closeFinally(inputStreamOpen, null);
                    objCreateFailure = Boolean.TRUE;
                    Result.m1866constructorimpl(objCreateFailure);
                } finally {
                    th = th;
                }
            } catch (Throwable th2) {
                try {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.inf.cov.uti.ass10", "extractZipFromAssets", "java/lang/Throwable", ProfileManager.VERSION);
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th2;
                        CloseableKt.closeFinally(inputStreamOpen, th);
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        } catch (Throwable th5) {
            CatcherTrace.reportThrowable(th5, "c.s.a.u.aw.t.inf.cov.uti.ass10", "extractZipFromAssets", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th5);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = Boolean.FALSE;
        }
        ((Boolean) objCreateFailure).booleanValue();
    }

    public static void LIZIZ(ZipInputStream zipInputStream, String str) throws IOException {
        while (true) {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            if (nextEntry == null) {
                return;
            }
            String name = nextEntry.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            Throwable th = null;
            String strSubstringAfter$default = StringsKt__StringsKt.substringAfter$default(name, '/', (String) null, 2, (Object) null);
            if (strSubstringAfter$default.length() > 0) {
                File fileLIZJ = C1898770zOy.LIZJ(C1898770zOy.LIZ(str, false), strSubstringAfter$default);
                String canonicalPath = fileLIZJ.getCanonicalPath();
                Intrinsics.checkNotNullExpressionValue(canonicalPath, "getCanonicalPath(...)");
                String canonicalPath2 = C1898770zOy.LIZ(str, false).getCanonicalPath();
                Intrinsics.checkNotNullExpressionValue(canonicalPath2, "getCanonicalPath(...)");
                if (StringsKt__StringsJVMKt.startsWith$default(canonicalPath, canonicalPath2, false, 2, null)) {
                    if (nextEntry.isDirectory()) {
                        fileLIZJ.mkdirs();
                    } else {
                        File parentFile = fileLIZJ.getParentFile();
                        if (parentFile != null) {
                            parentFile.mkdirs();
                        }
                        FileOutputStream fileOutputStream = new FileOutputStream(fileLIZJ);
                        try {
                            byte[] bArr = new byte[8192];
                            while (true) {
                                int i = zipInputStream.read(bArr);
                                if (i <= 0) {
                                    break;
                                } else {
                                    fileOutputStream.write(bArr, 0, i);
                                }
                            }
                            CloseableKt.closeFinally(fileOutputStream, null);
                        } finally {
                        }
                    }
                    fileLIZJ.setLastModified(nextEntry.getTime());
                    zipInputStream.closeEntry();
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Zip entry is outside of target dir: ");
                    sb.append(nextEntry.getName());
                    throw new SecurityException(StringBuilderCache.release(sb));
                }
            }
        }
    }

    public static void LIZ(Context context, String assetsDir, String destDir) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(assetsDir, "assetsDir");
        Intrinsics.checkNotNullParameter(destDir, "destDir");
        File fileLIZ = C1898770zOy.LIZ(destDir, false);
        if (!fileLIZ.exists()) {
            fileLIZ.mkdirs();
        }
        String[] list = context.getAssets().list(assetsDir);
        if (list != null && list.length != 0) {
            Iterator it = ArrayIteratorKt.iterator(list);
            while (it.hasNext()) {
                String str = (String) it.next();
                Intrinsics.checkNotNull(str);
                Throwable th = null;
                if (StringsKt__StringsJVMKt.endsWith$default(str, "/", false, 2, null)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(assetsDir);
                    sb.append(str);
                    String strRelease = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(destDir);
                    sb2.append(str);
                    LIZ(context, strRelease, StringBuilderCache.release(sb2));
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(assetsDir);
                    String str2 = File.separator;
                    sb3.append(str2);
                    sb3.append(str);
                    String strRelease2 = StringBuilderCache.release(sb3);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(destDir);
                    sb4.append(str2);
                    sb4.append(str);
                    String strRelease3 = StringBuilderCache.release(sb4);
                    if (strRelease3 != null) {
                        File fileLIZ2 = C1898770zOy.LIZ(strRelease3, false);
                        if (fileLIZ2.exists()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZ2);
                        }
                        fileLIZ2.getParentFile().mkdirs();
                        AssetManager assets = context.getAssets();
                        Intrinsics.checkNotNull(strRelease2);
                        InputStream inputStreamOpen = assets.open(strRelease2);
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(fileLIZ2);
                            try {
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    int i = inputStreamOpen.read(bArr);
                                    if (i == -1) {
                                        break;
                                    } else {
                                        fileOutputStream.write(bArr, 0, i);
                                    }
                                }
                                fileOutputStream.flush();
                                CloseableKt.closeFinally(fileOutputStream, null);
                                CloseableKt.closeFinally(inputStreamOpen, null);
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.cov.uti.ass10", "copass1fi", "java/lang/Throwable", ProfileManager.VERSION);
                                    try {
                                        throw th;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        CloseableKt.closeFinally(fileOutputStream, th);
                                        throw th;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    th = null;
                                }
                            }
                        } catch (Throwable th5) {
                            try {
                                CatcherTrace.reportThrowable(th5, "c.s.a.u.aw.t.inf.cov.uti.ass10", "copass1fi", "java/lang/Throwable", ProfileManager.VERSION);
                            } catch (Throwable th6) {
                                th = th6;
                            }
                            try {
                                throw th5;
                            } catch (Throwable th7) {
                                th = th7;
                                th = th5;
                                CloseableKt.closeFinally(inputStreamOpen, th);
                                throw th;
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
    }
}
