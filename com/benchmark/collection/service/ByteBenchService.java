package com.benchmark.collection.service;

import X.BinderC2267941Dj3;
import X.C2268001Dj9;
import X.InterfaceC2267141Dhl;
import X.InterfaceC2267171Dho;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.keva.KevaBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import java.io.File;

/* loaded from: classes46.dex */
public class ByteBenchService extends Service {
    public ByteBenchProcessInterface mByteBenchProcess;
    public InterfaceC2267171Dho mCallback;
    public String mRuntimeLibLoadingPath;
    public volatile STATUS mStatus = STATUS.INVALID;
    public String mInternalFile = "";
    public String mExternalFile = "";
    public final InterfaceC2267141Dhl ibtcManager = new BinderC2267941Dj3(this);

    public enum STATUS {
        INVALID,
        INIT,
        START,
        STOP,
        DESTROY
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_benchmark_collection_service_ByteBenchService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_benchmark_collection_service_ByteBenchService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    public int com_benchmark_collection_service_ByteBenchService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_benchmark_collection_service_ByteBenchService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    @Override // android.app.Service
    public void onCreate() {
        KevaBuilder.getInstance().setContext(getApplicationContext());
        Keva.forceInit();
        C2268001Dj9.LJIJI.LIZ = getApplicationContext();
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.mStatus = STATUS.DESTROY;
        ByteBenchProcessInterface byteBenchProcessInterface = this.mByteBenchProcess;
        if (byteBenchProcessInterface != null) {
            byteBenchProcessInterface.destroy();
            this.mByteBenchProcess = null;
        }
        C2268001Dj9.LJIJI.LIZ = null;
        this.mStatus = STATUS.INVALID;
        super.onDestroy();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        this.mStatus = STATUS.INVALID;
        this.mInternalFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(this).getPath();
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(this);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir != null) {
            this.mExternalFile = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getPath();
        }
        this.mRuntimeLibLoadingPath = getApplicationInfo().nativeLibraryDir;
        C2268001Dj9.LJIJI.LJIILL = intent.getByteExtra("Loglevel", (byte) 3);
        return this.ibtcManager.asBinder();
    }

    public static void com_benchmark_collection_service_ByteBenchService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(ByteBenchService byteBenchService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        byteBenchService.com_benchmark_collection_service_ByteBenchService__attachBaseContext$___twin___(context);
    }

    public static int com_benchmark_collection_service_ByteBenchService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(ByteBenchService byteBenchService, Intent intent, int i, int i2) {
        int iCom_benchmark_collection_service_ByteBenchService__onStartCommand$___twin___ = byteBenchService.com_benchmark_collection_service_ByteBenchService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(byteBenchService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(byteBenchService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(byteBenchService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_benchmark_collection_service_ByteBenchService__onStartCommand$___twin___;
    }
}
