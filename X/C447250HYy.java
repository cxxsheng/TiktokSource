package X;

import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.alliance.settings.AllianceLocalSetting;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.common.process.cross.CrossProcessHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.interfaze.IInstrumentationListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.proxy.ActivityTaskManagerHooker;
import com.bytedance.push.proxy.InstrumentationHooker;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HYy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C447250HYy extends AbstractC447610Ha8 implements IInstrumentationListener {
    public static volatile C447250HYy g;
    public boolean a;
    public boolean b;
    public C0HY5 c;
    public final C447260HYz d = new C447260HYz(this);
    public final C447260HYz e = new C447260HYz(this);
    public String f;

    public static C447250HYy LJ() {
        if (g == null) {
            synchronized (C447250HYy.class) {
                if (g == null) {
                    g = new C447250HYy();
                }
            }
        }
        return g;
    }

    public final boolean LIZLLL() {
        C0HY5 c0hy5 = this.c;
        if (c0hy5 != null && c0hy5.c && c0hy5.d > 0) {
            return true;
        }
        return false;
    }

    public final String LJFF() {
        return String.format("{mDepthsActivityLifeCycleModel.lastStartActivity:%s,mMonitorActivityLifeCycleModel.lastStartActivity:%s}", this.d.LIZIZ, this.e.LIZIZ);
    }

    public final synchronized void LIZJ() {
        boolean z;
        if (!this.b) {
            boolean zAddMethodInvokeProxy = InstrumentationHooker.getInstance().addMethodInvokeProxy(this);
            boolean zAddMethodInvokeProxy2 = ActivityTaskManagerHooker.getInstance().addMethodInvokeProxy(this);
            if (zAddMethodInvokeProxy && zAddMethodInvokeProxy2) {
                z = true;
            } else {
                z = false;
            }
            this.b = z;
        }
    }

    public static void LJIIIIZZ(Activity activity) {
        try {
            Field declaredField = Activity.class.getDeclaredField("mCalled");
            declaredField.setAccessible(true);
            declaredField.set(activity, Boolean.TRUE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.hoo.AllianceHookerForOptActivityLifeCycle", "setCalled", "java/lang/Throwable", ProfileManager.VERSION);
            C0HTH.LIZJ("AllianceHookerForOptActivityLifeCycle", "error when set called ", th);
        }
    }

    @Override // com.bytedance.common.push.interfaze.IInstrumentationListener
    public final boolean callActivityOnPause(Activity activity) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[callActivityOnPause]:");
        sb.append(activity);
        sb.append(" mLastStartActivity:");
        sb.append(LJFF());
        C0HTH.LIZ("AllianceHookerForOptActivityLifeCycle", StringBuilderCache.release(sb));
        if (LIZLLL()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[onPauseForActivityStartResultMonitor]:");
            sb2.append(activity);
            C0HTH.LIZ("AllianceHookerForOptActivityLifeCycle", StringBuilderCache.release(sb2));
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = jCurrentTimeMillis - this.e.LIZJ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[onPauseForActivityStartResultMonitor]lastStartActivityTimeInterval:");
            sb3.append(j);
            C0HTH.LIZ("AllianceHookerForOptActivityLifeCycle", StringBuilderCache.release(sb3));
            if (j < PageSessionHandleDelay.DEFAULT) {
                this.e.LJI = new WeakReference<>(activity);
                this.e.LJII = jCurrentTimeMillis;
                C440770HAa.LIZJ().LJ(new Runnable() { // from class: X.0HYx
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String strLIZJ;
                        if (this.a.e.LJI != null) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("[onPauseForActivityStartResultMonitor]enableDetectTopApp:");
                            sb4.append(this.a.c.i);
                            C0HTH.LIZ("AllianceHookerForOptActivityLifeCycle", StringBuilderCache.release(sb4));
                            if (this.a.c.i) {
                                strLIZJ = C446230HVa.LIZJ(C0HAY.LIZ, this.a.e.LIZLLL);
                            } else {
                                strLIZJ = null;
                            }
                            this.a.e.LIZ = strLIZJ;
                        }
                    }
                }, this.c.f);
                synchronized (this.e) {
                    if (this.e.LJFF != null) {
                        C447260HYz c447260HYz = this.e;
                        LJII(4, "host activity onPause after onResume,find after intercept page", c447260HYz.LIZLLL, c447260HYz.LIZIZ, false);
                        this.e.LJFF = null;
                    }
                }
            } else {
                C0HTH.LIZ("AllianceHookerForOptActivityLifeCycle", "[onPauseForActivityStartResultMonitor]clear mMonitorActivityLifeCycleModel because lastStartActivityTimeInterval>START_ACTIVITY_TIME_OUT");
                this.e.LIZ();
            }
        }
        if (!this.a) {
            return false;
        }
        if (!TextUtils.isEmpty(this.d.LIZIZ) && this.d.LIZIZ.startsWith("com.bytedance.push.alliance.partner.Activity")) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            C447260HYz c447260HYz2 = this.d;
            long j2 = jCurrentTimeMillis2 - c447260HYz2.LIZJ;
            if (j2 < PageSessionHandleDelay.DEFAULT) {
                c447260HYz2.LJI = new WeakReference<>(activity);
                LJIIIIZZ(activity);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("intercept onPause of ");
                sb4.append(activity);
                C0HTH.LIZ("AllianceHookerForOptActivityLifeCycle", StringBuilderCache.release(sb4));
                return true;
            }
            c447260HYz2.LJI = null;
            C0HTH.LIZ("AllianceHookerForOptActivityLifeCycle", String.format("do nothing because lastStartActivityTimeInterval>=START_ACTIVITY_TIME_OUT,lastStartActivityTimeInterval is %s,START_ACTIVITY_TIME_OUT is %s", Long.valueOf(j2), Long.valueOf(PageSessionHandleDelay.DEFAULT)));
            return false;
        }
        this.d.LJI = null;
        C0HTH.LIZ("AllianceHookerForOptActivityLifeCycle", "onPause but mLastStartActivity not is AllianceActivity,do nothing,set mDepthsActivityLifeCycleModel.lastOnPause=null");
        return false;
    }

    @Override // com.bytedance.common.push.interfaze.IInstrumentationListener
    public final boolean callActivityOnResume(Activity activity) {
        WeakReference<Activity> weakReference;
        WeakReference<Activity> weakReference2;
        if (LIZLLL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[callActivityOnResume]:");
            sb.append(activity);
            sb.append(" monitor lastStartActivity:");
            sb.append(this.d.LIZIZ);
            C0HTH.LIZ("AllianceHookerForOptActivityLifeCycle", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[onResumeForActivityStartResultMonitor]:");
            sb2.append(activity);
            sb2.append(" lastStartActivity：");
            sb2.append(this.e.LIZIZ);
            C0HTH.LIZ("AllianceHookerForOptActivityLifeCycle", StringBuilderCache.release(sb2));
            C447260HYz c447260HYz = this.e;
            new WeakReference(activity);
            c447260HYz.getClass();
            this.e.LJ = System.currentTimeMillis();
            if (!TextUtils.isEmpty(this.e.LIZIZ) && !TextUtils.equals(this.e.LIZLLL, C0HAY.LIZ.getPackageName()) && (weakReference2 = this.e.LJI) != null && weakReference2.get() == activity) {
                C447260HYz c447260HYz2 = this.e;
                if (c447260HYz2.LJII > 0) {
                    if (c447260HYz2.LIZIZ.startsWith("com.bytedance.push.alliance.partner.Activity")) {
                        C447260HYz c447260HYz3 = this.e;
                        long j = c447260HYz3.LJ - c447260HYz3.LJII;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("[onResumeForActivityStartResultMonitor]onPauseToOnResumeTimeCost:");
                        sb3.append(j);
                        C0HTH.LIZ("AllianceHookerForOptActivityLifeCycle", StringBuilderCache.release(sb3));
                        if (j >= this.c.d) {
                            C447260HYz c447260HYz4 = this.e;
                            LJI(3, j, false, "depths onPause to onResume time out", c447260HYz4.LIZLLL, c447260HYz4.LIZIZ);
                        } else {
                            synchronized (this.e) {
                                this.e.LJFF = new WeakReference<>(activity);
                            }
                            C440770HAa.LIZJ().LJ(new Runnable() { // from class: X.0HZ0
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    synchronized (this.a.e) {
                                        if (this.a.e.LJFF != null) {
                                            this.a.e.LJFF = null;
                                            C447250HYy c447250HYy = this.a;
                                            C447260HYz c447260HYz5 = c447250HYy.e;
                                            c447250HYy.LJII(0, "success", c447260HYz5.LIZLLL, c447260HYz5.LIZIZ, true);
                                        }
                                    }
                                }
                            }, this.c.d);
                        }
                    } else {
                        C447260HYz c447260HYz5 = this.e;
                        LJII(2, "use reject transparent dialog", c447260HYz5.LIZLLL, c447260HYz5.LIZIZ, false);
                    }
                }
            }
            C447260HYz c447260HYz6 = this.e;
            c447260HYz6.LJI = null;
            c447260HYz6.LJII = 0L;
            c447260HYz6.LJIIIIZZ = 0L;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("[callActivityOnResume]:");
        sb4.append(activity);
        sb4.append(" depths lastStartActivity:");
        sb4.append(this.d.LIZIZ);
        C0HTH.LIZ("AllianceHookerForOptActivityLifeCycle", StringBuilderCache.release(sb4));
        if (this.a && (weakReference = this.d.LJI) != null && weakReference.get() == activity) {
            C447260HYz c447260HYz7 = this.d;
            c447260HYz7.LJI = null;
            c447260HYz7.LIZIZ = null;
            LJIIIIZZ(activity);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("intercept onResume of ");
            sb5.append(activity);
            C0HTH.LIZ("AllianceHookerForOptActivityLifeCycle", StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("start depths activity success:");
            sb6.append(activity);
            C0HTH.LIZ("AllianceHookerForOptActivityLifeCycle", StringBuilderCache.release(sb6));
            return true;
        }
        return false;
    }

    @Override // com.bytedance.common.push.interfaze.IInstrumentationListener
    public final boolean callActivityOnStop(Activity activity) {
        WeakReference<Activity> weakReference;
        WeakReference<Activity> weakReference2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[callActivityOnStop]:");
        sb.append(activity);
        sb.append(" mLastStartActivity:");
        sb.append(LJFF());
        C0HTH.LIZ("AllianceHookerForOptActivityLifeCycle", StringBuilderCache.release(sb));
        if (LIZLLL()) {
            C447260HYz c447260HYz = this.e;
            new WeakReference(activity);
            c447260HYz.getClass();
            this.e.LJIIIIZZ = System.currentTimeMillis();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[onStopForActivityStartResultMonitor]:");
            sb2.append(activity);
            sb2.append(" lastStartActivity：");
            sb2.append(this.e.LIZIZ);
            C0HTH.LIZ("AllianceHookerForOptActivityLifeCycle", StringBuilderCache.release(sb2));
            C447260HYz c447260HYz2 = this.e;
            if (c447260HYz2.LIZIZ != null && !TextUtils.equals(c447260HYz2.LIZLLL, C0HAY.LIZ.getPackageName()) && (weakReference2 = this.e.LJI) != null && weakReference2.get() == activity) {
                if (this.e.LIZIZ.startsWith("com.bytedance.push.alliance.partner.Activity")) {
                    C447260HYz c447260HYz3 = this.e;
                    LJII(4, "host activity onStop after onPause,find after intercept page", c447260HYz3.LIZLLL, c447260HYz3.LIZIZ, false);
                } else {
                    C447260HYz c447260HYz4 = this.e;
                    long j = c447260HYz4.LJIIIIZZ - c447260HYz4.LJII;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("[onStopForActivityStartResultMonitor]onPauseToOnStopTimeCost:");
                    sb3.append(j);
                    C0HTH.LIZ("AllianceHookerForOptActivityLifeCycle", StringBuilderCache.release(sb3));
                    if (j >= this.c.d) {
                        C447260HYz c447260HYz5 = this.e;
                        LJI(1, j, false, "user agree transparent dialog", c447260HYz5.LIZLLL, c447260HYz5.LIZIZ);
                    } else {
                        C447260HYz c447260HYz6 = this.e;
                        LJII(0, "success", c447260HYz6.LIZLLL, c447260HYz6.LIZIZ, true);
                    }
                }
            }
            C447260HYz c447260HYz7 = this.e;
            c447260HYz7.LJI = null;
            c447260HYz7.LJII = 0L;
        }
        if (this.a && (weakReference = this.d.LJI) != null && weakReference.get() == activity) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("compensation onPause of ");
            sb4.append(activity);
            C0HTH.LIZ("AllianceHookerForOptActivityLifeCycle", StringBuilderCache.release(sb4));
            this.d.LIZIZ = null;
            InstrumentationHooker.getInstance().compensationOnPause(activity);
            this.d.LJI = null;
            return false;
        }
        return false;
    }

    @Override // X.AbstractC447610Ha8
    public final void LIZ(Method method, Object[] objArr, Object obj) {
        if (TextUtils.equals("startActivity", method.getName())) {
            C0HTH.LIZ("AllianceHookerForOptActivityLifeCycle", "[afterMethodInvoke]start activity result:" + obj);
            try {
                int iIntValue = ((Integer) obj).intValue();
                if (-100 <= iIntValue && iIntValue <= -1) {
                    C0HTH.LIZ("AllianceHookerForOptActivityLifeCycle", "[afterMethodInvoke]start activity error");
                    this.e.LIZIZ(objArr);
                    this.d.LIZIZ(objArr);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.all.hoo.AllianceHookerForOptActivityLifeCycle", "afterMethodInvoke", "java/lang/Throwable", ProfileManager.VERSION);
                C0HTH.LIZJ("AllianceHookerForOptActivityLifeCycle", "[afterMethodInvoke]exception ", th);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    @Override // X.AbstractC447610Ha8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C447650HaC LIZIZ(java.lang.Object r10, java.lang.reflect.Method r11, java.lang.Object[] r12) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C447250HYy.LIZIZ(java.lang.Object, java.lang.reflect.Method, java.lang.Object[]):X.0HaC");
    }

    public final void LJII(int i, String str, String str2, String str3, boolean z) {
        LJI(i, -1L, z, str, str2, str3);
    }

    public final void LJI(final int i, final long j, final boolean z, final String str, final String str2, final String str3) {
        final boolean z2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onStartActivityResult]targetPkg:");
        sb.append(str2);
        sb.append(" targetActivity:");
        sb.append(str3);
        sb.append(" result:");
        sb.append(z);
        sb.append(" resultCode:");
        sb.append(i);
        sb.append(" resultMsg:");
        sb.append(str);
        sb.append(" lifeCycleTimeCost:");
        sb.append(j);
        C0HTH.LIZ("AllianceHookerForOptActivityLifeCycle", StringBuilderCache.release(sb));
        final String str4 = this.f;
        C447260HYz c447260HYz = this.e;
        c447260HYz.LIZIZ = null;
        c447260HYz.LJIIIIZZ = 0L;
        final String str5 = c447260HYz.LIZ;
        c447260HYz.LIZ = null;
        this.f = null;
        if (TextUtils.isEmpty(str5) && this.c.i) {
            z2 = true;
        } else {
            z2 = false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[onStartActivityResult]enableDetectTopApp:");
        sb2.append(this.c.i);
        sb2.append(" lastTopAppWhenOnPause:");
        sb2.append(str5);
        sb2.append(" needDetectCurTopApp:");
        sb2.append(z2);
        C0HTH.LIZ("AllianceHookerForOptActivityLifeCycle", StringBuilderCache.release(sb2));
        C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HXB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String str6;
                String str7;
                int i2 = i;
                if (i2 == 1 || i2 == 2 || i2 == 3) {
                    AllianceLocalSetting allianceLocalSettingLIZJ = ((C0HWM) C443700HLh.LIZ.LJIIJJI()).LIZJ(C0HAY.LIZ);
                    C0HXY c0hxyLLFFF = allianceLocalSettingLIZJ.LLFFF();
                    JSONObject jSONObjectLJJ = c0hxyLLFFF.LJJ();
                    c0hxyLLFFF.a = 1;
                    ((HashMap) c0hxyLLFFF.b).put(str2, 1);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("[onStartActivityResult]update activityJumpDialogStatus from ");
                    sb3.append(jSONObjectLJJ);
                    sb3.append(" to ");
                    sb3.append(c0hxyLLFFF.LJJ());
                    C0HTH.LIZ("AllianceHookerForOptActivityLifeCycle", StringBuilderCache.release(sb3));
                    allianceLocalSettingLIZJ.LLI(c0hxyLLFFF);
                }
                String strLIZJ = str5;
                C0HTH.LIZ("AllianceHookerForOptActivityLifeCycle", "[onStartActivityResult]needDetectCurTopApp:" + z2 + " curTopApp:" + strLIZJ);
                if (z2) {
                    strLIZJ = C446230HVa.LIZJ(C0HAY.LIZ, str2);
                }
                if (str3.startsWith("com.bytedance.push.alliance.partner.Activity") && !TextUtils.isEmpty(str4)) {
                    if (C0HXA.f == null) {
                        synchronized (C0HXA.class) {
                            if (C0HXA.f == null) {
                                C0HXA.f = new C0HXA();
                            }
                        }
                    }
                    C0HXA c0hxa = C0HXA.f;
                    String str8 = str4;
                    boolean z3 = z;
                    c0hxa.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(str8);
                    if (z3) {
                        str6 = ProfileManager.VERSION;
                    } else {
                        str6 = "0";
                    }
                    arrayList.add(str6);
                    if (z3) {
                        str7 = "success_on_main_process";
                    } else {
                        str7 = "failed_because_host_activity_lifecycle_is_invalid";
                    }
                    arrayList.add(str7);
                    CrossProcessHelper.getInstance().callMethod(PushServiceManager.get().getPushExternalService().getWorkerProcess(c0hxa.a), "startActivityCallback", arrayList);
                }
                PushServiceManager.get().getPushExternalService().getPushSdkMonitorService().onActivityStartResult(z, i, str2, str, str3, j, strLIZJ);
            }
        });
    }
}
