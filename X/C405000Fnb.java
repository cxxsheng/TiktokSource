package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Fnb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405000Fnb {
    public final boolean LIZ = true;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C405000Fnb) {
            return CheckNpe.checkEqual(((C405000Fnb) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NewLiveRoomEvent:%s,%s", LIZ());
    }

    public C405000Fnb(int i) {
        this.LIZIZ = i;
    }
}
