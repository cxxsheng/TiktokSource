package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0IQa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470410IQa {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C470410IQa) {
            return CheckNpe.checkEqual(((C470410IQa) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniLivePhotoIndicatorStates:%s", LIZ());
    }

    public C470410IQa(int i) {
        this.LIZ = i;
    }
}
