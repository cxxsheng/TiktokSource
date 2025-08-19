package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0gma, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1183050gma {
    public final int LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1183050gma) {
            return CheckNpe.checkEqual(((C1183050gma) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchResultSceneKey:%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public C1183050gma(int i) {
        this.LIZ = i;
    }
}
