package X;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVUtil;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.MglStorageUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.service.protocol.storage.StorageService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.base.file.transfer.MiniGameUserDirTransferManager;
import com.minigame.merge.miniapp.base.path.MglPathUtil;
import com.minigame.merge.miniapp.base.storage.transfer.MiniGameStorageTransferManager;
import com.tt.miniapp.base.path.PathUtil;
import com.tt.miniapphost.AppBrandLogger;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Iqo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C483430Iqo {
    public static List LJ() {
        String[] list;
        ArrayList arrayList = new ArrayList();
        Application hostApplication = HostAppInfoUtil.getHostApplication();
        if (hostApplication == null) {
            AppBrandLogger.d("StorageManagerImpl", "context == null");
            return arrayList;
        }
        File fileLIZ = C483230IqU.LIZ(hostApplication);
        if (fileLIZ != null && fileLIZ.exists() && fileLIZ.isDirectory() && (list = fileLIZ.list()) != null) {
            for (String str : list) {
                if (!TextUtils.isEmpty(str) && str.startsWith("tt")) {
                    arrayList.add(str);
                }
            }
        }
        arrayList.addAll(MiniAppFileManager.LIZ(hostApplication));
        return arrayList;
    }

    public final boolean LIZ() {
        AppBrandLogger.d("StorageManagerImpl", "not login");
        Application hostApplication = HostAppInfoUtil.getHostApplication();
        if (hostApplication == null) {
            AppBrandLogger.d("StorageManagerImpl", "context == null");
            return false;
        }
        File fileLIZ = C483230IqU.LIZ(hostApplication);
        if (fileLIZ == null || !fileLIZ.exists() || !fileLIZ.isDirectory()) {
            return false;
        }
        Iterator it = ((ArrayList) LJ()).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            try {
                AppBrandLogger.d("StorageManagerImpl", "clean start, id: ", str);
                C483460Iqr.LIZ(hostApplication, str);
                MiniGameStorageTransferManager.LIZ(str).clear();
                C1802650wtw.LIZIZ(str).LIZ(str);
                C1802650wtw.LIZJ(str, StorageService.StorageType.InnerUser).LIZ(str);
                C1802650wtw.LIZJ(str, StorageService.StorageType.InnerApp).LIZ(str);
                LIZLLL(hostApplication, str);
                AppBrandLogger.d("StorageManagerImpl", "clean StorageInfo end, id: ", str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.sto1.StorageManagerImpl", "cleanById", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.e("StorageManagerImpl", e);
            }
            C483480Iqt.LIZ(hostApplication, str, "", -1L);
        }
        C0JRY.LIZIZ(hostApplication, "mgl_launch_config").edit().clear().commit();
        C0JRY.LIZIZ(hostApplication, "MiniAppCookiePersistence").edit().clear().commit();
        C0JRY.LIZIZ(hostApplication, "TmaExpansionSession").edit().clear().commit();
        C0JRY.LIZIZ(hostApplication, "TmaSession").edit().clear().commit();
        C0JRY.LIZIZ(hostApplication, "mgl_openid").edit().clear().commit();
        BdpAppKVUtil.getInstance().getSharedPreferences(hostApplication, "mgl_session").edit().clear().commit();
        BdpPool.runOnAsyncIfMain(new RunnableC475980Ien(null));
        AppBrandLogger.d("StorageManagerImpl", "clean cleanAllSession end");
        try {
            IOUtils.clearDir(PathUtil.getUserDir(hostApplication));
            IOUtils.clearDir(PathUtil.getMglUserDir(hostApplication));
            Lazy lazy = MglPathUtil.LIZ;
            File extCacheDir = MglStorageUtils.getExtCacheDir(hostApplication, "bdp/sandbox");
            Intrinsics.checkNotNullExpressionValue(extCacheDir, "getExtCacheDir(context, PREFIX_EXTERNAL_CACHE)");
            IOUtils.clearDir(new File(extCacheDir, "user/"));
            IOUtils.clearDir(PathUtil.getTempDir(hostApplication));
            File extCacheDir2 = MglStorageUtils.getExtCacheDir(hostApplication, "bdp/sandbox");
            Intrinsics.checkNotNullExpressionValue(extCacheDir2, "getExtCacheDir(context, PREFIX_EXTERNAL_CACHE)");
            File file = new File(extCacheDir2, "temp/");
            if (!file.exists()) {
                file.mkdirs();
            }
            IOUtils.clearDir(file);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.mi.me.m.sto1.StorageManagerImpl", "cle1whotem1andusdir", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("StorageManagerImpl", e2);
        }
        MiniGameUserDirTransferManager.LIZ(hostApplication);
        IOUtils.delete(new File(PathUtil.getFeedbackLogBaseDir(hostApplication, 2)));
        IOUtils.delete(new File(PathUtil.getFeedbackLogBaseDir(hostApplication, 7)));
        return true;
    }

    public final boolean LIZIZ(String appId) {
        if (TextUtils.isEmpty(appId)) {
            AppBrandLogger.e("StorageManagerImpl", "cleanMiniAppStorage appId is null");
        }
        AppBrandLogger.d("StorageManagerImpl", "not login");
        Application hostApplication = HostAppInfoUtil.getHostApplication();
        if (hostApplication == null) {
            AppBrandLogger.d("StorageManagerImpl", "context == null");
            return false;
        }
        if (!((ArrayList) LJ()).contains(appId)) {
            return false;
        }
        AppBrandLogger.d("StorageManagerImpl", "clean start, id: ", appId);
        try {
            IOUtils.clearDir(PathUtil.getAppUserDir(hostApplication, appId));
            IOUtils.clearDir(PathUtil.getAppMglUserDir(hostApplication, appId));
            Lazy lazy = MglPathUtil.LIZ;
            Intrinsics.checkNotNullParameter(appId, "appId");
            File extCacheDir = MglStorageUtils.getExtCacheDir(hostApplication, "bdp/sandbox");
            Intrinsics.checkNotNullExpressionValue(extCacheDir, "getExtCacheDir(context, PREFIX_EXTERNAL_CACHE)");
            File file = new File(new File(extCacheDir, "user/"), appId);
            if (!file.exists()) {
                file.mkdirs();
            }
            IOUtils.clearDir(file);
            IOUtils.clearDir(PathUtil.getAppTempDir(hostApplication, appId));
            File extCacheDir2 = MglStorageUtils.getExtCacheDir(hostApplication, "bdp/sandbox");
            Intrinsics.checkNotNullExpressionValue(extCacheDir2, "getExtCacheDir(context, PREFIX_EXTERNAL_CACHE)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("temp/");
            sb.append(appId);
            File file2 = new File(extCacheDir2, StringBuilderCache.release(sb));
            if (!file2.exists()) {
                file2.mkdirs();
            }
            IOUtils.clearDir(file2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.sto1.StorageManagerImpl", "cleanTempAndUserDirById", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("StorageManagerImpl", e);
        }
        AppBrandLogger.d("StorageManagerImpl", "clean end,id: ", appId);
        C483460Iqr.LIZ(hostApplication, appId);
        MiniGameStorageTransferManager.LIZ(appId).clear();
        C1802650wtw.LIZIZ(appId).LIZ(appId);
        C1802650wtw.LIZJ(appId, StorageService.StorageType.InnerUser).LIZ(appId);
        C1802650wtw.LIZJ(appId, StorageService.StorageType.InnerApp).LIZ(appId);
        AppBrandLogger.d("StorageManagerImpl", "clean StorageInfo end, id: ", appId);
        return true;
    }

    public final void LIZLLL(Context context, String str) {
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mgl_subscribe_message_");
            sb.append(str);
            SharedPreferences sharedPreferencesLIZIZ = C0JRY.LIZIZ(context, StringBuilderCache.release(sb));
            if (sharedPreferencesLIZIZ != null) {
                sharedPreferencesLIZIZ.edit().clear().apply();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.sto1.StorageManagerImpl", "cleanSubscribeLocalCache", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.i("StorageManagerImpl", "subscribe cache not found");
        }
    }

    public final void LIZJ(Context context, String str) {
        C0JRY.LIZIZ(context, "TmaExpansionSession").edit().remove(str).apply();
        C0JRY.LIZIZ(context, "TmaSession").edit().remove(str).apply();
        C0JRY.LIZIZ(context, "mgl_openid").edit().remove(str).apply();
        BdpAppKVUtil.getInstance().getSharedPreferences(context, "mgl_session").edit().remove(str).apply();
    }
}
