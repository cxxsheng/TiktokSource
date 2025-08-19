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

/* renamed from: X.0IJQ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IJQ {
    public static final String LIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath());
        sb.append("/");
        sb.append(Environment.DIRECTORY_DCIM);
        sb.append("/Camera");
        LIZ = StringBuilderCache.release(sb);
    }

    public static void LIZ(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.med.ut.BDMediaFileUtils", "cloqui1", "java/io/IOException", ProfileManager.VERSION);
            }
        }
    }

    public static String LJFF(String str) {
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

    public static boolean LJI(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                if ("mounted".equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState())) {
                    File file = new File(str);
                    if (file.exists() && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) {
                        return true;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.med.ut.BDMediaFileUtils", "issdcwri", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static boolean LJ(Context context, Uri uri) throws IOException {
        if (context != null) {
            try {
                AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = context.getContentResolver().openAssetFileDescriptor(uri, "r");
                if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                    return false;
                }
                try {
                    assetFileDescriptorOpenAssetFileDescriptor.close();
                    return true;
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.med.ut.BDMediaFileUtils", "isUriExists", "java/io/IOException", ProfileManager.VERSION);
                    return true;
                }
            } catch (FileNotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sd.xb.cn.med.ut.BDMediaFileUtils", "isUriExists", "java/io/FileNotFoundException", ProfileManager.VERSION);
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

    public static Uri LIZLLL(Context context, String str, String str2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(MiPushMessage.KEY_TITLE, str);
        contentValues.put("_display_name", str);
        contentValues.put("mime_type", str2);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(context.getContentResolver(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
    }

    public static Uri LIZJ(Context context, String str, String str2) {
        Uri contentUri;
        File file = new File(LIZ);
        if (!file.exists()) {
            file.mkdirs();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Environment.DIRECTORY_DCIM);
        sb.append("/Camera/");
        String strRelease = StringBuilderCache.release(sb);
        if (context != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(strRelease)) {
            if (!strRelease.endsWith("/")) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append("/");
                strRelease = StringBuilderCache.release(sb2);
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", str);
            contentValues.put("datetaken", Long.valueOf(System.currentTimeMillis()));
            contentValues.put("mime_type", str2);
            if (Build.VERSION.SDK_INT >= 29) {
                contentUri = MediaStore.Images.Media.getContentUri("external_primary");
                contentValues.put("relative_path", strRelease);
            } else {
                contentUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath());
                sb3.append("/");
                sb3.append(strRelease);
                sb3.append("/");
                sb3.append(str);
                contentValues.put("_data", LJFF(StringBuilderCache.release(sb3)));
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(context.getContentResolver(), contentUri, contentValues);
        }
        return null;
    }
}
