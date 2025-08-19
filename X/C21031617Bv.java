package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Bv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21031617Bv {
    public C903360ZPf LIZ;
    public C21031317Bs LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21031617Bv)) {
            return false;
        }
        C21031617Bv c21031617Bv = (C21031617Bv) obj;
        return Intrinsics.areEqual(this.LIZ, c21031617Bv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21031617Bv.LIZIZ);
    }

    public final int hashCode() {
        C903360ZPf c903360ZPf = this.LIZ;
        int iHashCode = (c903360ZPf == null ? 0 : c903360ZPf.hashCode()) * 31;
        C21031317Bs c21031317Bs = this.LIZIZ;
        return iHashCode + (c21031317Bs != null ? c21031317Bs.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ComponentsOption(pkProgressBarOption=");
        sb.append(this.LIZ);
        sb.append(", topReserveOption=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21031617Bv(C903360ZPf c903360ZPf, C21031317Bs c21031317Bs) {
        this.LIZ = c903360ZPf;
        this.LIZIZ = c21031317Bs;
    }
}
