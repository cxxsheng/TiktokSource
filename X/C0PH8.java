package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0PH8, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PH8 {
    public final String LIZ;

    public C0PH8() {
        this(0);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HardwareEchoSupportChangeEvent:%s", this.LIZ);
    }

    public C0PH8(int i) {
        this.LIZ = "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0PH8)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0PH8) obj).LIZ}, new Object[]{this.LIZ});
    }
}
