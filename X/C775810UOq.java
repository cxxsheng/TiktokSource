package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UOq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C775810UOq {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C775810UOq) {
            return CheckNpe.checkEqual(((C775810UOq) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayableLoadEvent:%s", LIZ());
    }

    public C775810UOq(int i) {
        this.LIZ = i;
    }
}
