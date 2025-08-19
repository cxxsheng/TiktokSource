package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sid, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C733160Sid {
    public final C733190Sig LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C733160Sid) {
            return CheckNpe.checkEqual(((C733160Sid) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PixelTemplateEditorVEImpl$PixelTemplateResourceMobData:%s,%s,%s,%s,%s", LIZ());
    }

    public C733160Sid(C733190Sig slot, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        this.LIZ = slot;
        this.LIZIZ = true;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = z3;
    }
}
