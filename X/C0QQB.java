package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0QQB, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QQB extends C0QQA {
    public final long LIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0QQB) {
            return CheckNpe.checkEqual(((C0QQB) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GroupChooseIntent$UnSelect:%s", LIZ());
    }

    public C0QQB(long j) {
        this.LIZ = j;
    }
}
