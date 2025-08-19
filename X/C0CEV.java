package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CEV, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CEV {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0CEV) {
            return CheckNpe.checkEqual(((C0CEV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RtsLinkTypeEvent:%s,%s,%s,%s", LIZ());
    }

    public C0CEV(int i, String uid, String interactId, boolean z) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        this.LIZ = uid;
        this.LIZIZ = interactId;
        this.LIZJ = i;
        this.LIZLLL = z;
    }
}
