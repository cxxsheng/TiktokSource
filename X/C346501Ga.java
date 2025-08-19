package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Ga, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C346501Ga {
    public final int LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C346501Ga) {
            return CheckNpe.checkEqual(((C346501Ga) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ItemInfoKey:%s,%s", LIZ());
    }

    public C346501Ga(int i, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = i;
        this.LIZIZ = id;
    }
}
