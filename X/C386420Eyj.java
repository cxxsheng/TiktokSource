package X;

import X.AbstractC386260EyT;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Eyj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C386420Eyj<T, V extends AbstractC386260EyT> implements C0EV9<T> {
    public final InterfaceC386270EyU<T, V> a;
    public final ParcelableSnapshotMutableState b;
    public V c;
    public long d;
    public long e;
    public boolean f;

    @Override // X.C0EV9
    public final T getValue() {
        return this.b.getValue();
    }

    public final T LJI() {
        return this.a.LIZIZ().invoke(this.c);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnimationState(value=");
        sb.append(getValue());
        sb.append(", velocity=");
        sb.append(LJI());
        sb.append(", isRunning=");
        sb.append(this.f);
        sb.append(", lastFrameTimeNanos=");
        sb.append(this.d);
        sb.append(", finishedTimeNanos=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C386420Eyj(InterfaceC386270EyU interfaceC386270EyU, Object obj, AbstractC386260EyT abstractC386260EyT, int i) {
        long j;
        long j2;
        AbstractC386260EyT abstractC386260EyT2 = (i & 4) != 0 ? null : abstractC386260EyT;
        if ((i & 8) != 0) {
            j = Long.MIN_VALUE;
        } else {
            j = 0;
        }
        if ((i & 16) != 0) {
            j2 = Long.MIN_VALUE;
        } else {
            j2 = 0;
        }
        this(interfaceC386270EyU, obj, abstractC386260EyT2, j, j2, false);
    }

    public C386420Eyj(InterfaceC386270EyU<T, V> interfaceC386270EyU, T t2, V v, long j, long j2, boolean z) {
        V vInvoke;
        this.a = interfaceC386270EyU;
        C388910F6o.LJIILIIL();
        this.b = C388910F6o.LJ(t2, C385960Exz.LIZ);
        if (v != null) {
            vInvoke = (V) C386210EyO.LIZ(v);
        } else {
            vInvoke = interfaceC386270EyU.LIZ().invoke(t2);
            vInvoke.LIZLLL();
        }
        this.c = vInvoke;
        this.d = j;
        this.e = j2;
        this.f = z;
    }
}
