package androidx.core.app;

import X.C1CHA;
import X.C1CHB;
import X.C1CHC;
import X.C1CHE;
import X.C1CHF;
import android.app.Service;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.app.job.JobWorkItem;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadAsyncTask;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes43.dex */
public abstract class JobIntentService extends Service {
    public static final Object f = new Object();
    public static final HashMap<ComponentName, C1CHA> g = new HashMap<>();
    public C1CHC a;
    public C1CHA b;
    public C1CHB c;
    public boolean d;
    public final ArrayList<C1CHE> e;

    public abstract void LJ(Intent intent);

    public JobIntentService() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.e = null;
        } else {
            this.e = new ArrayList<>();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        ArrayList<C1CHE> arrayList = this.e;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.d = true;
                this.b.LIZJ();
            }
        }
    }

    public C1CHF LIZ() {
        C1CHC c1chc = this.a;
        if (c1chc != null) {
            return c1chc.LIZ();
        }
        synchronized (this.e) {
            if (this.e.size() > 0) {
                return this.e.remove(0);
            }
            return null;
        }
    }

    public final void LJFF() {
        ArrayList<C1CHE> arrayList = this.e;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.c = null;
                ArrayList<C1CHE> arrayList2 = this.e;
                if (arrayList2 != null && arrayList2.size() > 0) {
                    LIZJ(false);
                } else if (!this.d) {
                    this.b.LIZJ();
                }
            }
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 26) {
            this.a = new C1CHC(this);
            this.b = null;
        } else {
            this.a = null;
            this.b = LIZLLL(this, new ComponentName(this, getClass()), false, 0);
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        C1CHC c1chc = this.a;
        if (c1chc != null) {
            return c1chc.getBinder();
        }
        return null;
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1CHB] */
    public final void LIZJ(boolean z) {
        if (this.c == null) {
            this.c = new PthreadAsyncTask<Void, Void, Void>() { // from class: X.1CHB
                @Override // android.os.AsyncTask
                public final void onCancelled(Object obj) {
                    this.h.LJFF();
                }

                @Override // android.os.AsyncTask
                public final void onPostExecute(Object obj) {
                    this.h.LJFF();
                }

                @Override // android.os.AsyncTask
                public final Object doInBackground(Object[] objArr) {
                    try {
                        System.out.println("JobServiceContextLancet, doInBackground");
                        while (true) {
                            C1CHF c1chfLIZ = this.h.LIZ();
                            if (c1chfLIZ != null) {
                                this.h.LJ(c1chfLIZ.getIntent());
                                c1chfLIZ.complete();
                            } else {
                                return null;
                            }
                        }
                    } catch (Throwable th) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        return null;
                    }
                }
            };
            C1CHA c1cha = this.b;
            if (c1cha != null && z) {
                c1cha.LIZLLL();
            }
            AsyncTaskHook.executeOnExecutor(this.c, AsyncTaskHook.delegateExecutor(AsyncTask.THREAD_POOL_EXECUTOR), new Void[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.Service
    public int onStartCommand(final Intent intent, int i, final int i2) {
        int i3;
        if (this.e != null) {
            this.b.LJ();
            synchronized (this.e) {
                ArrayList<C1CHE> arrayList = this.e;
                if (intent == null) {
                    intent = new Intent();
                }
                arrayList.add(new C1CHF(intent, i2) { // from class: X.1CHE
                    public final Intent LIZ;
                    public final int LIZIZ;

                    @Override // X.C1CHF
                    public final Intent getIntent() {
                        return this.LIZ;
                    }

                    @Override // X.C1CHF
                    public final void complete() {
                        this.LIZJ.stopSelf(this.LIZIZ);
                    }

                    {
                        this.LIZ = intent;
                        this.LIZIZ = i2;
                    }
                });
                LIZJ(true);
            }
            i3 = 3;
        } else {
            i3 = 2;
        }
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
        return i3;
    }

    public static void LIZIZ(Context context, Class<?> cls, int i, Intent intent) {
        ComponentName componentName = new ComponentName(context, cls);
        synchronized (f) {
            C1CHA c1chaLIZLLL = LIZLLL(context, componentName, true, i);
            c1chaLIZLLL.LIZIZ(i);
            c1chaLIZLLL.LIZ(intent);
        }
    }

    public static C1CHA LIZLLL(final Context context, final ComponentName componentName, boolean z, final int i) {
        HashMap<ComponentName, C1CHA> map = g;
        C1CHA c1cha = map.get(componentName);
        if (c1cha == null) {
            if (Build.VERSION.SDK_INT >= 26) {
                if (z) {
                    c1cha = new C1CHA(context, componentName, i) { // from class: X.1CH9
                        public final JobInfo LIZLLL;
                        public final JobScheduler LJ;

                        @Override // X.C1CHA
                        public final void LIZ(Intent intent) {
                            this.LJ.enqueue(this.LIZLLL, new JobWorkItem(intent));
                        }

                        {
                            super(componentName);
                            LIZIZ(i);
                            this.LIZLLL = new JobInfo.Builder(i, componentName).setOverrideDeadline(0L).build();
                            this.LJ = (JobScheduler) context.getApplicationContext().getSystemService("jobscheduler");
                        }
                    };
                } else {
                    throw new IllegalArgumentException("Can't be here without a job id");
                }
            } else {
                c1cha = new C1CHA(context, componentName) { // from class: X.1CHG
                    public final Context LIZLLL;
                    public final PowerManager.WakeLock LJ;
                    public final PowerManager.WakeLock LJFF;
                    public boolean LJI;
                    public boolean LJII;

                    @Override // X.C1CHA
                    public final void LJ() {
                        synchronized (this) {
                            this.LJI = false;
                        }
                    }

                    @Override // X.C1CHA
                    public final void LIZJ() {
                        synchronized (this) {
                            if (this.LJII) {
                                if (this.LJI) {
                                    this.LJ.acquire(60000L);
                                }
                                this.LJII = false;
                                this.LJFF.release();
                            }
                        }
                    }

                    @Override // X.C1CHA
                    public final void LIZLLL() {
                        synchronized (this) {
                            if (!this.LJII) {
                                this.LJII = true;
                                this.LJFF.acquire(600000L);
                                this.LJ.release();
                            }
                        }
                    }

                    @Override // X.C1CHA
                    public final void LIZ(Intent intent) {
                        Intent intent2 = new Intent(intent);
                        intent2.setComponent(this.LIZ);
                        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(this.LIZLLL, intent2) != null) {
                            synchronized (this) {
                                if (!this.LJI) {
                                    this.LJI = true;
                                    if (!this.LJII) {
                                        this.LJ.acquire(60000L);
                                    }
                                }
                            }
                        }
                    }

                    {
                        super(componentName);
                        this.LIZLLL = context.getApplicationContext();
                        PowerManager powerManager = (PowerManager) context.getSystemService("power");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(componentName.getClassName());
                        sb.append(":launch");
                        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, StringBuilderCache.release(sb));
                        this.LJ = wakeLockNewWakeLock;
                        wakeLockNewWakeLock.setReferenceCounted(false);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(componentName.getClassName());
                        sb2.append(":run");
                        PowerManager.WakeLock wakeLockNewWakeLock2 = powerManager.newWakeLock(1, StringBuilderCache.release(sb2));
                        this.LJFF = wakeLockNewWakeLock2;
                        wakeLockNewWakeLock2.setReferenceCounted(false);
                    }
                };
            }
            map.put(componentName, c1cha);
        }
        return c1cha;
    }
}
