package X;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0NiY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public class C605710NiY<T> {
    public final int LIZ;
    public final LinkedBlockingQueue<T> LIZIZ;
    public final Set<T> LIZJ;

    public C605710NiY() {
        this(1);
    }

    public C605710NiY(int i) {
        this.LIZ = i;
        this.LIZIZ = new LinkedBlockingQueue<>();
        this.LIZJ = new LinkedHashSet();
    }

    public final synchronized void LIZIZ(T t2) {
        if (this.LIZJ.remove(t2)) {
            this.LIZIZ.offer(t2);
        }
    }

    public final synchronized T LIZ(Function0<? extends T> resourceGenerator) {
        Intrinsics.checkNotNullParameter(resourceGenerator, "resourceGenerator");
        if (this.LIZIZ.size() >= RangesKt___RangesKt.coerceAtLeast(this.LIZ, 1)) {
            T tPoll = this.LIZIZ.poll();
            this.LIZJ.add(tPoll);
            return tPoll;
        }
        T tInvoke = resourceGenerator.invoke();
        this.LIZJ.add(tInvoke);
        return tInvoke;
    }
}
