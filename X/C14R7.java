package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.14R7, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14R7 {
    public Long LIZ;
    public String LIZIZ;
    public String LIZJ;

    public C14R7() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C14R7) {
            return CheckNpe.checkEqual(((C14R7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LuckyActivationTaskModel:%s,%s,%s", LIZ());
    }

    public C14R7(int i) {
        this.LIZ = 0L;
        this.LIZIZ = "";
        this.LIZJ = "";
    }
}
