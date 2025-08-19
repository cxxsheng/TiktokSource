package com.aweme.storage;

import X.C00FF;
import X.C1289480jYF;
import X.C1CGB;
import X.C1CGH;
import X.C1CGL;
import X.C1CGO;
import X.C1CGQ;
import X.C20149813m1;
import X.C3297019o;
import X.C444060HMr;
import Y.ACallableS433S0100000_47;
import android.app.Activity;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import bolts.Task;
import bytedance.io.BdFileSystem;
import com.GlobalProxyLancet;
import com.aweme.storage.disk.DiskTrace;
import com.aweme.storage.experiments.StorageAbConfig;
import com.bytedance.aweme.smart_client_api.storage.CleanType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.iesgurd.IESGurdKit;
import com.bytedance.iesgurd.statistic.model.CleanStrategy;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.IFileCacheManagerService;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class FileCacheManagerServiceImpl implements IFileCacheManagerService {
    public static volatile FileCacheManagerServiceImpl LIZ;

    public static FileCacheManagerServiceImpl LJIIJJI() {
        if (LIZ == null) {
            synchronized (FileCacheManagerServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new FileCacheManagerServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.IFileCacheManagerService
    public final void LJIIIZ() {
    }

    @Override // com.ss.android.ugc.aweme.IFileCacheManagerService
    public final int LIZLLL() {
        return C3297019o.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.IFileCacheManagerService
    public final int LJ() {
        return C00FF.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.IFileCacheManagerService
    public final long LIZ() {
        return C1CGQ.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.IFileCacheManagerService
    public final boolean isDeepCleanDowngrade() {
        return DeepCleanManager.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.IFileCacheManagerService
    public final void registerStorage() {
        C1CGH.LIZ().LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.IFileCacheManagerService
    public final void LJI() {
        Keva.getRepo("uninstall_ui_opt_repo").storeInt("uninstall_logic_key", -1);
    }

    public static IFileCacheManagerService LJIIJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFileCacheManagerService.class, false);
        if (serviceFromMap != null) {
            return (IFileCacheManagerService) serviceFromMap;
        }
        return LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.IFileCacheManagerService
    public final boolean ultraLowAvailStorage() {
        Lazy lazy = StorageAbConfig.LIZ;
        if (!((Boolean) StorageAbConfig.LIZIZ.getValue()).booleanValue() || BdFileSystem.LJII(AppContextManager.INSTANCE.getApplicationContext()) / 1073741824 >= 1) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.IFileCacheManagerService
    public final void LIZIZ() {
        C1CGB c1cgb;
        C1CGH.LIZ().getClass();
        if (C1CGH.LIZJ.compareAndSet(false, true)) {
            final Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            C1289480jYF.LJ(new C20149813m1(CleanType.EXTREME_LOW_STORAGE));
            final String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext).getAbsolutePath();
            C1CGB c1cgb2 = new C1CGB(applicationContext, absolutePath) { // from class: X.0qWe
                public final String LJFF;

                @Override // X.C1CGB
                public final File LJ() {
                    return new File(this.LJFF);
                }

                @Override // X.C1CGB, X.InterfaceC2221041Bpb
                public final boolean LIZJ() {
                    Map<String, InterfaceC1557390qWM> map = IESGurdKit.LIZ;
                    GeckoLogger.LIZ("IESGurdKit.cleanAllCache");
                    GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
                    Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
                    Map<String, String> accessKeyDirs = geckoGlobalManagerInst.getAccessKeyDirs();
                    Intrinsics.checkExpressionValueIsNotNull(accessKeyDirs, "GeckoGlobalManager.inst().accessKeyDirs");
                    for (Map.Entry<String, String> entry : accessKeyDirs.entrySet()) {
                        Keva keva = C1560340qb7.LIZ;
                        String key = entry.getKey();
                        Intrinsics.checkExpressionValueIsNotNull(key, "it.key");
                        C1560340qb7.LJ(key);
                        C1560420qbF.LIZJ(new File(entry.getValue()));
                    }
                    new C1557530qWa(CleanStrategy.BUSINESS_CALL, 3, null, null, 0L, 0, 252).LIZIZ();
                    return true;
                }

                {
                    this.LJFF = absolutePath;
                }
            };
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create general module:");
            sb.append(c1cgb2);
            StringBuilderCache.release(sb);
            C1289480jYF.LJ(c1cgb2);
            C1289480jYF.LJ(C1CGL.LJII(applicationContext, "luckycat_gecko_root_dir", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext).getAbsolutePath(), "luckycat_gecko_root_dir"));
            C1289480jYF.LJ(C1CGL.LJII(applicationContext, "cjpayWebData", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext).getAbsolutePath(), "cjpayWebData"));
            C1289480jYF.LJ(C1CGL.LJII(applicationContext, "webofflinex", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext).getAbsolutePath(), "webofflinex"));
            C1289480jYF.LJ(C1CGL.LJII(applicationContext, "ocjpayWebData", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(applicationContext).getAbsolutePath(), "cjpayWebData"));
            C1289480jYF.LJ(C1CGL.LJII(applicationContext, "owebofflinex", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(applicationContext, null).getAbsolutePath(), "webofflinex"));
            C1289480jYF.LJ(C1CGL.LJII(applicationContext, "bytebench", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext).getAbsolutePath(), "bytebench"));
            C1289480jYF.LJ(C1CGL.LJII(applicationContext, "app_assets", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext).getParentFile().getAbsolutePath(), "app_assets"));
            final String absolutePath2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext).getAbsolutePath();
            if (applicationContext != null && absolutePath2 != null) {
                c1cgb = new C1CGB(applicationContext, absolutePath2) { // from class: X.1CGC
                    public final String LJFF;
                    public final ArrayList<String> LJI = new ArrayList<>(Arrays.asList("com.bytedance.aweme.smart_client_plugin", "com.ss.android.ugc.aweme.videocache_v2"));

                    @Override // X.C1CGB
                    public final File LJ() {
                        return new File(this.LJFF);
                    }

                    @Override // X.C1CGB, X.InterfaceC2221041Bpb
                    public final long LIZ() {
                        String strRelease;
                        File fileLIZIZ = LIZIZ();
                        long jLIZ = 0;
                        if (fileLIZIZ != null && fileLIZIZ.exists()) {
                            File[] fileArrListFiles = fileLIZIZ.listFiles();
                            if (fileArrListFiles != null) {
                                for (File file : fileArrListFiles) {
                                    if (!this.LJI.contains(file.getName())) {
                                        ArrayList arrayList = (ArrayList) SettingsManager.getInstance().getValueSafely("deep_clean_disable_plugin_name", ArrayList.class, AnonymousClass0105.LIZ);
                                        Objects.requireNonNull(arrayList);
                                        if (!arrayList.contains(file.getName())) {
                                            jLIZ += C444090HMu.LIZ(file.getAbsolutePath());
                                        }
                                    }
                                }
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("get workspace can delete size:");
                            sb2.append(C1CGB.LJI(jLIZ));
                            sb2.append("MB,, path:");
                            sb2.append(fileLIZIZ.getAbsolutePath());
                            StringBuilderCache.release(sb2);
                            return jLIZ;
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("get workspace can delete size:0, path:");
                        if (fileLIZIZ == null) {
                            strRelease = "null";
                        } else {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(fileLIZIZ.getAbsolutePath());
                            sb4.append(" not exists");
                            strRelease = StringBuilderCache.release(sb4);
                        }
                        sb3.append(strRelease);
                        StringBuilderCache.release(sb3);
                        return 0L;
                    }

                    @Override // X.C1CGB, X.InterfaceC2221041Bpb
                    public final boolean LIZJ() {
                        String strRelease;
                        File fileLIZIZ = LIZIZ();
                        if (fileLIZIZ != null && fileLIZIZ.exists()) {
                            File[] fileArrListFiles = fileLIZIZ.listFiles();
                            if (fileArrListFiles != null) {
                                for (File file : fileArrListFiles) {
                                    if (!this.LJI.contains(file.getName())) {
                                        ArrayList arrayList = (ArrayList) SettingsManager.getInstance().getValueSafely("deep_clean_disable_plugin_name", ArrayList.class, AnonymousClass0105.LIZ);
                                        Objects.requireNonNull(arrayList);
                                        if (!arrayList.contains(file.getName())) {
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("clean ");
                                            sb2.append(file.getAbsolutePath());
                                            StringBuilderCache.release(sb2);
                                            if (file.isDirectory()) {
                                                C444090HMu.LIZIZ(file);
                                            } else {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                                            }
                                        }
                                    }
                                }
                                return true;
                            }
                            return true;
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("no need clean, get workspace:");
                        if (fileLIZIZ == null) {
                            strRelease = "null";
                        } else {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(fileLIZIZ.getAbsolutePath());
                            sb4.append(" not exists");
                            strRelease = StringBuilderCache.release(sb4);
                        }
                        sb3.append(strRelease);
                        StringBuilderCache.release(sb3);
                        return false;
                    }

                    {
                        this.LJFF = absolutePath2;
                    }
                };
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("create general module:");
                sb2.append(c1cgb);
                StringBuilderCache.release(sb2);
            } else {
                c1cgb = null;
            }
            C1289480jYF.LJ(c1cgb);
            C1289480jYF.LJ(C1CGL.LJII(applicationContext, ".patchs", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext).getAbsolutePath(), ".patchs"));
            C1289480jYF.LJ(C1CGL.LJII(applicationContext, "im", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext).getAbsolutePath(), "im"));
            C1289480jYF.LJ(C1CGL.LJII(applicationContext, "im_interactive_resource", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext).getAbsolutePath(), "im_interactive_resource"));
            C1289480jYF.LJ(C1CGL.LJII(applicationContext, "install_dmt.apk", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(applicationContext, null).getAbsolutePath(), "install_dmt.apk"));
            C1289480jYF.LJ(C1CGL.LJII(applicationContext, "install_dmt.apk.diff", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(applicationContext, null).getAbsolutePath(), "install_dmt.apk.diff"));
            C1289480jYF.LJ(C1CGL.LJII(applicationContext, "install_dmt.apk.tp", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(applicationContext, null).getAbsolutePath(), "install_dmt.apk.tp"));
            C1289480jYF.LJ(C1CGL.LJII(applicationContext, "install_dmt.apk.diff.tp", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(applicationContext, null).getAbsolutePath(), "install_dmt.apk.diff.tp"));
            C1289480jYF.LJ(C1CGL.LJII(applicationContext, "Download", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(applicationContext, null).getAbsolutePath(), "Download"));
            C1CGO c1cgo = new C1CGO(applicationContext, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext).getAbsolutePath(), "DEEPCLEAN");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("create general module:");
            sb3.append(c1cgo);
            StringBuilderCache.release(sb3);
            C1289480jYF.LJ(c1cgo);
            C1289480jYF.LJ(C1CGL.LJII(applicationContext, "downloader", applicationContext.getDatabasePath("foo").getParentFile().getAbsolutePath(), "downloader.db"));
            C1289480jYF.LJ(C1CGL.LJII(applicationContext, "feature_sdk_database.db", applicationContext.getDatabasePath("foo").getParentFile().getAbsolutePath(), "feature_sdk_database.db"));
            C1289480jYF.LJ(C1CGL.LJII(applicationContext, "apm6", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext).getAbsolutePath(), "apm6"));
            C1289480jYF.LJ(C1CGL.LJII(applicationContext, "npth", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext).getAbsolutePath(), "npth"));
            C1289480jYF.LJ(C1CGL.LJII(applicationContext, "apm6_sdk", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext).getAbsolutePath(), "apm6_sdk"));
            C1289480jYF.LJ(C1CGL.LJII(applicationContext, "origin_text_bg", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext).getAbsolutePath(), "origin_text_bg"));
            C1289480jYF.LJ(C1CGL.LJII(applicationContext, "im_resources", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext).getAbsolutePath(), "im_resources"));
            C1289480jYF.LJ(C1CGL.LJII(applicationContext, "live.memory.analyse", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(applicationContext, null).getAbsolutePath(), "live.memory.analyse"));
            C1289480jYF.LJ(C1CGL.LJII(applicationContext, "Documents", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(applicationContext, null).getAbsolutePath(), "Documents"));
            if (ABManager.getInstance().getBooleanValue(true, "disk_deep_clean_open_ttwebview", 31744, true)) {
                C1289480jYF.LJ(C1CGL.LJII(applicationContext, "webview_bytedance", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext).getAbsolutePath(), "webview_bytedance"));
            }
            C1289480jYF.LJ(C1CGL.LJII(applicationContext, "webviewCACHE_bytedance", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext).getParentFile().getAbsolutePath(), "app_webviewbytedance_com.ss.android.ugc.aweme"));
        }
    }

    @Override // com.ss.android.ugc.aweme.IFileCacheManagerService
    public final void LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DiskTrace.LIZ(context);
    }

    @Override // com.ss.android.ugc.aweme.IFileCacheManagerService
    public final void LJFF(long j) {
        DeepCleanManager.LIZIZ = j;
        DeepCleanManager.LIZ.storeLong("clean_time", j);
    }

    @Override // com.ss.android.ugc.aweme.IFileCacheManagerService
    public final void LJII(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startClean ");
        sb.append(C1CGQ.LIZ);
        StringBuilderCache.release(sb);
        if (!C444060HMr.LJ) {
            try {
                int intValue = ABManager.getInstance().getIntValue(true, "resize_storage_usage", 31744, 0);
                C444060HMr.LIZIZ = intValue;
                if (intValue == 0) {
                    String strLIZLLL = C444060HMr.LIZLLL(activity);
                    if (!TextUtils.isEmpty(strLIZLLL)) {
                        C444060HMr.LIZ(activity, strLIZLLL);
                    }
                } else if (AppMonitor.INSTANCE.getCurrentActivity() == null && !KevaSpAopHook.getSharedPreferences(activity, "box_storage_pref", 0).getBoolean("storage_complete", false)) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        try {
                            if (!EnlargeCompatJobService.a) {
                                EnlargeCompatJobService.a = true;
                                JobInfo.Builder builder = new JobInfo.Builder(20200202, new ComponentName(activity, (Class<?>) EnlargeCompatJobService.class));
                                builder.setMinimumLatency(0L);
                                builder.setOverrideDeadline(PageSessionHandleDelay.DEFAULT);
                                ((JobScheduler) activity.getSystemService("jobscheduler")).schedule(builder.build());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.aw.sto1.enl", "stjob", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(activity, new Intent(activity, (Class<?>) EnlargeJobService.class));
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.aw.sto1.enl", "stjob", "java/lang/Exception", ProfileManager.VERSION);
                C444060HMr.LJFF(9);
            }
        }
        if (!C1CGQ.LIZ) {
            Task.call(new ACallableS433S0100000_47(activity.getApplicationContext(), 14), ThreadPoolHelper.getIOExecutor());
        }
    }

    @Override // com.ss.android.ugc.aweme.IFileCacheManagerService
    public final void LJIIIIZZ(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1CGQ.LJ(context, z);
    }
}
