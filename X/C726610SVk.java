package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0SVk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C726610SVk {
    public final float LIZ;
    public final float LIZIZ;
    public float LIZJ;
    public float LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C726610SVk) {
            return CheckNpe.checkEqual(((C726610SVk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EditStickerLocationData:%s,%s,%s,%s", LIZ());
    }

    public C726610SVk() {
        this(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public C726610SVk(float f, float f2, float f3, float f4) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
    }
}
