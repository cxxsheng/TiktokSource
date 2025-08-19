package X;

import Y.ARunnableS0S2002100_50;
import Y.ARunnableS383S0100000_47;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Process;
import com.GlobalProxyLancet;
import com.aweme.storage.FileCacheManagerServiceImpl;
import com.bytedance.apm.ApmAgent;
import com.bytedance.apm.ApmContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.alog.middleware.ALogService;
import com.ss.android.agilelogger.ALog;
import com.ss.android.agilelogger.ALogConfig;
import com.ss.android.ugc.aweme.ab.ALogLevelRestrictAB;
import com.ss.android.ugc.aweme.ab.ALogQueueOptAB;
import com.ss.android.ugc.aweme.ab.ScrollBgTaskOptAB;
import com.ss.android.ugc.aweme.experiment.ALogDiskSizeConfig;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.io.File;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Fn9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2321441Fn9 implements InterfaceC588202Az {
    public static final C21686319nG LIZIZ = C21686319nG.LIZJ();
    public static final ExecutorService LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(new ThreadFactoryC435860GwH("alog-thread-pool"));
    public final boolean LIZ;

    @Override // X.InterfaceC588202Az
    public final /* synthetic */ void LIZ() {
    }

    @Override // X.InterfaceC588202Az
    public final void LJ() {
    }

    @Override // X.InterfaceC588202Az
    public final String getLogTag() {
        return "AppLog";
    }

    @Override // X.InterfaceC588202Az
    public final boolean isEnable() {
        return this.LIZ;
    }

    @Override // X.InterfaceC588202Az
    public final void init() {
        if (!C337801Cr.LIZ()) {
            LJFF();
        }
    }

    public static void LJFF() {
        int i;
        boolean z;
        String bufferDirPath;
        File[] fileArrListFiles;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir;
        File file;
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(applicationContext, C0I8S.LIZ, 0);
        String absolutePath = null;
        if (!sharedPreferences.getBoolean("old_alog_cleaned_tag", false) && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_isExternalStorageEmulated()) {
            if (applicationContext == null) {
                fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = null;
            } else {
                fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(applicationContext, null);
            }
            try {
                sharedPreferences.edit().putBoolean("old_alog_cleaned_tag", true).apply();
                if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir == null) {
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(applicationContext, null) != null) {
                        fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(applicationContext, null), "logs");
                        file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir, "logs");
                        if (file.exists()) {
                            ThreadPoolHelper.getDefaultExecutor().execute(new ARunnableS383S0100000_47(file, 3));
                        }
                    }
                } else {
                    file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir, "logs");
                    if (file.exists() && file.isDirectory()) {
                        ThreadPoolHelper.getDefaultExecutor().execute(new ARunnableS383S0100000_47(file, 3));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.fil4", "cle1dep6al", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        File fileLIZLLL = C2231721CGh.LIZLLL(applicationContext);
        if (FileCacheManagerServiceImpl.LJIIJ().ultraLowAvailStorage()) {
            i = 5242880;
        } else {
            i = 20971520;
        }
        long jIntValue = i;
        if (((Boolean) ALogDiskSizeConfig.LIZJ.getValue()).booleanValue()) {
            jIntValue = ALogDiskSizeConfig.LIZ.getValue().intValue();
        }
        ALogConfig.Builder builder = new ALogConfig.Builder(applicationContext.getApplicationContext());
        builder.setMaxDirSize((int) jIntValue);
        builder.LJ = 2097152;
        if (!((Boolean) ALogQueueOptAB.LIZIZ.getValue()).booleanValue() && !((Boolean) ALogQueueOptAB.LIZJ.getValue()).booleanValue()) {
            z = false;
        } else {
            z = true;
        }
        builder.LJIIL = z;
        builder.LIZIZ = 18;
        if (fileLIZLLL != null) {
            absolutePath = fileLIZLLL.getAbsolutePath();
        }
        builder.setLogDirPath(absolutePath);
        builder.setOffloadMainThreadWrite(true);
        if (C385001Uv.LJ("ab_repo_cold_boot").LIZ("alog_new_encrypt_opt", "com/ss/android/ugc/aweme/experiment/ALogNewEncryptOptAB", "default", false)) {
            builder.LJIILJJIL = true;
        }
        ALogConfig aLogConfigBuild = builder.build();
        ALog.setsPackageClassName(CrashlyticsWrapper.class.getCanonicalName());
        ALog.addNativeFuncAddrCallback(new InterfaceC2321461FnB() { // from class: X.1FnA
            @Override // X.InterfaceC2321461FnB
            public final void LIZ(long j) {
                Npth.setAlogFlushV2Addr(ALog.getAlogNativeFlushV2FuncAddr());
                Npth.setAlogLogDirAddr(ALog.getAlogNativeLogStoreDirFuncAddr());
            }
        });
        if (ApmContext.getAlogFilesDir() == null && aLogConfigBuild.getLogDirPath() != null) {
            ApmContext.setAlogFilesDir(aLogConfigBuild.getLogDirPath());
        }
        if (C0H7O.LIZIZ(applicationContext) && (bufferDirPath = aLogConfigBuild.getBufferDirPath()) != null) {
            File file2 = new File(bufferDirPath);
            String strLIZ = C0H7O.LIZ();
            if (strLIZ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLIZ);
                sb.append("__default");
                String strRelease = StringBuilderCache.release(sb);
                if (file2.exists() && (fileArrListFiles = file2.listFiles()) != null) {
                    for (File file3 : fileArrListFiles) {
                        if (!file3.getName().contains(strRelease) && file3.lastModified() < System.currentTimeMillis() - 86400000) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file3);
                        }
                    }
                }
            }
        }
        ALog.init(aLogConfigBuild);
        ALog.changeLevel(ALogLevelRestrictAB.LIZ());
        ALog.setDebug(false);
        ALogService.LIZ = new C1EWI();
        ALog.addLogFileDeleteListener(new C0G2O() { // from class: X.0G2N
            @Override // X.C0G2O
            public final void LIZ(int i2, long j, String str) throws JSONException {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("instance_name", str);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("max_log_duration", (System.currentTimeMillis() - j) / 1000);
                    ApmAgent.monitorStatusAndEvent("alog_retention_time", i2, jSONObject, jSONObject2, null);
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ana1.ALogOnLogLisenter", "lambda$initALog$0", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
        });
    }

    public C2321441Fn9(boolean z) {
        this.LIZ = z;
    }

    @Override // X.InterfaceC588202Az
    public final void LIZIZ(String str, Throwable th) {
        ALog.e(str, th);
    }

    @Override // X.InterfaceC588202Az
    public final void LIZJ(String str, String str2, Exception exc) {
        ALog.e(str, str2, exc);
    }

    @Override // X.InterfaceC588202Az
    public final void LIZLLL(int i, String str, String str2) {
        LJI(i, str, str2);
    }

    public static void LJI(int i, String str, String str2) {
        if (i < ALogLevelRestrictAB.LIZ()) {
            return;
        }
        if (!str.startsWith("SIM-RADAR-") && ScrollBgTaskOptAB.LIZ()) {
            C21686319nG c21686319nG = LIZIZ;
            if (c21686319nG.LIZJ) {
                c21686319nG.LIZIZ.add(new ARunnableS0S2002100_50(i, Process.myTid(), System.currentTimeMillis(), str, str2, 1));
                c21686319nG.LIZ();
                return;
            }
        }
        if (((Boolean) ALogQueueOptAB.LJ.getValue()).booleanValue()) {
            LIZJ.submit(new ARunnableS0S2002100_50(i, Process.myTid(), System.currentTimeMillis(), str, str2, 0));
            return;
        }
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        if (i == 6) {
                            ALog.e(str, str2);
                            return;
                        }
                        return;
                    }
                    ALog.w(str, str2);
                    return;
                }
                ALog.i(str, str2);
                return;
            }
            ALog.d(str, str2);
            return;
        }
        ALog.v(str, str2);
    }
}
