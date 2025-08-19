package X;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.io.FileInputStream;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0IJU, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IJU {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ() {
        if (IConditionCallKt.fixBridgeStorage() && Build.VERSION.SDK_INT >= 29) {
            return true;
        }
        return false;
    }

    public static String LIZJ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (StringsKt__StringsJVMKt.endsWith$default(url, ".jpeg", false, 2, null) || StringsKt__StringsJVMKt.endsWith$default(url, ".jpg", false, 2, null)) {
            return "image/jpeg";
        }
        if (StringsKt__StringsJVMKt.endsWith$default(url, ".png", false, 2, null)) {
            return "image/png";
        }
        if (StringsKt__StringsJVMKt.endsWith$default(url, ".gif", false, 2, null)) {
            return "image/gif";
        }
        if (StringsKt__StringsJVMKt.endsWith$default(url, ".webp", false, 2, null)) {
            return "image/webp";
        }
        if (StringsKt__StringsJVMKt.endsWith$default(url, ".bmp", false, 2, null)) {
            return "image/bmp";
        }
        if (StringsKt__StringsJVMKt.endsWith$default(url, ".jpg2", false, 2, null)) {
            return "image/jp2";
        }
        if (!StringsKt__StringsJVMKt.endsWith$default(url, ".tif", false, 2, null) && !StringsKt__StringsJVMKt.endsWith$default(url, ".tiff", false, 2, null)) {
            return "image/jpeg";
        }
        return "image/tiff";
    }

    public static Uri LIZ(Context context, String path, boolean z) {
        Uri uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert;
        boolean z2;
        Uri contentUri;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(path, "path");
        File file = new File(path);
        if (z) {
            if (LIZIZ()) {
                String name = file.getName();
                String str = C0IJQ.LIZ;
                uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert = C0IJQ.LIZLLL(context, name, LIZJ(name));
            } else {
                String name2 = file.getName();
                String str2 = C0IJQ.LIZ;
                uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert = C0IJQ.LIZJ(context, name2, LIZJ(name2));
            }
        } else if (LIZIZ()) {
            String name3 = file.getName();
            String str3 = C0IJQ.LIZ;
            ContentValues contentValues = new ContentValues();
            contentValues.put(MiPushMessage.KEY_TITLE, name3);
            contentValues.put("_display_name", name3);
            contentValues.put("mime_type", "video/mp4");
            uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(context.getContentResolver(), MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValues);
        } else {
            String name4 = file.getName();
            String str4 = C0IJQ.LIZ;
            File file2 = new File(C0IJQ.LIZ);
            if (!file2.exists()) {
                file2.mkdirs();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(Environment.DIRECTORY_DCIM);
            sb.append("/Camera/");
            String strRelease = StringBuilderCache.release(sb);
            if (!TextUtils.isEmpty(name4) && !TextUtils.isEmpty(strRelease)) {
                if (!strRelease.endsWith("/")) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append("/");
                    strRelease = StringBuilderCache.release(sb2);
                }
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("_display_name", name4);
                contentValues2.put("datetaken", Long.valueOf(System.currentTimeMillis()));
                contentValues2.put("mime_type", "video/mp4");
                if (Build.VERSION.SDK_INT >= 29) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    contentUri = MediaStore.Video.Media.getContentUri("external_primary");
                    contentValues2.put("relative_path", strRelease);
                } else {
                    contentUri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath());
                    sb3.append("/");
                    sb3.append(strRelease);
                    sb3.append("/");
                    sb3.append(name4);
                    contentValues2.put("_data", C0IJQ.LJFF(StringBuilderCache.release(sb3)));
                }
                uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(context.getContentResolver(), contentUri, contentValues2);
            } else {
                uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert = null;
            }
        }
        if (uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert == null) {
            return null;
        }
        try {
            C0IJQ.LIZIZ(new FileInputStream(path), context.getContentResolver().openOutputStream(uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert));
            Result.m1866constructorimpl(Boolean.valueOf(C0IJQ.LJI(path)));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.med.ut.med22", "copyFileToGallery", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (C0IJQ.LJ(context, uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert)) {
            context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert));
        }
        return uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert;
    }
}
