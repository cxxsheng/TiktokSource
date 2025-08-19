package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EsN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C382480EsN {
    public final String LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final long LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C382480EsN) {
            return CheckNpe.checkEqual(((C382480EsN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CloseFriendsRelationStatus:%s,%s,%s,%s", LIZ());
    }

    public C382480EsN() {
        this(0, 0L, "", false);
    }

    public C382480EsN(int i, long j, String uid, boolean z) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LIZ = uid;
        this.LIZIZ = z;
        this.LIZJ = i;
        this.LIZLLL = j;
    }
}
