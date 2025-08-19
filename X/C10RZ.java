package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.lang.ref.WeakReference;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10RZ, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10RZ {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final WeakReference<Fragment> LJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C10RZ) {
            return CheckNpe.checkEqual(((C10RZ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TabChangedData:%s,%s,%s,%s,%s", LIZ());
    }

    public C10RZ(int i, int i2, String fromTabName, String toTabName, WeakReference<Fragment> wefFragment) {
        Intrinsics.checkNotNullParameter(fromTabName, "fromTabName");
        Intrinsics.checkNotNullParameter(toTabName, "toTabName");
        Intrinsics.checkNotNullParameter(wefFragment, "wefFragment");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = fromTabName;
        this.LIZLLL = toTabName;
        this.LJ = wefFragment;
    }
}
