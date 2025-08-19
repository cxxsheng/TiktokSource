package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XKX, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XKX {
    public final int LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0XKX) {
            return CheckNpe.checkEqual(((C0XKX) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RelationStatusItem:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C0XKX(boolean z) {
        this(9, z, "");
    }

    public C0XKX(int i, boolean z, String des) {
        Intrinsics.checkNotNullParameter(des, "des");
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = des;
    }
}
