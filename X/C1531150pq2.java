package X;

import com.bytedance.iesgurd.IESGurdResFrom;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.InputStream;
import java.util.Objects;

/* renamed from: X.0pq2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1531150pq2 {
    public final C1531160pq3 LIZ;
    public final IESGurdResFrom LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public InputStream LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1531150pq2() {
        this((C1531160pq3) null, (IESGurdResFrom) (0 == true ? 1 : 0), 0L, (String) (0 == true ? 1 : 0), 31);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ), this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1531150pq2) {
            return CheckNpe.checkEqual(((C1531150pq2) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IESGurdResData:%s,%s,%s,%s,%s", LIZ());
    }

    public C1531150pq2(C1531160pq3 c1531160pq3, IESGurdResFrom iESGurdResFrom, long j, String str, InputStream inputStream) {
        this.LIZ = c1531160pq3;
        this.LIZIZ = iESGurdResFrom;
        this.LIZJ = j;
        this.LIZLLL = str;
        this.LJ = inputStream;
    }

    public /* synthetic */ C1531150pq2(C1531160pq3 c1531160pq3, IESGurdResFrom iESGurdResFrom, long j, String str, int i) {
        this((i & 1) != 0 ? null : c1531160pq3, (i & 2) != 0 ? IESGurdResFrom.NONE : iESGurdResFrom, (i & 4) != 0 ? 0L : j, (i & 8) != 0 ? null : str, (InputStream) null);
    }
}
