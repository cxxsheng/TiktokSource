package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.12pY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19916912pY extends AbstractC19916112pQ {
    public final float LIZJ;
    public final float LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19916912pY) {
            return CheckNpe.checkEqual(((C19916912pY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PathNode$RelativeReflectiveQuadTo:%s,%s", LIZ());
    }

    public C19916912pY(float f, float f2) {
        super(false, true, 1);
        this.LIZJ = f;
        this.LIZLLL = f2;
    }
}
