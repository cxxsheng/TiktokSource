package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gdv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1177680gdv {
    public final C1177660gdt LIZ;
    public final Collection<InterfaceC1177720gdz<?>> LIZIZ;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1177680gdv)) {
            return false;
        }
        C1177680gdv c1177680gdv = (C1177680gdv) obj;
        return Intrinsics.areEqual(this.LIZ, c1177680gdv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1177680gdv.LIZIZ) && this.LIZJ == c1177680gdv.LIZJ;
    }

    public final int hashCode() {
        C1177660gdt c1177660gdt = this.LIZ;
        return ((((c1177660gdt == null ? 0 : c1177660gdt.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PropertyAction(status=");
        sb.append(this.LIZ);
        sb.append(", holders=");
        sb.append(this.LIZIZ);
        sb.append(", needAnimate=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1177680gdv(C1177660gdt c1177660gdt, Collection<? extends InterfaceC1177720gdz<?>> holders, boolean z) {
        Intrinsics.checkNotNullParameter(holders, "holders");
        this.LIZ = c1177660gdt;
        this.LIZIZ = holders;
        this.LIZJ = z;
    }
}
