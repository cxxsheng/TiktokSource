package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0GdK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C424110GdK {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public C424110GdK() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C424110GdK) {
            return CheckNpe.checkEqual(((C424110GdK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InspireRVAdapterViewConfig:%s,%s", LIZ());
    }

    public /* synthetic */ C424110GdK(int i) {
        this(true, false);
    }

    public C424110GdK(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
