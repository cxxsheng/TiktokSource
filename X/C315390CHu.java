package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CHu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C315390CHu {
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
        if (obj instanceof C315390CHu) {
            return CheckNpe.checkEqual(((C315390CHu) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RtsSilenceEvent:%s,%s,%s,%s", LIZ());
    }

    public C315390CHu(int i, String uid, String interactId, boolean z) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        this.LIZ = uid;
        this.LIZIZ = interactId;
        this.LIZJ = i;
        this.LIZLLL = z;
    }
}
