package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.gc.GCMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sysoptimizer.ArtMProtectOpt;
import com.bytedance.sysoptimizer.NativeAllocatorOptimizer;
import com.bytedance.sysoptimizer.allocatorx.HeapGCOptimizerV2;
import com.bytedance.sysoptimizer.perflock.PerfLockBooster;
import com.bytedance.sysoptimizer.perflock.TaskScheduler;
import com.ss.android.ugc.aweme.dpf.scenario.LowInteractiveAsyncInflaterClearAB;
import com.ss.android.ugc.aweme.dpf.scenario.LowInteractiveMemoryPerfAB;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jD0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1276310jD0 extends AbstractC1268480j0N implements InterfaceC1277160jEN, InterfaceC1275890jCK, InterfaceC1272120j6F {
    public final Context a;
    public volatile boolean b;
    public final C1276360jD5 c = (C1276360jD5) ABManager.getInstance().getValueSafely(true, "douyin_main_task_opt_ab", 31744, C1276360jD5.class, null);
    public final C1276390jD8 d = (C1276390jD8) ABManager.getInstance().getValueSafely(true, "douyin_important_task_slide_schedule_ab", 31744, C1276390jD8.class, null);
    public final C1276380jD7 e = (C1276380jD7) ABManager.getInstance().getValueSafely(true, "douyin_task_foreback_schedule_ab", 31744, C1276380jD7.class, null);
    public List<C1275930jCO> f = null;
    public List<C1275930jCO> g = null;
    public final C1276390jD8 h = (C1276390jD8) ABManager.getInstance().getValueSafely(true, "douyin_task_slide_schedule_ab", 31744, C1276390jD8.class, null);
    public List<C1275930jCO> i = null;
    public List<C1275930jCO> j = null;

    @Override // X.InterfaceC1268310j06
    public final String name() {
        return "AppLifecycleScenario";
    }

    @Override // X.InterfaceC1277160jEN
    public final void onMainActivityResumed() {
        if (this.a == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        C1276360jD5 c1276360jD5 = this.c;
        if (c1276360jD5 != null && c1276360jD5.LIZ && c1276360jD5.LJ && c1276360jD5.LIZLLL != -100) {
            C1276290jCy c1276290jCy = new C1276290jCy();
            c1276290jCy.LIZ = 1;
            c1276290jCy.LIZIZ = -100;
            c1276290jCy.LIZJ = this.c.LIZLLL;
            arrayList.add(new C1276280jCx(this.a, c1276290jCy));
        }
        if (!arrayList.isEmpty()) {
            LJJJI(arrayList);
        }
        LJJJIL().LJ("on_main_activity_resumed", null);
        onEvent("AppLifecycleScenario", 0, "onMainActivityResumed", null);
    }

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterForeground() {
        synchronized (C1276520jDL.LIZ()) {
        }
        ArrayList arrayList = new ArrayList();
        if (this.b) {
            int intValue = ABManager.getInstance().getIntValue(true, "douyin_app_foreground_perf_opt_ab", 31744, 0);
            if (intValue > 0) {
                C1268490j0O.LIZ.getClass();
                C1268490j0O.LIZ(intValue);
            }
            C1276340jD3 c1276340jD3 = (C1276340jD3) ABManager.getInstance().getValueSafely(true, "douyin_app_lifecycle_jit_threshold_ab", 31744, C1276340jD3.class, null);
            if (c1276340jD3 != null && c1276340jD3.LIZ) {
                float f = c1276340jD3.LIZIZ;
                float f2 = c1276340jD3.LJ;
                arrayList.add(new C1275790jCA((int) (f * f2), (int) (c1276340jD3.LIZJ * f2), (int) (c1276340jD3.LIZLLL * f2)));
            }
            List<C1275930jCO> list = this.g;
            if (list != null && !((ArrayList) list).isEmpty() && TaskScheduler.isDataPopulated()) {
                arrayList.add(new C1275940jCP(this.g));
            }
            C1276330jD2.LIZ().LIZIZ(-10086, this.a);
            LJJJIL().LJ("on_app_foreground", null);
            onEvent("AppLifecycleScenario", 0, "onAppEnterForeground", null);
        }
        if (!arrayList.isEmpty()) {
            LJJJI(arrayList);
        }
    }

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterBackGround() {
        C1276380jD7 c1276380jD7;
        int i;
        Context context;
        synchronized (C1276520jDL.LIZ()) {
        }
        final ArrayList arrayList = new ArrayList();
        C1276350jD4 c1276350jD4 = (C1276350jD4) ABManager.getInstance().getValueSafely(true, "douyin_app_background_dynamic_opt_ab", 31744, C1276350jD4.class, null);
        if (c1276350jD4 != null && c1276350jD4.LIZ) {
            if (c1276350jD4.LIZLLL) {
                arrayList.add(new C1277430jEo());
                arrayList.add(new C1893790zGw());
            }
            if (c1276350jD4.LIZJ && (context = this.a) != null) {
                arrayList.add(new C1272550j6w(context, 100, 0, 0));
            }
            if (c1276350jD4.LIZIZ) {
                C1268460j0L c1268460j0L = new C1268460j0L();
                c1268460j0L.LIZIZ(new Runnable() { // from class: X.0jDH
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        System.gc();
                    }
                });
                arrayList.add(c1268460j0L);
            }
        }
        C1276340jD3 c1276340jD3 = (C1276340jD3) ABManager.getInstance().getValueSafely(true, "douyin_app_lifecycle_jit_threshold_ab", 31744, C1276340jD3.class, null);
        if (c1276340jD3 != null && c1276340jD3.LIZ) {
            arrayList.add(new C1275790jCA(c1276340jD3.LIZIZ, c1276340jD3.LIZJ, c1276340jD3.LIZLLL));
        }
        List<C1275930jCO> list = this.f;
        if (list != null && !((ArrayList) list).isEmpty() && TaskScheduler.isDataPopulated()) {
            arrayList.add(new C1275940jCP(this.f));
        }
        C1276390jD8 c1276390jD8 = this.h;
        if ((c1276390jD8 != null && c1276390jD8.LIZ && c1276390jD8.LIZLLL) || ((c1276380jD7 = this.e) != null && c1276380jD7.LIZ && c1276380jD7.LIZLLL)) {
            C1268460j0L c1268460j0L2 = new C1268460j0L();
            c1268460j0L2.LIZIZ(new Runnable() { // from class: X.0jDB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TaskScheduler.populateDatas(this.a.a, true);
                }
            });
            arrayList.add(c1268460j0L2);
        }
        if (((Boolean) LowInteractiveAsyncInflaterClearAB.LIZ.getValue()).booleanValue()) {
            arrayList.add(new C1276440jDD(new C1276490jDI(), (C1276530jDM) LowInteractiveMemoryPerfAB.LIZIZ.getValue()));
        }
        if (!arrayList.isEmpty()) {
            if (c1276350jD4 != null && c1276350jD4.LIZ && (i = c1276350jD4.LJ) > 0) {
                C1268490j0O.LIZ.getClass();
                C1268490j0O.LIZIZ.LIZIZ().postDelayed(new Runnable() { // from class: X.0j09
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        List<AbstractC1268410j0G> list2 = arrayList;
                        InterfaceC1268310j06 scenario = this;
                        Iterator<T> it = list2.iterator();
                        while (it.hasNext()) {
                            ((AbstractC1268410j0G) it.next()).LIZ(C1268490j0O.LIZIZ);
                            C1268490j0O.LIZJ.getClass();
                            Intrinsics.checkNotNullParameter(scenario, "scenario");
                        }
                    }
                }, i);
            } else {
                LJJJI(arrayList);
            }
        }
        if (!this.b) {
            this.b = true;
        }
        C1276330jD2.LIZ().LIZIZ(-4, this.a);
        LJJJIL().LJ("on_app_background", null);
        onEvent("AppLifecycleScenario", 0, "onAppEnterBackground", null);
    }

    public C1276310jD0(Context context) {
        this.a = context;
    }

    @Override // X.InterfaceC1272120j6F
    public final void LJIJJ(Context context) {
        C1276400jD9 c1276400jD9;
        int i;
        C1276360jD5 c1276360jD5 = this.c;
        if (c1276360jD5 != null && c1276360jD5.LIZ && !c1276360jD5.LIZIZ && ((i = c1276360jD5.LIZJ) != -100 || c1276360jD5.LIZLLL != -100)) {
            TaskScheduler.scheduleImportantTask(context, 1, i, c1276360jD5.LIZLLL);
        }
        if (NativeAllocatorOptimizer.isJemallocAllocator(context) && (c1276400jD9 = (C1276400jD9) ABManager.getInstance().getValueSafely(true, "douyin_task_jemalloc_concurrency_ab", 31744, C1276400jD9.class, null)) != null && c1276400jD9.LIZ && !c1276400jD9.LIZIZ) {
            TaskScheduler.doConcurrentOptimize(context, c1276400jD9.LIZJ);
        }
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "douyin_global_perflock_async_ctl_ab", 31744, false);
        boolean booleanValue2 = ABManager.getInstance().getBooleanValue(true, "douyin_global_perflock_async_bootfinish_ctl_ab", 31744, false);
        if (booleanValue && !booleanValue2) {
            PerfLockBooster.setPerlockExecuteHandler(LegoExecutor.INSTANCE.getLegoHandler());
        }
        if (ABManager.getInstance().getIntValue(true, "douyin_gc_callback_only_start_ctl_ab", 31744, 0) == 1) {
            GCMonitor.setMonitorFlags(1);
            GCMonitor.getInstance().addListener(new C1268420j0H());
        }
        if (ABManager.getInstance().getIntValue(true, "douyin_art_memmap_setdebugname_ab", 31744, 0) == 1) {
            ArtMProtectOpt.memmapSetDebugNameOpt(context);
        }
        C1276370jD6 c1276370jD6 = (C1276370jD6) ABManager.getInstance().getValueSafely(true, "douyin_heap_adjust_gc_step_ab", 31744, C1276370jD6.class, null);
        if (c1276370jD6 != null && c1276370jD6.LIZ && !c1276370jD6.LIZIZ) {
            HeapGCOptimizerV2.optimizeOnGCStep(this.a, c1276370jD6.LIZJ, c1276370jD6.LIZLLL);
        }
        C1276330jD2.LIZ().LIZIZ(-1, this.a);
        onEvent("AppLifecycleScenario", 0, "onBackgroundTask", null);
    }

    @Override // X.InterfaceC1275890jCK
    public final void LJJIIZI(String str) {
        if (this.a == null) {
            return;
        }
        C1276520jDL c1276520jDLLIZ = C1276520jDL.LIZ();
        synchronized (c1276520jDLLIZ) {
            c1276520jDLLIZ.LIZ = false;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(Scene.SCENE_SERVICE, str);
            LJJJIL().LJ("on_common_slide_stop", linkedHashMap);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dp.sce5.AppLifecycleScenario", "onReleaseBoosterWithSceneCallback", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        ArrayList arrayList = new ArrayList();
        List<C1275930jCO> list = this.j;
        if (list != null && !((ArrayList) list).isEmpty() && TaskScheduler.isDataPopulated()) {
            arrayList.add(new C1275940jCP(this.j));
        }
        C1276390jD8 c1276390jD8 = this.d;
        if (c1276390jD8 != null && c1276390jD8.LIZ) {
            arrayList.add(new C1276280jCx(this.a, c1276390jD8.LIZJ));
        }
        C1276340jD3 c1276340jD3 = (C1276340jD3) ABManager.getInstance().getValueSafely(true, "douyin_app_slide_jit_threshold_ab", 31744, C1276340jD3.class, null);
        if (c1276340jD3 != null && c1276340jD3.LIZ) {
            arrayList.add(new C1275790jCA(c1276340jD3.LIZIZ, c1276340jD3.LIZJ, c1276340jD3.LIZLLL));
        }
        C1276460jDF c1276460jDF = (C1276460jDF) ABManager.getInstance().getValueSafely(true, "douyin_memory_state_callback_ab", 31744, C1276460jDF.class, null);
        if (c1276460jDF != null && c1276460jDF.LIZ && c1276460jDF.LIZIZ) {
            int i = C1276500jDJ.LIZ + 1;
            C1276500jDJ.LIZ = i;
            if (i % c1276460jDF.LJ == 0) {
                C1272570j6y.LIZ().LIZIZ();
                C1276500jDJ.LIZ = 0;
            }
        }
        if (!arrayList.isEmpty()) {
            LJJJI(arrayList);
        }
        C1276330jD2.LIZ().LIZIZ(-10086, this.a);
    }

    @Override // X.InterfaceC1275890jCK
    public final void LJJIJL(String str) {
        C1276520jDL c1276520jDLLIZ = C1276520jDL.LIZ();
        synchronized (c1276520jDLLIZ) {
            c1276520jDLLIZ.LIZ = true;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(Scene.SCENE_SERVICE, str);
            LJJJIL().LJ("on_common_slide_start", linkedHashMap);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dp.sce5.AppLifecycleScenario", "onBoosterWithSceneCallback", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (this.a == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        C1276340jD3 c1276340jD3 = (C1276340jD3) ABManager.getInstance().getValueSafely(true, "douyin_app_slide_jit_threshold_ab", 31744, C1276340jD3.class, null);
        if (c1276340jD3 != null && c1276340jD3.LIZ) {
            float f = c1276340jD3.LIZIZ;
            float f2 = c1276340jD3.LJ;
            arrayList.add(new C1275790jCA((int) (f * f2), (int) (c1276340jD3.LIZJ * f2), (int) (c1276340jD3.LIZLLL * f2)));
        }
        List<C1275930jCO> list = this.i;
        if (list != null && !((ArrayList) list).isEmpty() && TaskScheduler.isDataPopulated()) {
            arrayList.add(new C1275940jCP(this.i));
        }
        C1276390jD8 c1276390jD8 = this.d;
        if (c1276390jD8 != null && c1276390jD8.LIZ) {
            arrayList.add(new C1276280jCx(this.a, c1276390jD8.LIZIZ));
        }
        if (!arrayList.isEmpty()) {
            LJJJI(arrayList);
        }
        C1276330jD2.LIZ().LIZIZ(-2, this.a);
    }

    @Override // X.InterfaceC1272120j6F
    public final void LJJ(Context context) {
        C1276380jD7 c1276380jD7;
        C1276390jD8 c1276390jD8;
        C1276400jD9 c1276400jD9;
        int i;
        synchronized (C1276520jDL.LIZ()) {
        }
        LJJJIL().LJFF(Boolean.TRUE, "boot_finish");
        C1276360jD5 c1276360jD5 = this.c;
        if (c1276360jD5 != null && c1276360jD5.LIZ && c1276360jD5.LIZIZ && ((i = c1276360jD5.LIZJ) != -100 || c1276360jD5.LIZLLL != -100)) {
            TaskScheduler.scheduleImportantTask(context, 1, i, c1276360jD5.LIZLLL);
        }
        C1276390jD8 c1276390jD82 = this.h;
        if ((c1276390jD82 != null && c1276390jD82.LIZ) || (((c1276380jD7 = this.e) != null && c1276380jD7.LIZ) || ((c1276390jD8 = this.d) != null && c1276390jD8.LIZ))) {
            TaskScheduler.populateDatas(context);
            C1276390jD8 c1276390jD83 = this.h;
            if (c1276390jD83 != null && c1276390jD83.LIZ) {
                String str = c1276390jD83.LIZIZ;
                if (str != null) {
                    this.i = C1275950jCQ.LIZ(str);
                }
                String str2 = this.h.LIZJ;
                if (str2 != null) {
                    this.j = C1275950jCQ.LIZ(str2);
                }
            }
            C1276380jD7 c1276380jD72 = this.e;
            if (c1276380jD72 != null && c1276380jD72.LIZ) {
                String str3 = c1276380jD72.LIZJ;
                if (str3 != null) {
                    this.f = C1275950jCQ.LIZ(str3);
                }
                String str4 = this.e.LIZIZ;
                if (str4 != null) {
                    this.g = C1275950jCQ.LIZ(str4);
                }
            }
        }
        if (NativeAllocatorOptimizer.isJemallocAllocator(context) && (c1276400jD9 = (C1276400jD9) ABManager.getInstance().getValueSafely(true, "douyin_task_jemalloc_concurrency_ab", 31744, C1276400jD9.class, null)) != null && c1276400jD9.LIZ && c1276400jD9.LIZIZ) {
            TaskScheduler.doConcurrentOptimize(context, c1276400jD9.LIZJ);
        }
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "douyin_global_perflock_async_ctl_ab", 31744, false);
        boolean booleanValue2 = ABManager.getInstance().getBooleanValue(true, "douyin_global_perflock_async_bootfinish_ctl_ab", 31744, false);
        if (booleanValue && booleanValue2) {
            PerfLockBooster.setPerlockExecuteHandler(LegoExecutor.INSTANCE.getLegoHandler());
        }
        if (ABManager.getInstance().getIntValue(true, "douyin_gc_callback_only_start_ctl_ab", 31744, 0) == 2) {
            GCMonitor.setMonitorFlags(1);
            GCMonitor.getInstance().addListener(new C1268420j0H());
        }
        if (ABManager.getInstance().getIntValue(true, "douyin_art_memmap_setdebugname_ab", 31744, 0) == 2) {
            ArtMProtectOpt.memmapSetDebugNameOpt(context);
        }
        C1276370jD6 c1276370jD6 = (C1276370jD6) ABManager.getInstance().getValueSafely(true, "douyin_heap_adjust_gc_step_ab", 31744, C1276370jD6.class, null);
        if (c1276370jD6 != null && c1276370jD6.LIZ && c1276370jD6.LIZIZ) {
            HeapGCOptimizerV2.optimizeOnGCStep(this.a, c1276370jD6.LIZJ, c1276370jD6.LIZLLL);
        }
        C1276330jD2.LIZ().LIZIZ(-10086, this.a);
        onEvent("AppLifecycleScenario", 0, "onBootFinishTask", null);
    }
}
