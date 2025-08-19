package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0NYa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C599890NYa implements C090S {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C599890NYa) {
            return CheckNpe.checkEqual(((C599890NYa) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StoreAnimationControlEvent:%s", LIZ());
    }

    public C599890NYa(boolean z) {
        this.LIZ = z;
    }
}
