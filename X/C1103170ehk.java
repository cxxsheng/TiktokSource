package X;

import Y.ACallableS412S0100000_25;
import Y.AObjectS316S0100000_25;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.aweme.task.core.api.ITaskService;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.pendant.atom.baseapi.ICountDownTaskBaseService;
import com.ss.android.ugc.pendant.atom.impl.task.CountDownTaskBaseServiceImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KClass;

/* renamed from: X.0ehk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1103170ehk extends C1128370fMO implements InterfaceC1129440fO7, InterfaceC1102320egN {
    public String b = "";
    public final C1103180ehl c = new C1103180ehl();
    public final String d = "ShoppingAllowanceTimerPipeline";

    @Override // X.InterfaceC1129440fO7
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC1129440fO7
    public final String LJIJ() {
        return "";
    }

    @Override // X.InterfaceC1129440fO7
    public final float LJIJJ() {
        return 1.0f;
    }

    @Override // X.InterfaceC1129440fO7
    public final void LJJ() {
    }

    @Override // X.InterfaceC1102320egN
    public final void fX0() {
    }

    @Override // X.InterfaceC1129440fO7
    public final float getCurrentCount() {
        return 0.0f;
    }

    @Override // X.InterfaceC1129440fO7
    public final long getTotalCount() {
        return 0L;
    }

    @Override // X.InterfaceC1128750fN0
    public final float getProgress() {
        if (this.c.LIZJ == 0) {
            return 0.0f;
        }
        return RangesKt___RangesKt.coerceAtMost(1.0f, (r6.LIZIZ + 0.0f) / (r3 * 1000));
    }

    @Override // X.InterfaceC1129440fO7
    public final void LJIIL() {
        ITaskService iTaskServiceLJJII;
        C1103180ehl c1103180ehl = this.c;
        c1103180ehl.getClass();
        ALog.i("AllowanceVideoPlayerManager", "clearCountDownTask ");
        c1103180ehl.LIZIZ = 0L;
        ITask iTask = c1103180ehl.LIZLLL;
        if (iTask != null && (iTaskServiceLJJII = TaskServiceImpl.LJJII()) != null) {
            iTaskServiceLJJII.LJIL(iTask);
            iTaskServiceLJJII.LJIIIIZZ(iTask);
            iTaskServiceLJJII.LJIJJLI(iTask);
            iTaskServiceLJJII.LIZJ(iTask);
            iTaskServiceLJJII.LJIILL(iTask);
        }
        c1103180ehl.LIZLLL = null;
    }

    @Override // X.InterfaceC1129440fO7
    public final void stopTimer() {
        ICountDownTaskBaseService iCountDownTaskBaseServiceLIZLLL;
        ALog.i(this.d, "stopTimer");
        C1103180ehl c1103180ehl = this.c;
        c1103180ehl.getClass();
        ALog.i("AllowanceVideoPlayerManager", "stopTimer ");
        ITask iTask = c1103180ehl.LIZLLL;
        if (iTask != null && (iCountDownTaskBaseServiceLIZLLL = CountDownTaskBaseServiceImpl.LIZLLL()) != null) {
            iCountDownTaskBaseServiceLIZLLL.LIZIZ(iTask);
        }
        Iterator it = ((ArrayList) c1103180ehl.LIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1102320egN) it.next()).fX0();
        }
    }

    @Override // X.InterfaceC1102320egN
    public final void uT() {
        C1128420fMT c1128420fMTLLZLLLL;
        InterfaceC1129480fOB interfaceC1129480fOB;
        InterfaceC1126390fJC interfaceC1126390fJCLLZZ;
        ALog.i(this.d, "onProgressFull");
        C1128560fMh c1128560fMhLJFF = LJFF();
        if (c1128560fMhLJFF != null && (interfaceC1126390fJCLLZZ = c1128560fMhLJFF.getTopView()) != null) {
            ((InterfaceC1128660fMr) interfaceC1126390fJCLLZZ).updateProgress(1.0f);
        }
        C1128560fMh c1128560fMhLJFF2 = LJFF();
        if (c1128560fMhLJFF2 != null && (c1128420fMTLLZLLLL = c1128560fMhLJFF2.LLZLLLL()) != null && (interfaceC1129480fOB = c1128420fMTLLZLLLL.LIZLLL) != null) {
            interfaceC1129480fOB.LIZ();
        }
    }

    @Override // X.InterfaceC1129440fO7
    public final void LJ(float f) {
        this.c.LIZIZ = (long) f;
    }

    @Override // X.InterfaceC1129440fO7
    public final void LJIIIIZZ(InterfaceC1131990fSE callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // X.InterfaceC1129440fO7
    public final void updateTotalCount(long j) {
        this.c.LIZJ = j;
    }

    @Override // X.InterfaceC1129440fO7
    public final void LJIILJJIL(InterfaceC1102320egN callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1103180ehl c1103180ehl = this.c;
        c1103180ehl.getClass();
        if (!((ArrayList) c1103180ehl.LIZ).contains(callback)) {
            ((ArrayList) c1103180ehl.LIZ).add(callback);
        }
    }

    @Override // X.InterfaceC1102320egN
    public final void onProgressUpdate(float f) {
        InterfaceC1126390fJC interfaceC1126390fJCLLZZ;
        C1128560fMh c1128560fMhLJFF = LJFF();
        if (c1128560fMhLJFF != null && (interfaceC1126390fJCLLZZ = c1128560fMhLJFF.getTopView()) != null) {
            ((InterfaceC1128660fMr) interfaceC1126390fJCLLZZ).updateProgress(f);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append((int) Math.ceil((1 - f) * this.c.LIZJ));
        sb.append((char) 31186);
        this.b = StringBuilderCache.release(sb);
        if (LJFF() != null) {
            String text = this.b;
            Intrinsics.checkNotNullParameter(text, "text");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.0egH] */
    @Override // X.InterfaceC1129440fO7
    public final void LJIILLIIL(long j) {
        int i;
        String str = this.d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startTimer ");
        sb.append(j);
        ALog.i(str, StringBuilderCache.release(sb));
        final C1103180ehl c1103180ehl = this.c;
        ITask iTask = c1103180ehl.LIZLLL;
        if (iTask != null && iTask.LJFF() != ITask.State.ERROR) {
            ALog.i("AllowanceVideoPlayerManager", "startTaskManual");
            ICountDownTaskBaseService iCountDownTaskBaseServiceLIZLLL = CountDownTaskBaseServiceImpl.LIZLLL();
            if (iCountDownTaskBaseServiceLIZLLL != null) {
                ITask iTask2 = c1103180ehl.LIZLLL;
                Intrinsics.checkNotNull(iTask2);
                iCountDownTaskBaseServiceLIZLLL.LIZ(iTask2);
                return;
            }
            return;
        }
        c1103180ehl.LIZIZ = 0L;
        C1128360fMN c1128360fMNLIZ = C1128350fMM.LIZ.LIZ();
        if (c1128360fMNLIZ != null) {
            c1103180ehl.LIZJ = c1128360fMNLIZ.LJII;
        }
        if (c1103180ehl.LJFF) {
            ALog.i("AllowanceVideoPlayerManager", "is creating CountDownTask");
            return;
        }
        ALog.i("AllowanceVideoPlayerManager", "startTask");
        c1103180ehl.LJFF = true;
        long j2 = c1103180ehl.LIZJ;
        long j3 = c1103180ehl.LJI;
        if (j3 > 0) {
            i = (int) j3;
        } else {
            i = 300000;
        }
        C1103100ehd c1103100ehd = new C1103100ehd(j2, 0L, 100L, i, 60000, 0, false, true, true, c1103180ehl.LJ, new ArrayList(), true, "pendant_task", "pendant_task", "AllowanceVideoPlayerManager", false, null);
        ICountDownTaskBaseService iCountDownTaskBaseServiceLIZLLL2 = CountDownTaskBaseServiceImpl.LIZLLL();
        if (iCountDownTaskBaseServiceLIZLLL2 == 0) {
            return;
        }
        iCountDownTaskBaseServiceLIZLLL2.LIZJ(c1103100ehd, new InterfaceC1102240egF() { // from class: X.0egH
            public boolean LIZ = true;

            @Override // X.InterfaceC1102240egF
            public final void LIZ(final long j4, final long j5) {
                final C1103180ehl c1103180ehl2 = c1103180ehl;
                Task.call(new Callable() { // from class: X.0egM
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        C1103180ehl c1103180ehl3 = c1103180ehl2;
                        c1103180ehl3.LIZIZ = j5 - j4;
                        Iterator it = ((ArrayList) c1103180ehl3.LIZ).iterator();
                        while (it.hasNext()) {
                            InterfaceC1102320egN interfaceC1102320egN = (InterfaceC1102320egN) it.next();
                            float fCoerceAtMost = 0.0f;
                            if (c1103180ehl2.LIZJ != 0) {
                                fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(1.0f, (r7.LIZIZ + 0.0f) / (r3 * 1000));
                            }
                            interfaceC1102320egN.onProgressUpdate(fCoerceAtMost);
                        }
                        return Unit.INSTANCE;
                    }
                }, Task.UI_THREAD_EXECUTOR);
            }

            @Override // X.InterfaceC1102240egF
            public final void LIZIZ(ITask.State from, ITask.State to) {
                Object value;
                Boolean boolValueOf;
                Boolean boolValueOf2;
                Long l;
                Intrinsics.checkNotNullParameter(from, "from");
                Intrinsics.checkNotNullParameter(to, "to");
                c1103180ehl.getClass();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onStateChange: from : ");
                sb2.append(from.name());
                sb2.append(" to:");
                sb2.append(to.name());
                ALog.i("AllowanceVideoPlayerManager", StringBuilderCache.release(sb2));
                if (this.LIZ && ITask.State.RUNNING == to) {
                    this.LIZ = false;
                }
                int i2 = C1101850efc.LIZ[to.ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 4) {
                            c1103180ehl.getClass();
                            ALog.i("AllowanceVideoPlayerManager", "ITask.State.ERROR");
                            return;
                        }
                        return;
                    }
                    c1103180ehl.getClass();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("PAUSE, time=");
                    C1039703vE.LIZ.getClass();
                    ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
                    Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC774730UKm.class));
                    if (obj == null) {
                        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("inject not found: ");
                        sb4.append(Reflection.getOrCreateKotlinClass(InterfaceC774730UKm.class).getQualifiedName());
                        campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb4));
                    }
                    if (!(obj instanceof InterfaceC774730UKm)) {
                        obj = null;
                    }
                    InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
                    if (interfaceC1103330ei0 != null) {
                        value = interfaceC1103330ei0.getValue();
                    } else {
                        value = null;
                    }
                    sb3.append(value);
                    sb3.append(", isRepeat=");
                    ConcurrentHashMap<KClass<?>, Object> concurrentHashMap2 = C1101980efp.LIZ;
                    Object obj2 = concurrentHashMap2.get(Reflection.getOrCreateKotlinClass(InterfaceC1102270egI.class));
                    if (obj2 == null) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("getService not found: ");
                        sb5.append(Reflection.getOrCreateKotlinClass(InterfaceC1102270egI.class).getQualifiedName());
                        C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb5));
                    }
                    if (!(obj2 instanceof InterfaceC1102270egI)) {
                        obj2 = null;
                    }
                    InterfaceC1102270egI interfaceC1102270egI = (InterfaceC1102270egI) obj2;
                    if (interfaceC1102270egI != null) {
                        boolValueOf = Boolean.valueOf(interfaceC1102270egI.LIZJ());
                    } else {
                        boolValueOf = null;
                    }
                    sb3.append(boolValueOf);
                    ALog.i("AllowanceVideoPlayerManager", StringBuilderCache.release(sb3));
                    Object obj3 = concurrentHashMap2.get(Reflection.getOrCreateKotlinClass(InterfaceC1102270egI.class));
                    if (obj3 == null) {
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("getService not found: ");
                        sb6.append(Reflection.getOrCreateKotlinClass(InterfaceC1102270egI.class).getQualifiedName());
                        C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb6));
                    }
                    if (!(obj3 instanceof InterfaceC1102270egI)) {
                        obj3 = null;
                    }
                    InterfaceC1102270egI interfaceC1102270egI2 = (InterfaceC1102270egI) obj3;
                    if (interfaceC1102270egI2 != null) {
                        boolValueOf2 = Boolean.valueOf(interfaceC1102270egI2.LIZJ());
                    } else {
                        boolValueOf2 = null;
                    }
                    if (Intrinsics.areEqual(boolValueOf2, Boolean.TRUE)) {
                        Task.call(new Callable() { // from class: X.0enB
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                InterfaceC1106560enD interfaceC1106560enD = (InterfaceC1106560enD) C1128380fMP.LIZ(InterfaceC1106560enD.class);
                                if (interfaceC1106560enD != null) {
                                    interfaceC1106560enD.LJLJLLL();
                                    return Unit.INSTANCE;
                                }
                                return null;
                            }
                        }, Task.UI_THREAD_EXECUTOR);
                    }
                    Object obj4 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC774730UKm.class));
                    if (obj4 == null) {
                        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("inject not found: ");
                        sb7.append(Reflection.getOrCreateKotlinClass(InterfaceC774730UKm.class).getQualifiedName());
                        campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb7));
                    }
                    if (!(obj4 instanceof InterfaceC774730UKm)) {
                        obj4 = null;
                    }
                    InterfaceC1103330ei0 interfaceC1103330ei02 = (InterfaceC1103330ei0) obj4;
                    if (interfaceC1103330ei02 == null || (l = (Long) interfaceC1103330ei02.getValue()) == null || c1103180ehl.LJI <= 0 || l.longValue() < c1103180ehl.LJI) {
                        return;
                    }
                    Task.call(new Callable() { // from class: X.0enC
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            InterfaceC1106560enD interfaceC1106560enD = (InterfaceC1106560enD) C1128380fMP.LIZ(InterfaceC1106560enD.class);
                            if (interfaceC1106560enD != null) {
                                interfaceC1106560enD.LLFZ();
                                return Unit.INSTANCE;
                            }
                            return null;
                        }
                    }, Task.UI_THREAD_EXECUTOR);
                    return;
                }
                Task.call(new ACallableS412S0100000_25(c1103180ehl, 48), Task.UI_THREAD_EXECUTOR);
            }
        }, new AObjectS316S0100000_25(c1103180ehl, 3));
    }

    @Override // X.InterfaceC1129440fO7
    public final void LJIIJ(float f, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
    }

    @Override // X.InterfaceC1129440fO7
    public final void LJIIZILJ(long j, String videoTag) {
        Intrinsics.checkNotNullParameter(videoTag, "videoTag");
    }
}
