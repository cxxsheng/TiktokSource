package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.06ee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1701306ee extends C1528505rs {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1701306ee) {
            return CheckNpe.checkEqual(((C1701306ee) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SeekbarSlideEvent:%s", LIZ());
    }

    public C1701306ee(boolean z) {
        this.LIZ = z;
    }
}
