package Y;

import X.AbstractC463020Hyz;
import X.C0H2S;
import X.C0H7V;
import X.C1BFM;
import X.C463080Hz5;
import X.InterfaceC2206161BFz;
import android.app.Activity;
import android.app.job.JobParameters;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.PersistableBundle;
import android.os.Process;
import android.widget.ImageView;
import androidx.core.app.NotificationCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.hamlet.UnityLogAgent;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.user.engagement.widget.add.ability.SysDialogAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.PrefetchJobExperiment;
import com.ss.android.ugc.aweme.jobscheduler.PrefetchService;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public class ARunnableS149S0200000_10 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void run$1(ARunnableS149S0200000_10 aRunnableS149S0200000_10) {
        UnityLogAgent.lambda$logAgentMerge$0((int[]) aRunnableS149S0200000_10.l0, (String[]) aRunnableS149S0200000_10.l1);
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException, PackageManager.NameNotFoundException, SecurityException, IllegalArgumentException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$9(ARunnableS149S0200000_10 aRunnableS149S0200000_10) {
        ((ImageView) aRunnableS149S0200000_10.l0).setImageBitmap((Bitmap) aRunnableS149S0200000_10.l1);
    }

    public static final void run$0(ARunnableS149S0200000_10 aRunnableS149S0200000_10) {
        Activity activity = (Activity) aRunnableS149S0200000_10.l0;
        Intent intent = (Intent) aRunnableS149S0200000_10.l1;
        Intrinsics.checkNotNullParameter(activity, "$activity");
        Intrinsics.checkNotNullParameter(intent, "$intent");
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 1);
    }

    public static final void run$2(ARunnableS149S0200000_10 aRunnableS149S0200000_10) {
        AbstractC463020Hyz this$0 = (AbstractC463020Hyz) aRunnableS149S0200000_10.l0;
        ComponentName widgetComponent = (ComponentName) aRunnableS149S0200000_10.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(widgetComponent, "$widgetComponent");
        this$0.LIZIZ(widgetComponent, true);
    }

    public static final void run$5(ARunnableS149S0200000_10 aRunnableS149S0200000_10) {
        C0H7V this$0 = (C0H7V) aRunnableS149S0200000_10.l0;
        Activity activity = (Activity) aRunnableS149S0200000_10.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(activity, "$activity");
        List<InterfaceC2206161BFz> list = C1BFM.LIZ;
        this$0.getClass();
        C1BFM.LIZJ(C0H7V.LIZ(activity));
    }

    public static final void run$6(ARunnableS149S0200000_10 aRunnableS149S0200000_10) {
        C0H7V this$0 = (C0H7V) aRunnableS149S0200000_10.l0;
        Activity activity = (Activity) aRunnableS149S0200000_10.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(activity, "$activity");
        List<InterfaceC2206161BFz> list = C1BFM.LIZ;
        this$0.getClass();
        C1BFM.LIZJ(C0H7V.LIZ(activity));
    }

    public static final void run$10(ARunnableS149S0200000_10 aRunnableS149S0200000_10) throws SecurityException, IllegalArgumentException {
        C0H2S c0h2s = (C0H2S) aRunnableS149S0200000_10.l0;
        Runnable runnable = (Runnable) aRunnableS149S0200000_10.l1;
        c0h2s.getClass();
        Process.setThreadPriority(10);
        try {
            runnable.run();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.asy19.net56", "lam26thr6", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static final void run$8(ARunnableS149S0200000_10 aRunnableS149S0200000_10) throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        Drawable drawable;
        Bitmap bitmap;
        Context context = (Context) aRunnableS149S0200000_10.l0;
        NotificationCompat.Builder builder = (NotificationCompat.Builder) aRunnableS149S0200000_10.l1;
        try {
            drawable = context.getPackageManager().getApplicationIcon(context.getPackageName());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.awe.t.awe8", "lam11not2fpusmsg1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            drawable = context.getResources().getDrawable(R.drawable.icon);
        }
        if (drawable instanceof BitmapDrawable) {
            bitmap = ((BitmapDrawable) drawable).getBitmap();
        } else {
            bitmap = null;
        }
        builder.setLargeIcon(bitmap);
    }

    public static final void run$3(ARunnableS149S0200000_10 aRunnableS149S0200000_10) {
        SysDialogAbility this$0 = (SysDialogAbility) aRunnableS149S0200000_10.l0;
        ComponentName widgetComponent = (ComponentName) aRunnableS149S0200000_10.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(widgetComponent, "$widgetComponent");
        String str = this$0.f8145m;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[requestAddWidget]after requestPinAppWidget ");
        sb.append(this$0.a.LIZJ());
        sb.append(" mill,cur sysDialogStatus is ");
        sb.append(this$0.n);
        C463080Hz5.LIZ(str, StringBuilderCache.release(sb));
        if (this$0.n == SysDialogAbility.SysDialogStatus.WAIT_FOR_SHOW) {
            this$0.LIZ(widgetComponent, 4, "sys dialog show timeout", true);
        }
    }

    public static final void run$7(ARunnableS149S0200000_10 aRunnableS149S0200000_10) {
        PrefetchService prefetchService = (PrefetchService) aRunnableS149S0200000_10.l0;
        JobParameters jobParameters = (JobParameters) aRunnableS149S0200000_10.l1;
        prefetchService.getClass();
        PersistableBundle extras = jobParameters.getExtras();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("app_launch_time", extras.getString("appLaunchTime"));
        eventMapBuilderNewBuilder.appendParam("schedule_time", extras.getString("scheduleTime"));
        eventMapBuilderNewBuilder.appendParam("schedule_process_id", extras.getInt("scheduleProcessID"));
        eventMapBuilderNewBuilder.appendParam("start_job_time", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA).format(new Date(System.currentTimeMillis())));
        eventMapBuilderNewBuilder.appendParam("start_job_process_id", Process.myPid());
        eventMapBuilderNewBuilder.appendParam("exp_value", PrefetchJobExperiment.LIZ());
        eventMapBuilderNewBuilder.appendParam("sdk", Build.VERSION.SDK_INT);
        if (extras.getInt("scheduleProcessID") != Process.myPid()) {
            eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_EXTRA, "diff_pid");
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("prf_app_prefetch_job", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.jobscheduler.PrefetchService", "com.ss.android.ugc.aweme.jobscheduler.PrefetchService", "lambda$onStartJob$0", "(Landroid/app/job/JobParameters;)V", "0");
        Keva.getRepo("prefetch_job_repo").storeBoolean("prefetch_job_scheduled_key", false);
        Keva.getRepo("prefetch_job_repo").storeLong("prefetch_job_schedule_time_key", 0L);
        prefetchService.jobFinished(jobParameters, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void run$4(Y.ARunnableS149S0200000_10 r15) {
        /*
            Method dump skipped, instructions count: 735
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ARunnableS149S0200000_10.run$4(Y.ARunnableS149S0200000_10):void");
    }

    public ARunnableS149S0200000_10(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
