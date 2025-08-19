package X;

import Y.AContinuationS685S0100000_40;
import Y.ARunnableS155S0000000_27;
import Y.ARunnableS160S0200000_27;
import android.os.Process;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.nita.Nita;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.perflock.PerfLockBooster;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.lego.business.execution.PageExecutionType;
import com.ss.android.ugc.aweme.lego.condition.BlockDegradeCondition;
import com.ss.android.ugc.aweme.lego.condition.ConditionGroup;
import com.ss.android.ugc.aweme.lego.condition.DynamicConditionHelper;
import com.ss.android.ugc.aweme.legoImp.task.block.collect.CollectorMemoryInfoAB;
import com.ss.android.ugc.aweme.legoImp.task.block.strategy.StrategyAppTrimAB;
import com.ss.android.ugc.aweme.legoImp.task.block.strategy.StrategyBandwidthAB;
import com.ss.android.ugc.aweme.legoImp.task.block.strategy.StrategyBoostAB;
import com.ss.android.ugc.aweme.legoImp.task.block.strategy.StrategyBootRescheduleAB;
import com.ss.android.ugc.aweme.legoImp.task.block.strategy.StrategyBootScheduleAB;
import com.ss.android.ugc.aweme.legoImp.task.block.strategy.StrategyLockTPriAB;
import com.ss.android.ugc.aweme.legoImp.task.block.strategy.StrategyMemoryAB;
import com.ss.android.ugc.aweme.legoImp.task.block.strategy.StrategyMemorySB2AB;
import com.ss.android.ugc.aweme.legoImp.task.block.strategy.StrategyNitaAB;
import com.ss.android.ugc.aweme.legoImp.task.block.strategy.StrategyTPriorityAB;
import com.ss.android.ugc.aweme.legoImp.task.block.strategy.StrategyTPriorityBootAB;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.random.Random;

