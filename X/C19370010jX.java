package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.10jX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19370010jX implements InterfaceC19346010ff {
    public final Object LIZ;

    public C19370010jX() {
        this(0);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UserNameConfig:%s", this.LIZ);
    }

    public C19370010jX(int i) {
        this.LIZ = new Object();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19370010jX)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C19370010jX) obj).LIZ}, new Object[]{this.LIZ});
    }
}
