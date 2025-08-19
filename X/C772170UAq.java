package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UAq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C772170UAq {
    public final boolean LIZ;
    public final C772180UAr LIZIZ;
    public final C693630R2o<Boolean> LIZJ;

    public C772170UAq() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C772170UAq)) {
            return false;
        }
        C772170UAq c772170UAq = (C772170UAq) obj;
        return this.LIZ == c772170UAq.LIZ && Intrinsics.areEqual(this.LIZIZ, c772170UAq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c772170UAq.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        C772180UAr c772180UAr = this.LIZIZ;
        int iHashCode = (i + (c772180UAr == null ? 0 : c772180UAr.hashCode())) * 31;
        C693630R2o<Boolean> c693630R2o = this.LIZJ;
        return iHashCode + (c693630R2o != null ? c693630R2o.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniSlideEntranceState(entranceShow=");
        sb.append(this.LIZ);
        sb.append(", updateEntrance=");
        sb.append(this.LIZIZ);
        sb.append(", clickOptPointView=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C772170UAq(int i) {
        this(false, null, null);
    }

    public C772170UAq(boolean z, C772180UAr c772180UAr, C693630R2o<Boolean> c693630R2o) {
        this.LIZ = z;
        this.LIZIZ = c772180UAr;
        this.LIZJ = c693630R2o;
    }

    public static C772170UAq LIZ(C772170UAq c772170UAq, boolean z, C772180UAr c772180UAr, C693630R2o c693630R2o, int i) {
        if ((i & 1) != 0) {
            z = c772170UAq.LIZ;
        }
        if ((i & 2) != 0) {
            c772180UAr = c772170UAq.LIZIZ;
        }
        if ((i & 4) != 0) {
            c693630R2o = c772170UAq.LIZJ;
        }
        c772170UAq.getClass();
        return new C772170UAq(z, c772180UAr, c693630R2o);
    }
}
