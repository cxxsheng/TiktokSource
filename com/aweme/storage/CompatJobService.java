package com.aweme.storage;

import Y.ACallableS397S0100000_10;
import Y.AContinuationS299S0200000_10;
import Y.AContinuationS662S0100000_10;
import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import bolts.Task;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;

/* loaded from: classes3.dex */
public class CompatJobService extends android.app.job.JobService {
    public static volatile boolean a;

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return false;
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    public static void LIZ(Context context) {
        if (a) {
            return;
        }
        a = true;
        JobInfo.Builder builder = new JobInfo.Builder(1193041, new ComponentName(context, (Class<?>) CompatJobService.class));
        builder.setMinimumLatency(0L);
        builder.setOverrideDeadline(PageSessionHandleDelay.DEFAULT);
        builder.setRequiresCharging(true);
        ((JobScheduler) context.getSystemService("jobscheduler")).schedule(builder.build());
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        Task.call(new ACallableS397S0100000_10(this, 5), ThreadPoolHelper.getIOExecutor()).onSuccess(new AContinuationS662S0100000_10(this, 2), Task.UI_THREAD_EXECUTOR).continueWithTask(new AContinuationS299S0200000_10(this, jobParameters, 0));
        return true;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return 2;
    }
}
