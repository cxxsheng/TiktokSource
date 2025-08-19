package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.lang.ref.WeakReference;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YD8, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YD8 {
    public final int LIZ;
    public final int LIZIZ;
    public final WeakReference<C0YD4> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0YD8) {
            return CheckNpe.checkEqual(((C0YD8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("XVirtualItemEnterInfo:%s,%s,%s", LIZ());
    }

    public C0YD8(int i, int i2, WeakReference<C0YD4> weakReference) {
        Intrinsics.checkNotNullParameter(weakReference, "weakReference");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = weakReference;
    }
}