/* renamed from: X.1G3o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2330331G3o {
    public final List<AbstractC1262030ipy> LIZ;

    public C2330331G3o() {
        ArrayList arrayList = new ArrayList();
        this.LIZ = arrayList;
        if (((C1262000ipv) StrategyBootRescheduleAB.LIZIZ.getValue()).LIZJ()) {
            arrayList.add(new AbstractC1262030ipy() { // from class: X.0ips
                public final long LIZIZ;
                public final float LIZJ;
                public final long LIZLLL;

                {
                    Lazy lazy = StrategyBootRescheduleAB.LIZIZ;
                    this.LIZIZ = ((C1262000ipv) lazy.getValue()).LIZ() * 60000;
                    this.LIZJ = ((C1262000ipv) lazy.getValue()).LIZIZ();
                    this.LIZLLL = ((C1262000ipv) lazy.getValue()).LIZLLL() * 1000;
                }

                @Override // X.AbstractC1262030ipy
                public final void LIZ(C1263970it6 c1263970it6) {
                    if (c1263970it6.LJI < this.LIZJ) {
                        return;
                    }
                    if (c1263970it6.LIZJ - C997103oM.LIZ.LJIIIIZZ > this.LIZIZ) {
                        this.LIZ = false;
                        return;
                    }
                    if (c1263970it6.LIZ != 2) {
                        return;
                    }
                    this.LIZ = false;
                    DynamicConditionHelper.INSTANCE.updateCode(ConditionGroup.BLOCK_CONDITIONS, 103);
                    BlockDegradeCondition.INSTANCE.reschedule();
                    c1263970it6.LIZ(4);
                    LegoExecutor.INSTANCE.getLegoHandler().postDelayed(new ARunnableS155S0000000_27(74), this.LIZLLL);
                }
            });
        }
        if (((C1262020ipx) StrategyBootScheduleAB.LIZIZ.getValue()).LIZJ()) {
            arrayList.add(new AbstractC1262030ipy() { // from class: X.0ipt
                public final long LIZIZ;
                public final float LIZJ;

                {
                    Lazy lazy = StrategyBootScheduleAB.LIZIZ;
                    this.LIZIZ = ((C1262020ipx) lazy.getValue()).LIZ() * 60000;
                    this.LIZJ = ((C1262020ipx) lazy.getValue()).LIZIZ();
                }

                @Override // X.AbstractC1262030ipy
                public final void LIZ(C1263970it6 c1263970it6) {
                    if (c1263970it6.LJI < this.LIZJ) {
                        return;
                    }
                    if (c1263970it6.LIZJ - C997103oM.LIZ.LJIIIIZZ > this.LIZIZ) {
                        this.LIZ = false;
                        return;
                    }
                    if (c1263970it6.LIZ != 2) {
                        return;
                    }
                    this.LIZ = false;
                    Lego lego = Lego.INSTANCE;
                    lego.toggleExecutionLevel(PageExecutionType.BLOCK_RELIEF_BOOT_LOW, 1);
                    lego.toggleExecutionLevel(PageExecutionType.BLOCK_RELIEF_BOOT_DEFAULT, 1);
                    lego.toggleExecutionLevel(PageExecutionType.BLOCK_RELIEF_BOOT_HIGH_0, 1);
                    lego.toggleExecutionLevel(PageExecutionType.BLOCK_RELIEF_BOOT_HIGH_1, 1);
                    c1263970it6.LIZ(8);
                }
            });
        }
        if (((C2330381G3t) StrategyBoostAB.LIZIZ.getValue()).LIZIZ()) {
            arrayList.add(new AbstractC1262030ipy() { // from class: X.1G3u
                public final long LIZIZ;
                public final float LIZJ;
                public final int LIZLLL;
                public long LJ;

                {
                    Lazy lazy = StrategyBoostAB.LIZIZ;
                    this.LIZIZ = ((C2330381G3t) lazy.getValue()).LIZJ() * 1000;
                    this.LIZJ = ((C2330381G3t) lazy.getValue()).LIZ();
                    this.LIZLLL = ((C2330381G3t) lazy.getValue()).LIZLLL();
                }

                @Override // X.AbstractC1262030ipy
                public final void LIZ(C1263970it6 c1263970it6) {
                    C1ECV c1ecv;
                    if (c1263970it6.LJI >= this.LIZJ && c1263970it6.LIZJ - this.LJ >= this.LIZIZ && (c1ecv = (C1ECV) ABManager.getInstance().getValueSafely(true, "douyin_framework_perflock_control_ab", 31744, C1ECV.class, null)) != null) {
                        this.LJ = c1263970it6.LIZJ;
                        PerfLockBooster.boostByFrameworkPerfLock(null, c1ecv.LIZIZ, c1ecv.LIZJ, this.LIZLLL);
                        c1263970it6.LIZ(1);
                    }
                }
            });
        }
        if (((C1F9D) StrategyNitaAB.LIZIZ.getValue()).LIZIZ()) {
            arrayList.add(new C1F9C());
        }
        if (((C2330321G3n) StrategyTPriorityAB.LIZIZ.getValue()).LIZIZ()) {
            arrayList.add(new AbstractC1262030ipy() { // from class: X.1G3m
                public final long LIZIZ;
                public final float LIZJ;
                public final int LIZLLL;

                {
                    Lazy lazy = StrategyTPriorityAB.LIZIZ;
                    this.LIZIZ = ((C2330321G3n) lazy.getValue()).LIZJ() * 1000;
                    this.LIZJ = ((C2330321G3n) lazy.getValue()).LIZ();
                    this.LIZLLL = ((Number) StrategyTPriorityBootAB.LIZ.getValue()).intValue();
                }

                @Override // X.AbstractC1262030ipy
                public final void LIZ(C1263970it6 c1263970it6) {
                    int i = c1263970it6.LIZ;
                    if (i == 2) {
                        if ((this.LIZLLL & 2) != 2) {
                            return;
                        }
                    } else if (i != 1 || (this.LIZLLL & 1) != 1) {
                        return;
                    }
                    if (c1263970it6.LJI < this.LIZJ || c1263970it6.LIZJ - 0 < this.LIZIZ) {
                        return;
                    }
                    try {
                        int iMyPid = Process.myPid();
                        if (-20 < Process.getThreadPriority(iMyPid)) {
                            Process.setThreadPriority(iMyPid, -20);
                            c1263970it6.LIZ(16);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.blo.che1.str.TPriorityStrategy", "maithopt", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
            });
        }
        if (((C2321361Fn1) StrategyLockTPriAB.LIZIZ.getValue()).LIZIZ()) {
            arrayList.add(new C2321351Fn0());
        }
        if (((C2330371G3s) StrategyMemoryAB.LIZIZ.getValue()).LIZ()) {
            arrayList.add(new AbstractC1262030ipy() { // from class: X.1G3q
                public final long LIZIZ;
                public final float LIZJ;
                public long LIZLLL;

                {
                    Lazy lazy = StrategyMemoryAB.LIZIZ;
                    this.LIZIZ = ((C2330371G3s) lazy.getValue()).LIZIZ() * 1000;
                    this.LIZJ = ((C2330371G3s) lazy.getValue()).LIZJ();
                }

                @Override // X.AbstractC1262030ipy
                public final void LIZ(C1263970it6 c1263970it6) {
                    if (c1263970it6.LIZ == 2 || c1263970it6.LJII < this.LIZJ) {
                        return;
                    }
                    long j = c1263970it6.LIZJ;
                    if (j - this.LIZLLL < this.LIZIZ) {
                        return;
                    }
                    this.LIZLLL = j;
                    Fresco.getImagePipeline().clearMemoryCaches();
                    C679100Qdd.LIZ.LIZIZ();
                    Nita.INSTANCE.getClass();
                    Nita.LIZLLL();
                    c1263970it6.LIZ(32);
                }
            });
        }
        if (((C1262010ipw) StrategyMemorySB2AB.LIZIZ.getValue()).LIZ()) {
            arrayList.add(new AbstractC1262030ipy() { // from class: X.0ipu
                public final long LIZIZ;
                public final float LIZJ;
                public final long LIZLLL;
                public long LJ;

                {
                    Lazy lazy = StrategyMemorySB2AB.LIZIZ;
                    this.LIZJ = ((C1262010ipw) lazy.getValue()).LIZJ();
                    this.LIZLLL = ((C1262010ipw) lazy.getValue()).LIZLLL() * 1000;
                    this.LIZIZ = ((C1262010ipw) lazy.getValue()).LIZIZ() * 1000;
                }

                @Override // X.AbstractC1262030ipy
                public final void LIZ(C1263970it6 c1263970it6) {
                    if (c1263970it6.LIZ == 2 || c1263970it6.LJII < this.LIZJ) {
                        return;
                    }
                    long j = c1263970it6.LIZJ;
                    if (j - this.LJ < this.LIZIZ) {
                        return;
                    }
                    this.LJ = j;
                    if (C1257910ijK.LIZ != null) {
                        C1257910ijK.LIZ.LIZLLL = true;
                    }
                    LegoExecutor.INSTANCE.getLegoHandler().postDelayed(new ARunnableS155S0000000_27(75), this.LIZLLL);
                }
            });
        }
        if (((C2330411G3w) StrategyAppTrimAB.LIZIZ.getValue()).LIZ()) {
            arrayList.add(new C2330401G3v());
        }
        if (((C2330361G3r) CollectorMemoryInfoAB.LIZIZ.getValue()).LIZ()) {
            arrayList.add(new AbstractC1262030ipy() { // from class: X.1G3p
                public final long LIZIZ;
                public final float LIZJ;
                public final float LIZLLL;
                public long LJ;

                {
                    Lazy lazy = CollectorMemoryInfoAB.LIZIZ;
                    this.LIZIZ = ((C2330361G3r) lazy.getValue()).LIZIZ() * 1000;
                    this.LIZJ = ((C2330381G3t) StrategyBoostAB.LIZIZ.getValue()).LIZ();
                    this.LIZLLL = ((C2330361G3r) lazy.getValue()).LIZJ();
                }

                @Override // X.AbstractC1262030ipy
                public final void LIZ(C1263970it6 c1263970it6) {
                    if (c1263970it6.LIZ == 2 || c1263970it6.LJI < this.LIZJ || c1263970it6.LJII < this.LIZLLL || c1263970it6.LIZJ - this.LJ < this.LIZIZ) {
                        return;
                    }
                    C2330361G3r c2330361G3r = CollectorMemoryInfoAB.LIZ;
                    if (Random.Default.nextFloat() < ((C2330361G3r) CollectorMemoryInfoAB.LIZIZ.getValue()).LIZLLL()) {
                        this.LJ = c1263970it6.LIZJ;
                        LegoExecutor.INSTANCE.getLegoHandler().post(new ARunnableS160S0200000_27(this, c1263970it6, 29));
                    }
                }
            });
        }
        if (((Number) StrategyBandwidthAB.LIZ.getValue()).intValue() > 0) {
            arrayList.add(new AbstractC1262030ipy() { // from class: X.13jk
                @Override // X.AbstractC1262030ipy
                public final void LIZ(C1263970it6 c1263970it6) {
                    C20135513ji c20135513jiLIZIZ = C20135513ji.LIZIZ();
                    c20135513jiLIZIZ.LIZ(false);
                    Task.delay(((Number) StrategyBandwidthAB.LIZ.getValue()).intValue() * 1000).continueWithTask(new AContinuationS685S0100000_40(c20135513jiLIZIZ, 18), Task.BACKGROUND_EXECUTOR);
                }
            });
        }
    }
}
