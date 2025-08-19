package X;

import android.content.ContentUris;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0Hiz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C453100Hiz {
    public static String LIZ(Context context, Uri uri) {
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
                return LIZIZ(context, uri, null, null);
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
                        String strLIZIZ = LIZIZ(context, uriWithAppendedId, null, null);
                        if (strLIZIZ == null) {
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
                            } catch (IOException e) {
                                CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.med.ut.bdf", "con1uritpat", "java/io/IOException", ProfileManager.VERSION);
                            }
                        }
                        return strLIZIZ;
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
                        return LIZIZ(context, uri2, "_id=?", new String[]{strArrSplit2[1]});
                    }
                }
            }
            if (!MiPushMessage.KEY_CONTENT.equals(scheme)) {
                return null;
            }
            context.getContentResolver();
            if ("com.google.android.apps.photos.contentprovider".equals(uri.getAuthority())) {
                String str2 = uri.getPathSegments().get(2);
                if (str2.startsWith(MiPushMessage.KEY_CONTENT)) {
                    return LIZIZ(context, Uri.parse(str2), null, null);
                }
            } else if (("com.android.fileexplorer.myprovider".equals(uri.getAuthority()) || "com.mi.android.globalFileexplorer.myprovider".equals(uri.getAuthority())) && !TextUtils.isEmpty(uri.getPath())) {
                ArrayList arrayList = new ArrayList(uri.getPathSegments());
                arrayList.remove(0);
                StringBuilder sb2 = new StringBuilder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getAbsolutePath());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str3 = (String) it.next();
                    sb2.append("/");
                    sb2.append(str3);
                }
                return sb2.toString();
            }
            String lastPathSegment = uri.getLastPathSegment();
            if (!TextUtils.isEmpty(lastPathSegment) && lastPathSegment.startsWith("/storage/emulated/")) {
                return lastPathSegment;
            }
            if (!TextUtils.isEmpty(lastPathSegment) && lastPathSegment.contains(Constants.COLON_SEPARATOR)) {
                lastPathSegment = lastPathSegment.split(Constants.COLON_SEPARATOR)[1];
            }
            return LIZIZ(context, MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "_id= ?", new String[]{lastPathSegment});
        }
        return uri.getPath();
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0041: MOVE (r7 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:67436609), block:B:23:0x0041 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003c A[PHI: r5
      0x003c: PHI (r5v3 android.database.Cursor) = (r5v2 android.database.Cursor), (r5v5 android.database.Cursor) binds: [B:19:0x003a, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(android.content.Context r8, android.net.Uri r9, java.lang.String r10, java.lang.String[] r11) throws java.lang.Throwable {
        /*
            java.lang.String r1 = "_data"
            java.lang.String[] r4 = new java.lang.String[]{r1}
            r7 = 0
            android.content.ContentResolver r2 = r8.getContentResolver()     // Catch: java.lang.Throwable -> L2b java.lang.IllegalArgumentException -> L2d
            r6 = r11
            r5 = r10
            r3 = r9
            android.database.Cursor r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L2b java.lang.IllegalArgumentException -> L2d
            if (r5 == 0) goto L28
            boolean r0 = r5.moveToFirst()     // Catch: java.lang.IllegalArgumentException -> L26 java.lang.Throwable -> L40
            if (r0 == 0) goto L28
            int r0 = r5.getColumnIndexOrThrow(r1)     // Catch: java.lang.IllegalArgumentException -> L26 java.lang.Throwable -> L40
            java.lang.String r0 = r5.getString(r0)     // Catch: java.lang.IllegalArgumentException -> L26 java.lang.Throwable -> L40
            r5.close()
            return r0
        L26:
            r4 = move-exception
            goto L2f
        L28:
            if (r5 == 0) goto L3f
            goto L3c
        L2b:
            r0 = move-exception
            goto L42
        L2d:
            r4 = move-exception
            r5 = r7
        L2f:
            java.lang.String r3 = "c.b.sd.xb.cn.med.ut.bdf"
            java.lang.String r2 = "gdcol4"
            java.lang.String r1 = "java/lang/IllegalArgumentException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L40
            if (r5 == 0) goto L3f
        L3c:
            r5.close()
        L3f:
            return r7
        L40:
            r0 = move-exception
            r7 = r5
        L42:
            if (r7 == 0) goto L47
            r7.close()
        L47:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C453100Hiz.LIZIZ(android.content.Context, android.net.Uri, java.lang.String, java.lang.String[]):java.lang.String");
    }
}
