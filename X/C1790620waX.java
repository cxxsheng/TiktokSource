package X;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0waX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1790620waX implements Comparable<C1790620waX> {
    public final WeakReference<InterfaceC1790950wb4> a;
    public final int b;
    public final long c;
    public long d;

    public C1790620waX() {
        throw null;
    }

    @Override // java.lang.Comparable
    public final int compareTo(C1790620waX c1790620waX) {
        C1790620waX other = c1790620waX;
        Intrinsics.checkNotNullParameter(other, "other");
        int i = this.b;
        int i2 = other.b;
        if (i >= i2) {
            if (i == i2 && this.d < other.d) {
                return -1;
            }
            return 1;
        }
        return -1;
    }

    public C1790620waX(WeakReference component, int i, long j) {
        Intrinsics.checkNotNullParameter(component, "component");
        this.a = component;
        this.b = i;
        this.c = j;
        this.d = 0L;
    }
}
