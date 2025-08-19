package X;

import bytekn.foundation.task.TaskStrategyType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FfE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2316531FfE {
    public final InterfaceExecutorC20350214dF LIZ;
    public final C2316781Ffd LIZIZ;
    public final C2316701FfV<String, InterfaceC2316841Ffj> LIZJ;
    public final C2207331BKm<InterfaceC2316841Ffj> LIZLLL;
    public final C2207331BKm<InterfaceC2316841Ffj> LJ;
    public final C2315741Fdx LJFF;
    public final C1793080weV LJI;
    public final C2316701FfV<String, InterfaceC2316841Ffj> LJII;
    public final C2316701FfV<String, C2316831Ffi> LJIIIIZZ;
    public final C1793080weV LJIIIZ;
    public final C2316701FfV<String, TaskStrategyType> LJIIJ;

    public final void LIZ() {
        if (!this.LIZJ.isEmpty()) {
            Iterator<Map.Entry<String, InterfaceC2316841Ffj>> it = this.LIZJ.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().cancel();
            }
        }
        this.LIZJ.clear();
    }

    public static String LIZJ(InterfaceC2316841Ffj interfaceC2316841Ffj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Type: ");
        sb.append(interfaceC2316841Ffj.getTaskType());
        sb.append("][TAG: ");
        sb.append(interfaceC2316841Ffj.getTag());
        sb.append("][ID: ");
        sb.append(interfaceC2316841Ffj.getId());
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public static StringBuilder LIZLLL(List list) {
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC2316841Ffj interfaceC2316841Ffj = (InterfaceC2316841Ffj) it.next();
            sb.append(interfaceC2316841Ffj.getId());
            sb.append("Level-");
            sb.append(interfaceC2316841Ffj.getLevel());
            sb.append(", ");
        }
        return sb;
    }

    public C2316531FfE(InterfaceExecutorC20350214dF executor, C2316781Ffd taskStrategyController) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(taskStrategyController, "taskStrategyController");
        this.LIZ = executor;
        this.LIZIZ = taskStrategyController;
        this.LIZJ = new C2316701FfV<>(true);
        this.LIZLLL = new C2207331BKm<>();
        this.LJ = new C2207331BKm<>();
        this.LJFF = new C2315741Fdx();
        this.LJI = new C1793080weV(0);
        this.LJII = new C2316701FfV<>(true);
        this.LJIIIIZZ = new C2316701FfV<>(true);
        this.LJIIIZ = new C1793080weV(0);
        this.LJIIJ = new C2316701FfV<>(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x020a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.InterfaceC2316841Ffj r12, X.C2316831Ffi r13) {
        /*
            Method dump skipped, instructions count: 579
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2316531FfE.LIZIZ(X.1Ffj, X.1Ffi):void");
    }
}
