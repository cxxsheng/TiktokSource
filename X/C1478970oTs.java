package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0oTs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1478970oTs {
    public final float LIZ;
    public final float LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1478970oTs) {
            return CheckNpe.checkEqual(((C1478970oTs) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Vec2f:%s,%s", LIZ());
    }

    public C1478970oTs() {
        this(0.0f, 0.0f);
    }

    public final Float LIZIZ() {
        return Float.valueOf(this.LIZ);
    }

    public final Float LIZJ() {
        return Float.valueOf(this.LIZIZ);
    }

    public C1478970oTs(float f, float f2) {
        this.LIZ = f;
        this.LIZIZ = f2;
    }
}
