package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yAL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1851260yAL {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1851260yAL) {
            return CheckNpe.checkEqual(((C1851260yAL) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BlockChangedModelStub:%s,%s,%s,%s", LIZ());
    }

    public C1851260yAL(String uid, String secUid, int i, String from) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = uid;
        this.LIZIZ = secUid;
        this.LIZJ = i;
        this.LIZLLL = from;
    }
}
