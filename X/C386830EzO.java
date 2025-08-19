package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EzO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C386830EzO<T> extends AbstractC386860EzR<T> {
    public C386830EzO() {
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        T t2 = this.LIZ;
        if (t2 != null) {
            iHashCode = t2.hashCode();
        } else {
            iHashCode = 0;
        }
        return (iHashCode * 31) + this.LIZIZ.hashCode();
    }

    public C386830EzO(Object obj) {
        super(obj, C370850EZc.LIZIZ);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C386830EzO) {
            AbstractC386860EzR abstractC386860EzR = (AbstractC386860EzR) obj;
            if (Intrinsics.areEqual(abstractC386860EzR.LIZ, this.LIZ) && Intrinsics.areEqual(abstractC386860EzR.LIZIZ, this.LIZIZ)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
