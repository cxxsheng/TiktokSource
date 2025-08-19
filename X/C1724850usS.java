package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0usS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1724850usS {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1724850usS) {
            return CheckNpe.checkEqual(((C1724850usS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RemarkNameChangedModelStub:%s,%s,%s,%s", LIZ());
    }

    public C1724850usS(String uid, String secUid, String remarkName, String from) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(remarkName, "remarkName");
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = uid;
        this.LIZIZ = secUid;
        this.LIZJ = remarkName;
        this.LIZLLL = from;
    }
}
