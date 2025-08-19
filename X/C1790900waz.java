package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0waz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1790900waz {
    public static final /* synthetic */ int LIZJ = 0;
    public final boolean LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1790900waz) {
            return CheckNpe.checkEqual(((C1790900waz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PzEngineConfig:%s,%s", LIZ());
    }

    public C1790900waz(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
