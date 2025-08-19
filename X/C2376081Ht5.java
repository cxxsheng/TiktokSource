package X;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.io.FilesKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ht5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2376081Ht5 {
    public static final Map<String, String> LIZ;

    public static File LIZJ() {
        Context contextLIZJ = C840820Wrt.LIZJ();
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(contextLIZJ);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir == null) {
            File fileLJIIL = FileHelper.LJIIL(contextLIZJ);
            if (fileLJIIL == null) {
                return FileHelper.getCacheDir(contextLIZJ);
            }
            return fileLJIIL;
        }
        return fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir;
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("3gp", "video/3gpp");
        linkedHashMap.put("apk", "application/vnd.android.package-archive");
        linkedHashMap.put("asf", "video/x-ms-asf");
        linkedHashMap.put("avi", "video/x-msvideo");
        linkedHashMap.put("bin", "application/octet-stream");
        linkedHashMap.put("bmp", "image/bmp");
        linkedHashMap.put("c", "text/plain");
        linkedHashMap.put("class", "application/octet-stream");
        linkedHashMap.put("conf", "text/plain");
        linkedHashMap.put("cpp", "text/plain");
        linkedHashMap.put("doc", "application/msword");
        linkedHashMap.put("docx", "application/vnd.openxmlformats-officedocument.wordprocessingml.document");
        linkedHashMap.put("xls", "application/vnd.ms-excel");
        linkedHashMap.put("xlsx", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        linkedHashMap.put("exe", "application/octet-stream");
        linkedHashMap.put("gif", "image/gif");
        linkedHashMap.put("gtar", "application/x-gtar");
        linkedHashMap.put("gz", "application/x-gzip");
        linkedHashMap.put("h", "text/plain");
        linkedHashMap.put("htm", "text/html");
        linkedHashMap.put("html", "text/html");
        linkedHashMap.put("jar", "application/java-archive");
        linkedHashMap.put("java", "text/plain");
        linkedHashMap.put("jpeg", "image/jpeg");
        linkedHashMap.put("jpg", "image/jpeg");
        linkedHashMap.put("js", "application/x-javascript");
        linkedHashMap.put("log", "text/plain");
        linkedHashMap.put("m3u", "audio/x-mpegurl");
        linkedHashMap.put("m4a", "audio/mp4a-latm");
        linkedHashMap.put("m4b", "audio/mp4a-latm");
        linkedHashMap.put("m4p", "audio/mp4a-latm");
        linkedHashMap.put("m4u", "video/vnd.mpegurl");
        linkedHashMap.put("m4v", "video/x-m4v");
        linkedHashMap.put("mov", "video/quicktime");
        linkedHashMap.put("mp2", "audio/x-mpeg");
        linkedHashMap.put("mp3", "audio/x-mpeg");
        linkedHashMap.put("mp4", "video/mp4");
        linkedHashMap.put("mpc", "application/vnd.mpohun.certificate");
        linkedHashMap.put("mpe", "video/mpeg");
        linkedHashMap.put("mpeg", "video/mpeg");
        linkedHashMap.put("mpg", "video/mpeg");
        linkedHashMap.put("mpg4", "video/mp4");
        linkedHashMap.put("mpga", "audio/mpeg");
        linkedHashMap.put("msg", "application/vnd.ms-outlook");
        linkedHashMap.put("ogg", "audio/ogg");
        linkedHashMap.put("pdf", "application/pdf");
        linkedHashMap.put("png", "image/png");
        linkedHashMap.put("pps", "application/vnd.ms-powerpoint");
        linkedHashMap.put("ppt", "application/vnd.ms-powerpoint");
        linkedHashMap.put("pptx", "application/vnd.openxmlformats-officedocument.presentationml.presentation");
        linkedHashMap.put("prop", "text/plain");
        linkedHashMap.put("rc", "text/plain");
        linkedHashMap.put("rmvb", "audio/x-pn-realaudio");
        linkedHashMap.put("rtf", "application/rtf");
        linkedHashMap.put("sh", "text/plain");
        linkedHashMap.put("tar", "application/x-tar");
        linkedHashMap.put("tgz", "application/x-compressed");
        linkedHashMap.put("txt", "text/plain");
        linkedHashMap.put("wav", "audio/x-wav");
        linkedHashMap.put("wma", "audio/x-ms-wma");
        linkedHashMap.put("wmv", "audio/x-ms-wmv");
        linkedHashMap.put("wps", "application/vnd.ms-works");
        linkedHashMap.put("xml", "text/plain");
        linkedHashMap.put("z", "application/x-compress");
        linkedHashMap.put("zip", "application/x-zip-compressed");
        LIZ = linkedHashMap;
    }

    public static File LIZIZ(File file) {
        String strRelease;
        File file2;
        Intrinsics.checkNotNullParameter(file, "file");
        if (file.exists() && file.isFile()) {
            String parent = file.getParent();
            String nameWithoutExtension = FilesKt__UtilsKt.getNameWithoutExtension(file);
            String extension = FilesKt__UtilsKt.getExtension(file);
            int i = 1;
            if (extension.length() > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('.');
                sb.append(extension);
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = "";
            }
            while (true) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(nameWithoutExtension);
                sb2.append('(');
                int i2 = i + 1;
                sb2.append(i);
                sb2.append(')');
                sb2.append(strRelease);
                file2 = new File(parent, StringBuilderCache.release(sb2));
                if (!file2.exists() || !file2.isFile()) {
                    break;
                }
                i = i2;
            }
            return file2;
        }
        return file;
    }

    public static void LIZ(File srcFile, File destFile) {
        Intrinsics.checkNotNullParameter(srcFile, "srcFile");
        Intrinsics.checkNotNullParameter(destFile, "destFile");
        if (srcFile.isDirectory()) {
            Iterator it = ArrayIteratorKt.iterator(srcFile.listFiles());
            while (it.hasNext()) {
                File file = (File) it.next();
                File file2 = new File(destFile.getAbsolutePath(), file.getName());
                if (file.isFile()) {
                    Intrinsics.checkNotNull(file);
                    LIZ(file, file2);
                } else {
                    if (!file2.exists() && !file2.mkdir()) {
                        return;
                    }
                    Intrinsics.checkNotNull(file);
                    LIZ(file, file2);
                }
            }
            return;
        }
        FilesKt.copyTo$default(srcFile, destFile, true, 0, 4, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZLLL(android.content.Context r12, android.net.Uri r13) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "uri"
            r1 = r13
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            android.content.ContentResolver r0 = r12.getContentResolver()
            r2 = 0
            r3 = r2
            r4 = r2
            r5 = r2
            android.database.Cursor r9 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(r0, r1, r2, r3, r4, r5)
            r4 = 0
            if (r9 == 0) goto L7e
            boolean r0 = r9.moveToFirst()
            if (r0 == 0) goto L7e
            r3 = 104503(0x19837, float:1.4644E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r9)
            java.lang.String r2 = "_display_name"
            if (r0 != 0) goto L90
            r0 = 1
            java.lang.Object[] r10 = new java.lang.Object[r0]
            r1 = 0
            r10[r1] = r2
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r9, r10)
            if (r0 != 0) goto L90
            com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r5.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;)I"
            r12.<init>(r1, r0)
            r0 = 915309247(0x368e82bf, float:4.2471506E-6)
            r12.setHashTokenValue(r0)
            r12.psm = r1
            r6 = 104503(0x19837, float:1.4644E-40)
            java.lang.String r7 = "android/database/Cursor"
            java.lang.String r8 = "getColumnIndex"
            java.lang.String r11 = "int"
            com.bytedance.helios.statichook.api.Result r1 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L7f
            java.lang.String r7 = "android/database/Cursor"
            java.lang.String r8 = "getColumnIndex"
            java.lang.Object r11 = r1.getReturnValue()
            r13 = 0
            r5.postInvoke(r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
        L74:
            r1 = -1
            if (r0 == r1) goto L7b
            java.lang.String r4 = r9.getString(r0)
        L7b:
            r9.close()
        L7e:
            return r4
        L7f:
            int r0 = r9.getColumnIndex(r2)
            java.lang.String r7 = "android/database/Cursor"
            java.lang.String r8 = "getColumnIndex"
            java.lang.Integer r11 = java.lang.Integer.valueOf(r0)
            r13 = 1
            r5.postInvoke(r6, r7, r8, r9, r10, r11, r12, r13)
            goto L74
        L90:
            int r0 = r9.getColumnIndex(r2)
            goto L74
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2376081Ht5.LIZLLL(android.content.Context, android.net.Uri):java.lang.String");
    }

    public static Uri LJ(InputStream inputStream, String str, Context context) throws Exception {
        Intrinsics.checkNotNullParameter(context, "context");
        ContentResolver contentResolver = context.getContentResolver();
        ContentValues contentValues = new ContentValues();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Environment.DIRECTORY_DOWNLOADS);
        sb.append('/');
        sb.append(context.getString(R.string.app_name));
        sb.append("/document/");
        contentValues.put("relative_path", StringBuilderCache.release(sb));
        contentValues.put("_display_name", str);
        contentValues.put("is_pending", (Integer) 1);
        Uri uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(contentResolver, MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues);
        try {
            if (uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert != null) {
                OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert);
                BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(outputStreamOpenOutputStream);
                byte[] bArr = new byte[8192];
                while (true) {
                    int i = bufferedInputStream.read(bArr);
                    if (i > 0) {
                        bufferedOutputStream.write(bArr, 0, i);
                        bufferedOutputStream.flush();
                    } else {
                        bufferedOutputStream.close();
                        bufferedInputStream.close();
                        contentValues.clear();
                        contentValues.put("is_pending", (Integer) 0);
                        GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_update(contentResolver, uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert, contentValues, null, null);
                        return uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert;
                    }
                }
            } else {
                C1267320iyV.LIZ.getClass();
                throw new IOException("Failed to get Downloads uri");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.ah.uti.FileUtil", "saveDownloadPublicFileQ", "java/lang/Exception", ProfileManager.VERSION);
            C1267320iyV.LIZ.getClass();
            Intrinsics.checkNotNull(uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert);
            if (!HeliosOptimize.shouldSkip(240019, contentResolver)) {
                Object[] objArr = {uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert, null, null};
                if (!HeliosOptimize.shouldSkip(240019, contentResolver, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I");
                    extraInfo.setHashTokenValue(1944858828);
                    extraInfo.psm = 0;
                    Result resultPreInvoke = heliosApiHook.preInvoke(240019, "android/content/ContentResolver", "delete", contentResolver, objArr, "int", extraInfo);
                    if (resultPreInvoke.isIntercept()) {
                        ((Integer) resultPreInvoke.getReturnValue()).intValue();
                        throw e;
                    }
                }
            }
            contentResolver.delete(uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert, null, null);
            throw e;
        }
    }
}
