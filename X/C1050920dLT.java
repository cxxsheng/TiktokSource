package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dLT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1050920dLT {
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
        if (obj instanceof C1050920dLT) {
            return CheckNpe.checkEqual(((C1050920dLT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BlockChangedModel:%s,%s,%s,%s", LIZ());
    }

    public C1050920dLT(String uid, String secUid, int i, String from) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = uid;
        this.LIZIZ = secUid;
        this.LIZJ = i;
        this.LIZLLL = from;
    }
}
