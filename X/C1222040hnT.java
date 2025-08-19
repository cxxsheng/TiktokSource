package X;

import androidx.core.view.ViewCompat;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0hnT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1222040hnT {
    public float LIZ;
    public float LIZIZ;
    public float LIZJ;
    public int LIZLLL;

    public C1222040hnT() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1222040hnT) {
            return CheckNpe.checkEqual(((C1222040hnT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DuxPopoverLayout$ShadowConfig:%s,%s,%s,%s", LIZ());
    }

    public C1222040hnT(int i) {
        this.LIZ = 2.0f;
        this.LIZIZ = 2.0f;
        this.LIZJ = 5.0f;
        this.LIZLLL = ViewCompat.MEASURED_STATE_MASK;
    }
}
