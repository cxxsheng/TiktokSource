package com.alibaba.a.a;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;

/* loaded from: classes3.dex */
public class c extends Service {
    public d a;

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_alibaba_a_a_c_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_alibaba_a_a_c__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    public int com_alibaba_a_a_c__onStartCommand$___twin___(Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        if (this.a == null) {
            this.a = new e(getApplication());
        }
        return (IBinder) this.a;
    }

    @Override // android.app.Service
    public void onDestroy() {
        d dVar = this.a;
        if (dVar != null) {
            try {
                dVar.b();
            } catch (RemoteException unused) {
            }
        }
        super.onDestroy();
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onLowMemory() {
        d dVar = this.a;
        if (dVar != null) {
            try {
                dVar.b();
            } catch (RemoteException unused) {
            }
        }
        super.onLowMemory();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        return com_alibaba_a_a_c_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    public static void com_alibaba_a_a_c_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(c cVar, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        cVar.com_alibaba_a_a_c__attachBaseContext$___twin___(context);
    }

    public static int com_alibaba_a_a_c_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(c cVar, Intent intent, int i, int i2) {
        int iCom_alibaba_a_a_c__onStartCommand$___twin___ = cVar.com_alibaba_a_a_c__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(cVar.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(cVar.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(cVar.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_alibaba_a_a_c__onStartCommand$___twin___;
    }
}
