package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07pE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2021707pE {
    public final float LIZ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2021707pE) {
            return CheckNpe.checkEqual(((C2021707pE) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScoreConfig:%s", LIZ());
    }

    public C2021707pE() {
        this(18.0f);
    }

    public C2021707pE(float f) {
        this.LIZ = f;
    }
}
