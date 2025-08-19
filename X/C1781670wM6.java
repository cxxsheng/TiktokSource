package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import androidx.core.content.FileProvider;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.permission.PermissionRequestCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.bytedance.bdp.serviceapi.defaults.image.BdpMediaPickConfig;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionResult;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.bdp.serviceapi.hostimpl.ug.BdpUGRouteService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.io.File;
import java.util.LinkedHashSet;
import java.util.List;

/* renamed from: X.0wM6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1781670wM6 {
    public static final String[] LIZ = {"_data"};

    public static String LIZ(Context context, int i) {
        Cursor cursor = null;
        try {
            Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, LIZ, "kind = 1 AND video_id = ?", new String[]{String.valueOf(i)}, null);
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                try {
                    if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                        String string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(0);
                        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                        return string;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void LIZIZ(final Activity activity, final BdpActivityResultRequest.Callback callback) {
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add("android.permission.CAMERA");
        ((BdpPermissionService) BdpManager.getInst().getService(BdpPermissionService.class)).requestPermissions(activity, linkedHashSet, new PermissionRequestCallback() { // from class: X.0wM5
            @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
            public final void onDenied(List<BdpPermissionResult> list) {
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
            public final void onGranted() {
                Uri uriFromFile;
                File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(activity.getApplicationContext()), "image");
                if (file.exists() || file.mkdirs()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(System.currentTimeMillis());
                    sb.append("-tmp.jpg");
                    File file2 = new File(file, StringBuilderCache.release(sb));
                    BdpMediaPickConfig.currentCameraPhotoPath = file2.getAbsolutePath();
                    Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                    if (Build.VERSION.SDK_INT >= 24) {
                        uriFromFile = FileProvider.getUriForFile(activity, ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getFileProvider(), file2);
                    } else {
                        uriFromFile = Uri.fromFile(file2);
                    }
                    intent.putExtra("output", uriFromFile);
                    BdpUGRouteService bdpUGRouteService = (BdpUGRouteService) BdpManager.getInst().getService(BdpUGRouteService.class);
                    if (bdpUGRouteService != null) {
                        bdpUGRouteService.injectRouteOutParamIntent("16451330", "openImageCapture", intent);
                    }
                    new BdpActivityResultRequest(activity).startForResult(intent, 107, callback);
                }
            }
        }, "bpea-miniapp_openImageCapture_permission");
    }

    public static void LIZJ(final Activity activity, final int i, final BdpActivityResultRequest.Callback callback) {
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add("android.permission.CAMERA");
        ((BdpPermissionService) BdpManager.getInst().getService(BdpPermissionService.class)).requestPermissions(activity, linkedHashSet, new PermissionRequestCallback() { // from class: X.0wM4
            @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
            public final void onDenied(List<BdpPermissionResult> list) {
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
            public final void onGranted() {
                Uri uriFromFile;
                File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(activity.getApplicationContext()), UGCMonitor.TYPE_VIDEO);
                if (file.exists() || file.mkdirs()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(System.currentTimeMillis());
                    sb.append(".mp4");
                    File file2 = new File(file, StringBuilderCache.release(sb));
                    BdpMediaPickConfig.currentCameraVideoPath = file2.getAbsolutePath();
                    if (Build.VERSION.SDK_INT >= 24) {
                        uriFromFile = FileProvider.getUriForFile(activity, ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getFileProvider(), file2);
                    } else {
                        uriFromFile = Uri.fromFile(file2);
                    }
                    Intent intent = new Intent();
                    intent.setAction("android.media.action.VIDEO_CAPTURE");
                    intent.addCategory("android.intent.category.DEFAULT");
                    intent.putExtra("output", uriFromFile);
                    intent.putExtra("android.intent.extra.durationLimit", i);
                    BdpUGRouteService bdpUGRouteService = (BdpUGRouteService) BdpManager.getInst().getService(BdpUGRouteService.class);
                    if (bdpUGRouteService != null) {
                        bdpUGRouteService.injectRouteOutParamIntent("16451330", "openVideoCapture", intent);
                    }
                    new BdpActivityResultRequest(activity).startForResult(intent, 106, callback);
                }
            }
        }, "bpea-miniapp_openVideoCapture_permisson");
    }
}
