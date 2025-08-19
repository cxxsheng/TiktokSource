package bytedance.io;

import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.database.Cursor;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import bytedance.util.DtfsUtils;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public class BdMediaFileSystem {
    public static final String[] LIZ = {"_id", "_display_name", "date_modified", "date_added", "mime_type", "_size", "width", "height", "relative_path", "_data", "datetaken", "orientation"};
    public static final String[] LIZIZ = {"_id", "_display_name", "date_modified", "date_added", "mime_type", "_size", "width", "height", "_data", "datetaken", "orientation"};
    public static final String[] LIZJ = {"_id", "_display_name", "date_modified", "date_added", "mime_type", "duration", "_size", "width", "height", "relative_path", "_data", "datetaken", "resolution", "orientation"};
    public static final String[] LIZLLL = {"_id", "_display_name", "date_modified", "date_added", "mime_type", "duration", "_size", "width", "height", "_data", "datetaken", "resolution"};
    public static final String[] LJ = {"_id", "_display_name", "date_modified", "date_added", "mime_type", "duration", "_size", "is_music", "album", "album_id", "artist", MiPushMessage.KEY_TITLE, "relative_path", "_data", "datetaken"};
    public static final String[] LJFF = {"_id", "_display_name", "date_modified", "date_added", "mime_type", "duration", "_size", "album", "album_id", "artist", MiPushMessage.KEY_TITLE, "is_music", "_data"};

    static {
        String.valueOf(1);
        String.valueOf(3);
    }

    public static Uri LIZJ(Context context, String str) {
        return LIZLLL(context, str, "video/mp4");
    }

    public static Uri createImageUri(Context context, String str) {
        return LIZ(context, str, "image/jpeg");
    }

    public static String getMimeType(Context context, Uri uri) {
        return context.getContentResolver().getType(uri);
    }

    public static boolean LJIIIZ(Context context, Uri uri) {
        if (context != null && uri != null) {
            try {
                AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = context.getContentResolver().openAssetFileDescriptor(uri, "r");
                if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                    return false;
                }
                try {
                    assetFileDescriptorOpenAssetFileDescriptor.close();
                    return true;
                } catch (IOException unused) {
                    return true;
                }
            } catch (FileNotFoundException unused2) {
            }
        }
        return false;
    }

    public static long getLength(Context context, Uri uri) {
        if ("file".equals(uri.getScheme())) {
            return new File(uri.getPath()).length();
        }
        if (MiPushMessage.KEY_CONTENT.equals(uri.getScheme())) {
            try {
                return context.getContentResolver().openFileDescriptor(uri, "r").getStatSize();
            } catch (Exception unused) {
            }
        }
        return 0L;
    }

    public static void LJIIJ(Context context, String str) {
        Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
        intent.setData(Uri.fromFile(new File(str)));
        context.sendBroadcast(intent);
        String[] strArr = {str};
        if (!HeliosOptimize.shouldSkip(104400, MediaScannerConnection.class)) {
            Object[] objArr = {context, strArr, null, null};
            if (!HeliosOptimize.shouldSkip(104400, MediaScannerConnection.class, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/Context;[Ljava/lang/String;[Ljava/lang/String;Landroid/media/MediaScannerConnection$OnScanCompletedListener;)V");
                extraInfo.setHashTokenValue(677410379);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(104400, "android/media/MediaScannerConnection", "scanFile", MediaScannerConnection.class, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        MediaScannerConnection.scanFile(context, strArr, null, null);
    }

    public static Uri LIZIZ(Context context, String str) {
        Uri contentUri;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath());
        sb.append("/");
        sb.append(Environment.DIRECTORY_MUSIC);
        File file = new File(StringBuilderCache.release(sb));
        if (!file.exists()) {
            file.mkdirs();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(Environment.DIRECTORY_MUSIC);
        sb2.append("/");
        String strRelease = StringBuilderCache.release(sb2);
        if (context != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(strRelease)) {
            if (!strRelease.endsWith("/")) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease);
                sb3.append("/");
                strRelease = StringBuilderCache.release(sb3);
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", str);
            contentValues.put("datetaken", Long.valueOf(System.currentTimeMillis()));
            contentValues.put("mime_type", "audio/mp3");
            if (DtfsUtils.isAndroidQOrLater()) {
                contentUri = MediaStore.Audio.Media.getContentUri("external_primary");
                contentValues.put("relative_path", strRelease);
            } else {
                contentUri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath());
                sb4.append("/");
                sb4.append(strRelease);
                sb4.append("/");
                sb4.append(str);
                contentValues.put("_data", DtfsUtils.removeDupSlash(StringBuilderCache.release(sb4)));
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(context.getContentResolver(), contentUri, contentValues);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0179, code lost:
    
        if (r3 != null) goto L52;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.net.Uri LJFF(android.content.Context r15, java.lang.String r16) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bytedance.io.BdMediaFileSystem.LJFF(android.content.Context, java.lang.String):android.net.Uri");
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0167, code lost:
    
        if (r6 != null) goto L52;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.net.Uri LJI(android.content.Context r14, java.lang.String r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bytedance.io.BdMediaFileSystem.LJI(android.content.Context, java.lang.String):android.net.Uri");
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x015d, code lost:
    
        if (r6 != null) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.net.Uri LJIIIIZZ(android.content.Context r14, java.lang.String r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bytedance.io.BdMediaFileSystem.LJIIIIZZ(android.content.Context, java.lang.String):android.net.Uri");
    }

    public static Uri LIZ(Context context, String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath());
        sb.append("/");
        sb.append(Environment.DIRECTORY_DCIM);
        sb.append("/Camera");
        File file = new File(StringBuilderCache.release(sb));
        if (!file.exists()) {
            file.mkdirs();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(Environment.DIRECTORY_DCIM);
        sb2.append("/Camera/");
        return createImageUri(context, str, str2, StringBuilderCache.release(sb2));
    }

    public static Uri LIZLLL(Context context, String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath());
        sb.append("/");
        sb.append(Environment.DIRECTORY_DCIM);
        sb.append("/Camera");
        File file = new File(StringBuilderCache.release(sb));
        if (!file.exists()) {
            file.mkdirs();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(Environment.DIRECTORY_DCIM);
        sb2.append("/Camera/");
        return LJ(context, str, str2, StringBuilderCache.release(sb2));
    }

    public static Uri LJ(Context context, String str, String str2, String str3) {
        Uri contentUri;
        if (context != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str3)) {
            if (!str3.endsWith("/")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str3);
                sb.append("/");
                str3 = StringBuilderCache.release(sb);
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", str);
            contentValues.put("datetaken", Long.valueOf(System.currentTimeMillis()));
            contentValues.put("mime_type", str2);
            if (DtfsUtils.isAndroidQOrLater()) {
                contentUri = MediaStore.Video.Media.getContentUri("external_primary");
                contentValues.put("relative_path", str3);
            } else {
                contentUri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath());
                sb2.append("/");
                sb2.append(str3);
                sb2.append("/");
                sb2.append(str);
                contentValues.put("_data", DtfsUtils.removeDupSlash(StringBuilderCache.release(sb2)));
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(context.getContentResolver(), contentUri, contentValues);
        }
        return null;
    }

    public static Uri createImageUri(Context context, String str, String str2, String str3) {
        Uri contentUri;
        if (context != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str3)) {
            if (!str3.endsWith("/")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str3);
                sb.append("/");
                str3 = StringBuilderCache.release(sb);
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", str);
            contentValues.put("datetaken", Long.valueOf(System.currentTimeMillis()));
            contentValues.put("mime_type", str2);
            if (DtfsUtils.isAndroidQOrLater()) {
                contentUri = MediaStore.Images.Media.getContentUri("external_primary");
                contentValues.put("relative_path", str3);
            } else {
                contentUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath());
                sb2.append("/");
                sb2.append(str3);
                sb2.append("/");
                sb2.append(str);
                contentValues.put("_data", DtfsUtils.removeDupSlash(StringBuilderCache.release(sb2)));
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(context.getContentResolver(), contentUri, contentValues);
        }
        return null;
    }

    public static List<BdMediaItem> LJII(Context context, String str, String[] strArr, String str2, int i, int i2) {
        boolean z;
        int columnIndexOrThrow;
        int columnIndexOrThrow2;
        String strRelease = str2;
        ArrayList arrayList = new ArrayList();
        Uri uri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = null;
        try {
            if (Build.VERSION.SDK_INT < 30) {
                z = false;
            } else {
                z = true;
            }
            String[] strArr2 = LJ;
            if (z) {
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query(context.getContentResolver(), uri, strArr2, DtfsUtils.LIZJ(i, i2, str, strRelease, strArr), null);
            } else if (DtfsUtils.isAndroidQOrLater()) {
                if (i > 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(" LIMIT ");
                    sb.append(i);
                    sb.append(" OFFSET ");
                    sb.append(i2);
                    String strRelease2 = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(strRelease2);
                    strRelease = StringBuilderCache.release(sb2);
                }
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), uri, strArr2, str, strArr, strRelease);
            } else {
                if (i > 0) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(" LIMIT ");
                    sb3.append(i);
                    sb3.append(" OFFSET ");
                    sb3.append(i2);
                    String strRelease3 = StringBuilderCache.release(sb3);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(strRelease);
                    sb4.append(strRelease3);
                    strRelease = StringBuilderCache.release(sb4);
                }
                uri = uri;
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), uri, LJFF, str, strArr, strRelease);
            }
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == null) {
                return arrayList;
            }
            int columnIndexOrThrow3 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("_id");
            int columnIndexOrThrow4 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("_display_name");
            int columnIndexOrThrow5 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("date_modified");
            int columnIndexOrThrow6 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("date_added");
            int columnIndexOrThrow7 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("mime_type");
            int columnIndexOrThrow8 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("_size");
            int columnIndexOrThrow9 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("is_music");
            int columnIndexOrThrow10 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("duration");
            int columnIndexOrThrow11 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow(MiPushMessage.KEY_TITLE);
            int columnIndexOrThrow12 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("album");
            int columnIndexOrThrow13 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("artist");
            int columnIndexOrThrow14 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("album_id");
            if (DtfsUtils.isAndroidQOrLater()) {
                columnIndexOrThrow2 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("relative_path");
                columnIndexOrThrow = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("datetaken");
            } else {
                columnIndexOrThrow = -1;
                columnIndexOrThrow2 = -1;
            }
            int columnIndexOrThrow15 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("_data");
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath());
            sb5.append("/");
            int length = StringBuilderCache.release(sb5).length();
            while (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToNext()) {
                BdMediaItem bdMediaItem = new BdMediaItem();
                long j = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(columnIndexOrThrow3);
                bdMediaItem.a = j;
                bdMediaItem.b = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(columnIndexOrThrow4);
                bdMediaItem.c = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(columnIndexOrThrow5);
                bdMediaItem.d = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(columnIndexOrThrow6);
                bdMediaItem.e = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(columnIndexOrThrow7);
                bdMediaItem.g = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(columnIndexOrThrow8);
                bdMediaItem.j = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getInt(columnIndexOrThrow9);
                bdMediaItem.f = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(columnIndexOrThrow10);
                bdMediaItem.r = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(columnIndexOrThrow11);
                bdMediaItem.p = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(columnIndexOrThrow12);
                bdMediaItem.q = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(columnIndexOrThrow13);
                bdMediaItem.s = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(columnIndexOrThrow14);
                if (DtfsUtils.isAndroidQOrLater()) {
                    String string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(columnIndexOrThrow2);
                    if (string == null) {
                        String string2 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(columnIndexOrThrow15);
                        String str3 = File.separator;
                        int iLastIndexOf = string2.lastIndexOf(str3);
                        try {
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append(string2.substring(length, iLastIndexOf));
                            sb6.append(str3);
                            string = StringBuilderCache.release(sb6);
                        } catch (IndexOutOfBoundsException unused) {
                            bdMediaItem.l = "";
                        }
                    }
                    bdMediaItem.l = string;
                    bdMediaItem.f5104m = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(columnIndexOrThrow);
                } else {
                    String string3 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(columnIndexOrThrow15);
                    String str4 = File.separator;
                    try {
                        String strSubstring = string3.substring(length, string3.lastIndexOf(str4));
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append(strSubstring);
                        sb7.append(str4);
                        bdMediaItem.l = StringBuilderCache.release(sb7);
                    } catch (IndexOutOfBoundsException unused2) {
                        bdMediaItem.l = "";
                    }
                }
                bdMediaItem.k = ContentUris.withAppendedId(uri, j);
                arrayList.add(bdMediaItem);
            }
            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
            return arrayList;
        } catch (Throwable th) {
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
            }
            throw th;
        }
    }

    public static List<BdMediaItem> getImages(Context context, String str, String[] strArr, String str2, int i, int i2) {
        boolean z;
        int columnIndexOrThrow;
        String strRelease = str2;
        ArrayList arrayList = new ArrayList();
        Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = null;
        try {
            if (Build.VERSION.SDK_INT < 30) {
                z = false;
            } else {
                z = true;
            }
            String[] strArr2 = LIZ;
            if (z) {
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query(context.getContentResolver(), uri, strArr2, DtfsUtils.LIZJ(i, i2, str, strRelease, strArr), null);
            } else if (DtfsUtils.isAndroidQOrLater()) {
                if (i > 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(" LIMIT ");
                    sb.append(i);
                    sb.append(" OFFSET ");
                    sb.append(i2);
                    String strRelease2 = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(strRelease2);
                    strRelease = StringBuilderCache.release(sb2);
                }
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), uri, strArr2, str, strArr, strRelease);
            } else {
                if (i > 0) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(" LIMIT ");
                    sb3.append(i);
                    sb3.append(" OFFSET ");
                    sb3.append(i2);
                    String strRelease3 = StringBuilderCache.release(sb3);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(strRelease);
                    sb4.append(strRelease3);
                    strRelease = StringBuilderCache.release(sb4);
                }
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), uri, LIZIZ, str, strArr, strRelease);
            }
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == null) {
                return arrayList;
            }
            int columnIndexOrThrow2 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("_id");
            int columnIndexOrThrow3 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("_display_name");
            int columnIndexOrThrow4 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("date_modified");
            int columnIndexOrThrow5 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("date_added");
            int columnIndexOrThrow6 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("mime_type");
            int columnIndexOrThrow7 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("_size");
            int columnIndexOrThrow8 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("width");
            int columnIndexOrThrow9 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("height");
            int columnIndexOrThrow10 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("datetaken");
            int columnIndexOrThrow11 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("orientation");
            if (DtfsUtils.isAndroidQOrLater()) {
                columnIndexOrThrow = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("relative_path");
            } else {
                columnIndexOrThrow = -1;
            }
            int columnIndexOrThrow12 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("_data");
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath());
            sb5.append("/");
            int length = StringBuilderCache.release(sb5).length();
            while (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToNext()) {
                BdMediaItem bdMediaItem = new BdMediaItem();
                long j = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(columnIndexOrThrow2);
                bdMediaItem.a = j;
                bdMediaItem.b = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(columnIndexOrThrow3);
                bdMediaItem.c = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(columnIndexOrThrow4);
                bdMediaItem.d = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(columnIndexOrThrow5);
                bdMediaItem.e = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(columnIndexOrThrow6);
                bdMediaItem.g = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(columnIndexOrThrow7);
                bdMediaItem.h = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getInt(columnIndexOrThrow8);
                bdMediaItem.i = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getInt(columnIndexOrThrow9);
                bdMediaItem.f5104m = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(columnIndexOrThrow10);
                bdMediaItem.n = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getInt(columnIndexOrThrow11);
                if (DtfsUtils.isAndroidQOrLater()) {
                    String string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(columnIndexOrThrow);
                    if (string == null) {
                        String string2 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(columnIndexOrThrow12);
                        String str3 = File.separator;
                        int iLastIndexOf = string2.lastIndexOf(str3);
                        try {
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append(string2.substring(length, iLastIndexOf));
                            sb6.append(str3);
                            string = StringBuilderCache.release(sb6);
                        } catch (IndexOutOfBoundsException unused) {
                            bdMediaItem.l = "";
                        }
                    }
                    bdMediaItem.l = string;
                } else {
                    String string3 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(columnIndexOrThrow12);
                    String str4 = File.separator;
                    try {
                        String strSubstring = string3.substring(length, string3.lastIndexOf(str4));
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append(strSubstring);
                        sb7.append(str4);
                        bdMediaItem.l = StringBuilderCache.release(sb7);
                    } catch (IndexOutOfBoundsException unused2) {
                        bdMediaItem.l = "";
                    }
                }
                bdMediaItem.k = ContentUris.withAppendedId(uri, j);
                arrayList.add(bdMediaItem);
            }
            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
            return arrayList;
        } catch (Throwable th) {
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
            }
            throw th;
        }
    }

    public static List<BdMediaItem> getVideos(Context context, String str, String[] strArr, String str2, int i, int i2) {
        boolean z;
        int columnIndexOrThrow;
        int columnIndexOrThrow2;
        String strRelease = str2;
        ArrayList arrayList = new ArrayList();
        Uri uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = null;
        try {
            if (Build.VERSION.SDK_INT < 30) {
                z = false;
            } else {
                z = true;
            }
            String[] strArr2 = LIZJ;
            if (z) {
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query(context.getContentResolver(), uri, strArr2, DtfsUtils.LIZJ(i, i2, str, strRelease, strArr), null);
            } else if (DtfsUtils.isAndroidQOrLater()) {
                if (i > 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(" LIMIT ");
                    sb.append(i);
                    sb.append(" OFFSET ");
                    sb.append(i2);
                    String strRelease2 = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(strRelease2);
                    strRelease = StringBuilderCache.release(sb2);
                }
                uri = uri;
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), uri, strArr2, str, strArr, strRelease);
            } else {
                if (i > 0) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(" LIMIT ");
                    sb3.append(i);
                    sb3.append(" OFFSET ");
                    sb3.append(i2);
                    String strRelease3 = StringBuilderCache.release(sb3);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(strRelease);
                    sb4.append(strRelease3);
                    strRelease = StringBuilderCache.release(sb4);
                }
                uri = uri;
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), uri, LIZLLL, str, strArr, strRelease);
            }
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                int columnIndexOrThrow3 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("_id");
                int columnIndexOrThrow4 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("_display_name");
                int columnIndexOrThrow5 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("date_modified");
                int columnIndexOrThrow6 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("date_added");
                int columnIndexOrThrow7 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("mime_type");
                int columnIndexOrThrow8 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("_size");
                int columnIndexOrThrow9 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("width");
                int columnIndexOrThrow10 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("height");
                int columnIndexOrThrow11 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("duration");
                int columnIndexOrThrow12 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("datetaken");
                int columnIndexOrThrow13 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("resolution");
                if (DtfsUtils.isAndroidQOrLater()) {
                    columnIndexOrThrow = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("relative_path");
                    columnIndexOrThrow2 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("orientation");
                } else {
                    columnIndexOrThrow = -1;
                    columnIndexOrThrow2 = -1;
                }
                int columnIndexOrThrow14 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("_data");
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath());
                sb5.append("/");
                int length = StringBuilderCache.release(sb5).length();
                while (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToNext()) {
                    BdMediaItem bdMediaItem = new BdMediaItem();
                    long j = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(columnIndexOrThrow3);
                    bdMediaItem.a = j;
                    int i3 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getInt(columnIndexOrThrow9);
                    int i4 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getInt(columnIndexOrThrow10);
                    bdMediaItem.b = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(columnIndexOrThrow4);
                    bdMediaItem.c = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(columnIndexOrThrow5);
                    bdMediaItem.d = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(columnIndexOrThrow6);
                    bdMediaItem.e = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(columnIndexOrThrow7);
                    bdMediaItem.g = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(columnIndexOrThrow8);
                    bdMediaItem.h = i3;
                    bdMediaItem.i = i4;
                    bdMediaItem.f = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(columnIndexOrThrow11);
                    bdMediaItem.f5104m = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(columnIndexOrThrow12);
                    bdMediaItem.o = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(columnIndexOrThrow13);
                    if (DtfsUtils.isAndroidQOrLater()) {
                        String string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(columnIndexOrThrow);
                        int i5 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getInt(columnIndexOrThrow2);
                        if (string == null) {
                            String string2 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(columnIndexOrThrow14);
                            String str3 = File.separator;
                            int iLastIndexOf = string2.lastIndexOf(str3);
                            try {
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append(string2.substring(length, iLastIndexOf));
                                sb6.append(str3);
                                string = StringBuilderCache.release(sb6);
                            } catch (IndexOutOfBoundsException unused) {
                                bdMediaItem.l = "";
                            }
                        }
                        bdMediaItem.l = string;
                        bdMediaItem.n = i5;
                    } else {
                        String string3 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(columnIndexOrThrow14);
                        String str4 = File.separator;
                        try {
                            String strSubstring = string3.substring(length, string3.lastIndexOf(str4));
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append(strSubstring);
                            sb7.append(str4);
                            bdMediaItem.l = StringBuilderCache.release(sb7);
                        } catch (IndexOutOfBoundsException unused2) {
                            bdMediaItem.l = "";
                        }
                    }
                    bdMediaItem.k = ContentUris.withAppendedId(uri, j);
                    arrayList.add(bdMediaItem);
                }
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
            }
            return arrayList;
        } catch (Throwable th) {
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
            }
            throw th;
        }
    }
}
