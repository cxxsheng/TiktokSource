package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.062K, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C062K {
    public float LIZ;
    public float LIZIZ;
    public float LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C062K) {
            return CheckNpe.checkEqual(((C062K) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ZoomModel:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C062K() {
        this(1.0f);
    }

    public C062K(float f) {
        this.LIZ = 1.0f;
        this.LIZIZ = 1.0f;
        this.LIZJ = f;
    }
}
