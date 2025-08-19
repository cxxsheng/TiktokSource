package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GE0, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GE0<C, D> implements Comparable<C1GE0<C, D>> {
    public final List<C1GE3<C, D>> a;
    public final int b;
    public final int c;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C1GE0 other = (C1GE0) obj;
        Intrinsics.checkNotNullParameter(other, "other");
        int i = other.b - this.b;
        if (i == 0) {
            return this.c - other.c;
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1GE0(List<? extends C1GE3<C, D>> processors, int i, int i2) {
        Intrinsics.checkNotNullParameter(processors, "processors");
        this.a = processors;
        this.b = i;
        this.c = i2;
    }
}
