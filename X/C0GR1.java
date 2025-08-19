package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GR1, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GR1 {
    public final String LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0GR1) {
            return CheckNpe.checkEqual(((C0GR1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AICreationPanelConfig:%s,%s,%s", LIZ());
    }

    public C0GR1() {
        this("normal_custom", false, 0);
    }

    public C0GR1(String type, boolean z, int i) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = z;
        this.LIZJ = i;
    }
}
