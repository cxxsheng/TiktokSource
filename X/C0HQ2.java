package X;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0HQ2, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HQ2 {
    @JvmStatic
    public static final String LIZ(String dir, List<String> filePathList) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(filePathList, "filePathList");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ame-extract-frames");
        sb.append(System.currentTimeMillis());
        sb.append(".zip");
        return LJFF(dir, StringBuilderCache.release(sb), filePathList);
    }

    @JvmStatic
    public static final void LIZLLL(File source, File destDir) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(destDir, "destDir");
        try {
            FileInputStream fileInputStream = new FileInputStream(source);
            String absolutePath = destDir.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            LJ(fileInputStream, absolutePath);
            Intrinsics.checkNotNullExpressionValue(destDir.getAbsolutePath(), "getAbsolutePath(...)");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.t.ut.zip", "unz", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(destDir);
            if (!(e instanceof IOException)) {
                throw new IOException("Error when decompressing zip file.", e);
            }
            throw e;
        }
    }

    @JvmStatic
    public static final void LJ(InputStream inputStream, String destDir) throws Throwable {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        Intrinsics.checkNotNullParameter(destDir, "destDir");
        ZipInputStream zipInputStream = new ZipInputStream(inputStream);
        while (true) {
            try {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry != null) {
                    Intrinsics.checkNotNull(nextEntry);
                    String name = nextEntry.getName();
                    if (name != null && name.length() != 0) {
                        String name2 = nextEntry.getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("..");
                        sb.append(File.separator);
                        if (StringsKt__StringsKt.contains$default((CharSequence) name2, (CharSequence) StringBuilderCache.release(sb), false, 2, (Object) null)) {
                            continue;
                        } else if (nextEntry.isDirectory()) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(destDir);
                            sb2.append(File.separator);
                            sb2.append(nextEntry.getName());
                            new File(StringBuilderCache.release(sb2)).mkdirs();
                        } else {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(destDir);
                            sb3.append(File.separator);
                            sb3.append(nextEntry.getName());
                            File file = new File(StringBuilderCache.release(sb3));
                            File parentFile = file.getParentFile();
                            if (!parentFile.exists()) {
                                parentFile.mkdirs();
                            } else if (file.exists()) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                            } else {
                                file.createNewFile();
                            }
                            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                            try {
                                byte[] bArr = new byte[2048];
                                while (true) {
                                    int i = zipInputStream.read(bArr);
                                    if (i == -1) {
                                        break;
                                    } else {
                                        bufferedOutputStream.write(bArr, 0, i);
                                    }
                                }
                                bufferedOutputStream.flush();
                                CloseableKt.closeFinally(bufferedOutputStream, null);
                            } finally {
                                th = th;
                            }
                        }
                    }
                } else {
                    CloseableKt.closeFinally(zipInputStream, null);
                    return;
                }
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.t.ut.zip", "unz", "java/lang/Throwable", ProfileManager.VERSION);
                } catch (Throwable th2) {
                    th = th2;
                    th = null;
                }
                try {
                    throw th;
                } catch (Throwable th3) {
                    th = th3;
                    CloseableKt.closeFinally(zipInputStream, th);
                    throw th;
                }
            }
        }
    }

    @JvmStatic
    public static final void LIZJ(int i, Context context, String destDir) throws Throwable {
        Resources resources;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(destDir, "destDir");
        if (i != 0 && !TextUtils.isEmpty(destDir) && (resources = context.getResources()) != null) {
            InputStream inputStreamOpenRawResource = resources.openRawResource(i);
            Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
            LJ(inputStreamOpenRawResource, destDir);
        }
    }

    public static void LIZIZ(File file, ZipOutputStream zipOutputStream, String str) throws Throwable {
        int iLastIndexOf$default;
        if (file.isDirectory()) {
            Iterator it = ArrayIteratorKt.iterator(file.listFiles());
            while (it.hasNext()) {
                File file2 = (File) it.next();
                if (file2 != null) {
                    if (file2.isDirectory()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(file.getName());
                        String str2 = File.separator;
                        sb.append(str2);
                        sb.append(file2.getName());
                        sb.append(str2);
                        LIZIZ(file2, zipOutputStream, StringBuilderCache.release(sb));
                    } else {
                        LIZIZ(file2, zipOutputStream, str);
                    }
                }
            }
            return;
        }
        byte[] bArr = new byte[2048];
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
        Throwable th = null;
        try {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            String name = file.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (StringsKt__StringsKt.contains$default((CharSequence) name, '.', false, 2, (Object) null) && (iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) name, '.', 0, false, 6, (Object) null)) >= 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                String strSubstring = name.substring(0, iLastIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb3.append(StringsKt__StringsJVMKt.replace$default(strSubstring, '.', '_', false, 4, (Object) null));
                String strSubstring2 = name.substring(iLastIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                sb3.append(strSubstring2);
                name = StringBuilderCache.release(sb3);
            }
            sb2.append(name);
            zipOutputStream.putNextEntry(new ZipEntry(StringBuilderCache.release(sb2)));
            while (true) {
                int i = bufferedInputStream.read(bArr);
                if (i != -1) {
                    zipOutputStream.write(bArr, 0, i);
                } else {
                    CloseableKt.closeFinally(bufferedInputStream, null);
                    return;
                }
            }
        } catch (Throwable th2) {
            try {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.t.ut.zip", "rec21z", "java/lang/Throwable", ProfileManager.VERSION);
            } catch (Throwable th3) {
                th = th3;
            }
            try {
                throw th2;
            } catch (Throwable th4) {
                th = th4;
                th = th2;
                CloseableKt.closeFinally(bufferedInputStream, th);
                throw th;
            }
        }
    }

    @JvmStatic
    public static final String LJFF(String dir, String fileName, List<String> filePathList) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(filePathList, "filePathList");
        if (filePathList.isEmpty()) {
            return null;
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(dir);
            sb.append(File.separator);
            sb.append(fileName);
            File file = new File(StringBuilderCache.release(sb));
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file)));
            try {
                Iterator<String> it = filePathList.iterator();
                while (it.hasNext()) {
                    File file2 = new File(it.next());
                    if (file2.exists()) {
                        if (file2.isDirectory()) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(file2.getName());
                            sb2.append(File.separator);
                            LIZIZ(file2, zipOutputStream, StringBuilderCache.release(sb2));
                        } else {
                            LIZIZ(file2, zipOutputStream, "");
                        }
                    }
                }
                zipOutputStream.flush();
                String absolutePath = file.getAbsolutePath();
                CloseableKt.closeFinally(zipOutputStream, null);
                return absolutePath;
            } finally {
                th = th;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.t.ut.zip", "z", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
