package X;

import com.bytedance.android.live.revlink.impl.multianchor.constants.GravityDef;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Bg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21030117Bg {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final GravityDef LJFF;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21030117Bg) {
            return CheckNpe.checkEqual(((C21030117Bg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ComponentLayoutData:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C21030117Bg(int i, int i2, int i3, int i4, int i5, GravityDef gravity) {
        Intrinsics.checkNotNullParameter(gravity, "gravity");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = gravity;
    }
}
