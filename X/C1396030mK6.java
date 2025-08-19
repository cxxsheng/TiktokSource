package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0mK6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1396030mK6 implements C0LRA {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1396030mK6) {
            return CheckNpe.checkEqual(((C1396030mK6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NoticePageHeaderState:%s", LIZ());
    }

    public C1396030mK6() {
        this(false);
    }

    public C1396030mK6(boolean z) {
        this.LIZ = z;
    }
}
