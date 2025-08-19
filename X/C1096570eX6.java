package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eX6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1096570eX6 {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final int LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), this.LIZLLL, Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1096570eX6) {
            return CheckNpe.checkEqual(((C1096570eX6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Attachment:%s,%s,%s,%s,%s", LIZ());
    }

    public C1096570eX6(String elementId, int i, int i2, String type, int i3) {
        Intrinsics.checkNotNullParameter(elementId, "elementId");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = elementId;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = type;
        this.LJ = i3;
    }
}
