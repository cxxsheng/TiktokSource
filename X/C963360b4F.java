package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashMap;
import java.util.Objects;

/* renamed from: X.0b4F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963360b4F {
    public final HashMap<Integer, C1237550iCU> LIZ;

    public C963360b4F() {
        this(null);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ApiControlHolder$Data:%s", this.LIZ);
    }

    public C963360b4F(Object obj) {
        this.LIZ = new HashMap<>();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C963360b4F)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C963360b4F) obj).LIZ}, new Object[]{this.LIZ});
    }
}
