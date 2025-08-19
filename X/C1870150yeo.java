package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0yeo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1870150yeo {
    public final boolean LIZ;
    public final int LIZIZ;

    public C1870150yeo() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1870150yeo) {
            return CheckNpe.checkEqual(((C1870150yeo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ViewTreeOptions:%s,%s", LIZ());
    }

    public /* synthetic */ C1870150yeo(int i) {
        this(false, 1);
    }

    public C1870150yeo(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
