package X;

import com.bytedance.android.live.revlink.impl.multianchor.constants.GravityDef;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Bh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21030217Bh {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final GravityDef LJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21030217Bh) {
            return CheckNpe.checkEqual(((C21030217Bh) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayerLayoutData:%s,%s,%s,%s,%s", LIZ());
    }

    public C21030217Bh(int i, int i2, int i3, int i4, GravityDef gravity) {
        Intrinsics.checkNotNullParameter(gravity, "gravity");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = gravity;
    }
}
