package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AWz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2185101AWz {
    public final long LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2185101AWz) {
            return CheckNpe.checkEqual(((C2185101AWz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TransferSendRequest:%s,%s,%s,%s,%s", LIZ());
    }

    public C2185101AWz(long j, long j2, long j3, String title, String clientMsgId) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(clientMsgId, "clientMsgId");
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = title;
        this.LJ = clientMsgId;
        this.LJFF = "";
        this.LJI = "";
        this.LJII = "";
    }
}
