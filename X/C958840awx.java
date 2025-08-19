package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0awx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C958840awx {
    public final float LIZ = 5.0f;
    public final float LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C958840awx) {
            return CheckNpe.checkEqual(((C958840awx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SuperEllipseAttr:%s,%s,%s", LIZ());
    }

    public C958840awx(float f, boolean z) {
        this.LIZIZ = f;
        this.LIZJ = z;
    }
}
