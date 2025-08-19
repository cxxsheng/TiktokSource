package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0nCb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1429820nCb {
    public String LIZ;

    public C1429820nCb() {
        this(0);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MonitorConfig:%s", this.LIZ);
    }

    public C1429820nCb(int i) {
        this.LIZ = "88888";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1429820nCb)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1429820nCb) obj).LIZ}, new Object[]{this.LIZ});
    }
}
