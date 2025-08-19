package X;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.rips2.RipsCore;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E5q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2279911E5q implements C0MRO {
    public final boolean LIZ;
    public final TaskPriority LIZIZ;
    public final /* synthetic */ C2279971E5w LIZJ;
    public final /* synthetic */ RipsCore LIZLLL;
    public final /* synthetic */ RipsUI LJ;

    @Override // X.C0MRO
    public final boolean LIZ() {
        return this.LIZ;
    }

    @Override // X.C0MRO
    public final TaskPriority getTaskPriority() {
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LogicTask-");
        sb.append(this.LJ.getClass().getName());
        return StringBuilderCache.release(sb);
    }

    @Override // X.C0MRO
    public final String run() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C2279971E5w c2279971E5w = this.LIZJ;
        InterfaceC1738350vEE interfaceC1738350vEEProvideLogic = c2279971E5w.LIZLLL.LIZ.provideLogic();
        if (interfaceC1738350vEEProvideLogic == null) {
            Class<?> cls = this.LIZJ.LIZLLL.LIZIZ;
            if (cls != null) {
                C2276881DxT c2276881DxT = new C2276881DxT(cls);
                C2279821E5h injectionAware = this.LIZLLL.LIZLLL;
                Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
                Object objNewInstance = c2276881DxT.LIZ.getConstructors()[0].newInstance(injectionAware);
                if (objNewInstance != null) {
                    interfaceC1738350vEEProvideLogic = (InterfaceC1738350vEE) objNewInstance;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type T");
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<com.ss.android.ugc.aweme.rips.RipsLogic>");
            }
        }
        c2279971E5w.LIZIZ = interfaceC1738350vEEProvideLogic;
        if (!this.LIZJ.LIZLLL.LIZ.isStateOverride$rips_release()) {
            try {
                InterfaceC1738350vEE interfaceC1738350vEE = this.LIZJ.LIZIZ;
                if (!(interfaceC1738350vEE instanceof BasicRipsLogic)) {
                    interfaceC1738350vEE = null;
                }
                BasicRipsLogic basicRipsLogic = (BasicRipsLogic) interfaceC1738350vEE;
                if (basicRipsLogic != null) {
                    basicRipsLogic.createStateUseReflect$rips_release(new InterfaceC1725850uu4<State>() { // from class: X.1E5y
                        @Override // X.InterfaceC1725850uu4
                        public final State provide() throws IllegalAccessException, InstantiationException {
                            Object objNewInstance2 = this.LIZ.LIZJ.LIZLLL.LIZJ.newInstance();
                            if (objNewInstance2 != null) {
                                return (State) objNewInstance2;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.rips.State");
                        }
                    });
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rips2.TaskChoreographer$provideCreateLogicTask$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("rips state class must be data class,");
                sb.append(" and it must have default params: ");
                sb.append(this.LIZJ.LIZLLL.LIZJ);
                sb.append(", ");
                sb.append(this.LIZJ.LIZLLL.LIZ);
                sb.append(',');
                sb.append(" the final exception is ");
                sb.append(e);
                throw new RuntimeException(StringBuilderCache.release(sb));
            }
        }
        String taskName = this.LIZJ.LIZ().getClass().getSimpleName();
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        C19527011Ld c19527011Ld = this.LIZLLL.LJIILJJIL;
        Intrinsics.checkNotNullExpressionValue(taskName, "taskName");
        c19527011Ld.LIZJ(jElapsedRealtime2, "rips_exec_logic_task_detail", taskName);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("TaskName=");
        sb2.append(taskName);
        sb2.append(", Time=");
        sb2.append(jElapsedRealtime2);
        return StringBuilderCache.release(sb2);
    }

    public C2279911E5q(C2279971E5w c2279971E5w, RipsCore ripsCore, RipsUI ripsUI) {
        this.LIZJ = c2279971E5w;
        this.LIZLLL = ripsCore;
        this.LJ = ripsUI;
        this.LIZ = ripsUI.getLogicMustRunOnMain();
        this.LIZIZ = ripsUI.getLogicPriority();
    }
}
