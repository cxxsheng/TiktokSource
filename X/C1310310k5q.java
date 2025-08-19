package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k5q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1310310k5q {
    public int LIZ;
    public int LIZIZ;
    public InterfaceC1310170k5c LIZJ;

    public C1310310k5q() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1310310k5q)) {
            return false;
        }
        C1310310k5q c1310310k5q = (C1310310k5q) obj;
        return this.LIZ == c1310310k5q.LIZ && this.LIZIZ == c1310310k5q.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1310310k5q.LIZJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        InterfaceC1310170k5c interfaceC1310170k5c = this.LIZJ;
        return i + (interfaceC1310170k5c == null ? 0 : interfaceC1310170k5c.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("parent: ");
        sb.append(this.LIZ);
        sb.append(" child: ");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1310310k5q(int i) {
        this(0, 0, null);
    }

    public C1310310k5q(int i, int i2, InterfaceC1310170k5c interfaceC1310170k5c) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = interfaceC1310170k5c;
    }
}
