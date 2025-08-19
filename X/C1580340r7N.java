package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0r7N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1580340r7N {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;

    public C1580340r7N() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1580340r7N) {
            return CheckNpe.checkEqual(((C1580340r7N) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMessageListManager$MessageListStatus:%s,%s,%s,%s", LIZ());
    }

    public C1580340r7N(int i) {
        this.LIZ = 0;
        this.LIZIZ = 0;
        this.LIZJ = 0;
        this.LIZLLL = false;
    }
}
