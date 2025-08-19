package bytedance.util;

import android.content.ContentUris;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class BdFileUtils {
    public static final List<String> LIZ = Arrays.asList("com.kuaishou.nebula.fileprovider", "com.kwai.videoeditor.kyfileprovider", "com.lemon.lvoverseas.provider", "com.lwcx.lw121.fileprovider", "com.zivn.cloudbrush3.utilcode.provider", "com.tencent.mtt.fileprovider", "com.campmobile.snowcamera.fileprovider", "com.android.fileexplorer.myprovider", "com.ifeimo.videoeditor.provider", "com.mi.android.globalFileexplorer.myprovider");
    public static final List<String> LIZIZ = Arrays.asList("com.jk.cutout.application", "com.zone2345.fileprovider", "com.mobile.kadian.fileprovider");

    public static String LIZIZ(Context context, Uri uri) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        BufferedInputStream bufferedInputStream;
        File file;
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
        FileInputStream fileInputStream = null;
        if (parcelFileDescriptorOpenFileDescriptor == null) {
            return null;
        }
        try {
            FileInputStream fileInputStream2 = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
            try {
                bufferedInputStream = new BufferedInputStream(fileInputStream2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(uri.getPath().substring(uri.getPath().lastIndexOf("/")));
                sb.append(".jpg");
                String strRelease = StringBuilderCache.release(sb);
                File file2 = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context), "uritemp");
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                file = new File(file2, strRelease);
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
            } catch (Throwable th) {
                th = th;
                bufferedOutputStream = null;
            }
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i = bufferedInputStream.read(bArr);
                    if (i > 0) {
                        bufferedOutputStream.write(bArr, 0, i);
                    } else {
                        fileInputStream2.close();
                        bufferedOutputStream.close();
                        return file.getAbsolutePath();
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = fileInputStream2;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                if (bufferedOutputStream != null) {
                    bufferedOutputStream.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedOutputStream = null;
        }
    }

    public static String convertUriToPath(Context context, Uri uri) {
        Uri uriWithAppendedId;
        Uri uri2 = null;
        if (uri == null) {
            return null;
        }
        String scheme = uri.getScheme();
        if (!TextUtils.isEmpty(scheme) && !"file".equals(scheme)) {
            if ("http".equals(scheme)) {
                return uri.toString();
            }
            if (MiPushMessage.KEY_CONTENT.equals(scheme) && "media".equals(uri.getAuthority())) {
                return LIZ(context, uri, null, null);
            }
            int i = Build.VERSION.SDK_INT;
            if (DocumentsContract.isDocumentUri(context, uri)) {
                if (TextUtils.equals("com.android.externalstorage.documents", uri.getAuthority())) {
                    String[] strArrSplit = DocumentsContract.getDocumentId(uri).split(Constants.COLON_SEPARATOR);
                    if ("primary".equalsIgnoreCase(strArrSplit[0])) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory());
                        sb.append("/");
                        sb.append(strArrSplit[1]);
                        return StringBuilderCache.release(sb);
                    }
                } else {
                    if (TextUtils.equals("com.android.providers.downloads.documents", uri.getAuthority())) {
                        String documentId = DocumentsContract.getDocumentId(uri);
                        if (documentId != null && documentId.startsWith("raw:")) {
                            return documentId.substring(4);
                        }
                        if (i < 26) {
                            uriWithAppendedId = ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(documentId).longValue());
                        } else {
                            uriWithAppendedId = uri;
                        }
                        String strLIZ = LIZ(context, uriWithAppendedId, null, null);
                        if (strLIZ == null) {
                            try {
                                String absolutePath = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context), "uri_tmp").getAbsolutePath();
                                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
                                if (parcelFileDescriptorOpenFileDescriptor == null) {
                                    return null;
                                }
                                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                                FileOutputStream fileOutputStream = new FileOutputStream(absolutePath);
                                byte[] bArr = new byte[4096];
                                while (true) {
                                    int i2 = fileInputStream.read(bArr);
                                    if (i2 != -1) {
                                        fileOutputStream.write(bArr, 0, i2);
                                    } else {
                                        fileInputStream.close();
                                        fileOutputStream.close();
                                        return new File(absolutePath).getAbsolutePath();
                                    }
                                }
                            } catch (IOException unused) {
                            }
                        }
                        return strLIZ;
                    }
                    if (TextUtils.equals("com.android.providers.media.documents", uri.getAuthority())) {
                        String[] strArrSplit2 = DocumentsContract.getDocumentId(uri).split(Constants.COLON_SEPARATOR);
                        String str = strArrSplit2[0];
                        if (TextUtils.equals("image", str)) {
                            uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                        } else if (TextUtils.equals(UGCMonitor.TYPE_VIDEO, str)) {
                            uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                        } else if (TextUtils.equals("audio", str)) {
                            uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                        }
                        return LIZ(context, uri2, "_id=?", new String[]{strArrSplit2[1]});
                    }
                }
            }
            if (MiPushMessage.KEY_CONTENT.equals(scheme)) {
                context.getContentResolver();
                if ("com.google.android.apps.photos.contentprovider".equals(uri.getAuthority())) {
                    try {
                        String path = uri.getPath();
                        if (path.contains("mediakey")) {
                            return LIZIZ(context, uri);
                        }
                        int iLastIndexOf = path.lastIndexOf("/ORIGINAL");
                        if (iLastIndexOf < 0) {
                            iLastIndexOf = path.lastIndexOf("/ACTUAL");
                        }
                        if (iLastIndexOf < 0) {
                            return null;
                        }
                        return LIZ(context, Uri.parse(path.substring(path.indexOf(MiPushMessage.KEY_CONTENT), path.lastIndexOf("/ORIGINAL"))), null, null);
                    } catch (Exception unused2) {
                        return null;
                    }
                }
                if (LIZ.contains(uri.getAuthority())) {
                    if (!TextUtils.isEmpty(uri.getPath())) {
                        ArrayList arrayList = new ArrayList(uri.getPathSegments());
                        arrayList.remove(0);
                        StringBuilder sb2 = new StringBuilder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getAbsolutePath());
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            String str2 = (String) it.next();
                            sb2.append("/");
                            sb2.append(str2);
                        }
                        return sb2.toString();
                    }
                } else if (LIZIZ.contains(uri.getAuthority())) {
                    String path2 = uri.getPath();
                    if (!TextUtils.isEmpty(path2)) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getAbsolutePath());
                        sb3.append(path2);
                        return StringBuilderCache.release(sb3);
                    }
                }
                String lastPathSegment = uri.getLastPathSegment();
                if (!TextUtils.isEmpty(lastPathSegment) && lastPathSegment.startsWith("/storage/emulated/")) {
                    return lastPathSegment;
                }
                if (!TextUtils.isEmpty(lastPathSegment) && lastPathSegment.contains(Constants.COLON_SEPARATOR)) {
                    lastPathSegment = lastPathSegment.split(Constants.COLON_SEPARATOR)[1];
                }
                if (TextUtils.isDigitsOnly(lastPathSegment)) {
                    return LIZ(context, MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "_id= ?", new String[]{lastPathSegment});
                }
            }
            return null;
        }
        return uri.getPath();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0036 A[PHI: r1
      0x0036: PHI (r1v2 android.database.Cursor) = (r1v1 android.database.Cursor), (r1v3 android.database.Cursor) binds: [B:19:0x0034, B:12:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(android.content.Context r9, android.net.Uri r10, java.lang.String r11, java.lang.String[] r12) throws java.lang.Throwable {
        /*
            java.lang.String r2 = "_data"
            java.lang.String[] r5 = new java.lang.String[]{r2}
            r8 = 0
            android.content.ContentResolver r3 = r9.getContentResolver()     // Catch: java.lang.Throwable -> L2c java.lang.IllegalArgumentException -> L33
            r7 = r12
            r6 = r11
            r4 = r10
            android.database.Cursor r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L2c java.lang.IllegalArgumentException -> L33
            if (r1 == 0) goto L29
            boolean r0 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L26 java.lang.IllegalArgumentException -> L34
            if (r0 == 0) goto L29
            int r0 = r1.getColumnIndexOrThrow(r2)     // Catch: java.lang.Throwable -> L26 java.lang.IllegalArgumentException -> L34
            java.lang.String r0 = r1.getString(r0)     // Catch: java.lang.Throwable -> L26 java.lang.IllegalArgumentException -> L34
            r1.close()
            return r0
        L26:
            r0 = move-exception
            r8 = r1
            goto L2d
        L29:
            if (r1 == 0) goto L39
            goto L36
        L2c:
            r0 = move-exception
        L2d:
            if (r8 == 0) goto L32
            r8.close()
        L32:
            throw r0
        L33:
            r1 = r8
        L34:
            if (r1 == 0) goto L39
        L36:
            r1.close()
        L39:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: bytedance.util.BdFileUtils.LIZ(android.content.Context, android.net.Uri, java.lang.String, java.lang.String[]):java.lang.String");
    }
}
