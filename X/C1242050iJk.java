package X;

import X.AnonymousClass0268;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0iJk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1242050iJk<T extends AnonymousClass0268<T>> {
    public C1242050iJk<T> LIZ;
    public final T LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1242050iJk) {
            return CheckNpe.checkEqual(((C1242050iJk) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SecLogPointer:%s,%s", LIZIZ());
    }

    public final boolean LIZ(long j) {
        if (this.LIZIZ.LIZJ <= j) {
            return true;
        }
        return false;
    }

    public C1242050iJk(C1242050iJk<T> c1242050iJk, T t2) {
        this.LIZ = c1242050iJk;
        this.LIZIZ = t2;
    }
}
