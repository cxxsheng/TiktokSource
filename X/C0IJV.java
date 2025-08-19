package X;

import android.content.ContentValues;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: X.0IJV, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IJV {
    public static boolean LJ() {
        if (Build.VERSION.SDK_INT >= 29) {
            return true;
        }
        return false;
    }

    public static void LIZ(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ann.uti.BDMediaFileUtils", "cloqui1", "java/io/IOException", ProfileManager.VERSION);
            }
        }
    }

    public static String LJI(String str) {
        int length = str.length();
        char[] charArray = str.toCharArray();
        int i = 0;
        char c = 0;
        int i2 = 0;
        while (i < length) {
            char c2 = charArray[i];
            if (c2 != '/' || c != '/') {
                charArray[i2] = c2;
                i2++;
            }
            i++;
            c = c2;
        }
        if (c == '/' && length > 1) {
            i2--;
        }
        if (i2 != length) {
            return new String(charArray, 0, i2);
        }
        return str;
    }

    public static boolean LJII(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                if ("mounted".equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState())) {
                    File file = new File(str);
                    if (file.exists() && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) {
                        return true;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ann.uti.BDMediaFileUtils", "issdcwri", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static boolean LJFF(Context context, Uri uri) throws IOException {
        if (context != null && uri != null) {
            try {
                AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = context.getContentResolver().openAssetFileDescriptor(uri, "r");
                if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                    return false;
                }
                try {
                    assetFileDescriptorOpenAssetFileDescriptor.close();
                    return true;
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ann.uti.BDMediaFileUtils", "isUriExists", "java/io/IOException", ProfileManager.VERSION);
                    return true;
                }
            } catch (FileNotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.ann.uti.BDMediaFileUtils", "isUriExists", "java/io/FileNotFoundException", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static void LIZIZ(InputStream inputStream, OutputStream outputStream) throws IOException {
        try {
            byte[] bArr = new byte[4096];
            if (outputStream == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Failed to copy input:");
                sb.append(inputStream);
                sb.append("output:");
                sb.append(outputStream);
                throw new IOException(StringBuilderCache.release(sb));
            }
            while (true) {
                int i = inputStream.read(bArr);
                if (i <= 0) {
                    outputStream.flush();
                    return;
                }
                outputStream.write(bArr, 0, i);
            }
        } finally {
            LIZ(inputStream);
            LIZ(outputStream);
        }
    }

    public static Uri LIZLLL(Context context, String str) {
        Uri contentUri;
        if (LJ()) {
            ContentValues contentValues = new ContentValues();
            contentValues.put(MiPushMessage.KEY_TITLE, str);
            contentValues.put("_display_name", str);
            contentValues.put("mime_type", "video/mp4");
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(context.getContentResolver(), MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValues);
        }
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
        String strRelease = StringBuilderCache.release(sb2);
        if (context != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(strRelease)) {
            if (!strRelease.endsWith("/")) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease);
                sb3.append("/");
                strRelease = StringBuilderCache.release(sb3);
            }
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("_display_name", str);
            contentValues2.put("datetaken", Long.valueOf(System.currentTimeMillis()));
            contentValues2.put("mime_type", "video/mp4");
            if (LJ()) {
                contentUri = MediaStore.Video.Media.getContentUri("external_primary");
                contentValues2.put("relative_path", strRelease);
            } else {
                contentUri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath());
                sb4.append("/");
                sb4.append(strRelease);
                sb4.append("/");
                sb4.append(str);
                contentValues2.put("_data", LJI(StringBuilderCache.release(sb4)));
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(context.getContentResolver(), contentUri, contentValues2);
        }
        return null;
    }

    public static Uri LIZJ(Context context, String str) {
        Uri contentUri;
        String str2 = "image/jpeg";
        if (LJ()) {
            if (!str.endsWith(".jpeg") && !str.endsWith(".jpg")) {
                if (str.endsWith(".png")) {
                    str2 = "image/png";
                } else if (str.endsWith(".gif")) {
                    str2 = "image/gif";
                } else if (str.endsWith(".webp")) {
                    str2 = "image/webp";
                } else if (str.endsWith(".bmp")) {
                    str2 = "image/bmp";
                } else if (str.endsWith(".jpg2")) {
                    str2 = "image/jp2";
                } else if (str.endsWith(".tif") || str.endsWith(".tiff")) {
                    str2 = "image/tiff";
                }
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put(MiPushMessage.KEY_TITLE, str);
            contentValues.put("_display_name", str);
            contentValues.put("mime_type", str2);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(context.getContentResolver(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
        }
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
        String strRelease = StringBuilderCache.release(sb2);
        if (context != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(strRelease)) {
            if (!strRelease.endsWith("/")) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease);
                sb3.append("/");
                strRelease = StringBuilderCache.release(sb3);
            }
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("_display_name", str);
            contentValues2.put("datetaken", Long.valueOf(System.currentTimeMillis()));
            contentValues2.put("mime_type", "image/jpeg");
            if (LJ()) {
                contentUri = MediaStore.Images.Media.getContentUri("external_primary");
                contentValues2.put("relative_path", strRelease);
            } else {
                contentUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath());
                sb4.append("/");
                sb4.append(strRelease);
                sb4.append("/");
                sb4.append(str);
                contentValues2.put("_data", LJI(StringBuilderCache.release(sb4)));
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(context.getContentResolver(), contentUri, contentValues2);
        }
        return null;
    }
}
