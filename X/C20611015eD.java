package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.15eD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20611015eD {
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final float LJFF;

    public C20611015eD() {
        this(0);
    }

    public final Object[] LIZIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ), Float.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20611015eD) {
            return CheckNpe.checkEqual(((C20611015eD) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CornerExtensionsOperationsPopupWindow$OffSet:%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public /* synthetic */ C20611015eD(int i) {
        this(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
    }

    public static C20611015eD LIZ(C20611015eD c20611015eD, float f) {
        float f2 = c20611015eD.LIZIZ;
        float f3 = c20611015eD.LIZJ;
        float f4 = c20611015eD.LIZLLL;
        float f5 = c20611015eD.LJ;
        float f6 = c20611015eD.LJFF;
        c20611015eD.getClass();
        return new C20611015eD(f, f2, f3, f4, f5, f6);
    }

    public C20611015eD(float f, float f2, float f3, float f4, float f5, float f6) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
        this.LJ = f5;
        this.LJFF = f6;
    }
}
