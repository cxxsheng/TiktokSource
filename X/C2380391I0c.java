package X;

import android.os.SystemClock;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.search.monitor.TraceType;
import java.util.Set;
import java.util.Stack;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I0c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2380391I0c extends ViewModel implements InterfaceC1213420hZZ<C2380411I0e>, InterfaceC873380Y7x {
    public C2380401I0d a;
    public final Stack<C2380511I0o> b = new Stack<>();

    @Override // X.InterfaceC1213420hZZ
    public final C0Z8Q EZ() {
        C2380401I0d c2380401I0d = this.a;
        if (c2380401I0d == null) {
            return null;
        }
        this.a = null;
        return new C2380411I0e(CollectionsKt___CollectionsKt.toList(c2380401I0d.LIZ));
    }

    @Override // X.InterfaceC1213420hZZ
    public final void VM() {
        Set<C2380511I0o> set;
        if (this.a != null) {
            return;
        }
        this.a = new C2380401I0d();
        long jUptimeMillis = SystemClock.uptimeMillis();
        while (!this.b.isEmpty()) {
            C2380511I0o c2380511I0oPop = this.b.pop();
            if (c2380511I0oPop.LIZ.LIZJ - jUptimeMillis >= 50) {
                break;
            }
            C2380401I0d c2380401I0d = this.a;
            if (c2380401I0d != null && (set = c2380401I0d.LIZ) != null) {
                Intrinsics.checkNotNull(c2380511I0oPop);
                set.add(c2380511I0oPop);
            }
        }
        this.b.clear();
    }

    public final void Yk1(C2380511I0o traceNode) {
        Intrinsics.checkNotNullParameter(traceNode, "traceNode");
        if (traceNode.LIZ.LIZ > 0) {
            C2380401I0d c2380401I0d = this.a;
            if (c2380401I0d != null) {
                Set<C2380511I0o> set = c2380401I0d.LIZ;
                if (set != null) {
                    set.add(traceNode);
                    return;
                }
                return;
            }
            this.b.add(traceNode);
        }
    }

    public final void Zk1(TraceType type, Runnable runnable) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (this.a != null) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            runnable.run();
            Yk1(new C2380511I0o(new C2380421I0f(SystemClock.uptimeMillis() - jUptimeMillis, jUptimeMillis), type));
            return;
        }
        runnable.run();
    }

    @Override // X.InterfaceC873380Y7x
    public final void Cy(TraceType type, long j, long j2) {
        Intrinsics.checkNotNullParameter(type, "type");
        Yk1(new C2380511I0o(new C2380421I0f(j2, j), type));
    }
}
