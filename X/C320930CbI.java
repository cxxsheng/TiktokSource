package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CbI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320930CbI {
    public final float LIZ;
    public final int LIZIZ;
    public final C0CVZ LIZJ;
    public final C0CVZ LIZLLL;
    public final C0CVZ LJ;
    public final int LJFF;
    public final int LJI;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, this.LJ, Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C320930CbI) {
            return CheckNpe.checkEqual(((C320930CbI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnchorUI:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C320930CbI(float f, int i, C0CVZ mainItem, C0CVZ subItem, C0CVZ secondLineItem, int i2) {
        Intrinsics.checkNotNullParameter(mainItem, "mainItem");
        Intrinsics.checkNotNullParameter(subItem, "subItem");
        Intrinsics.checkNotNullParameter(secondLineItem, "secondLineItem");
        this.LIZ = f;
        this.LIZIZ = i;
        this.LIZJ = mainItem;
        this.LIZLLL = subItem;
        this.LJ = secondLineItem;
        this.LJFF = 10;
        this.LJI = i2;
    }
}
