package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0rax, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1598680rax implements InterfaceC775090ULw {
    public final long a;
    public final long b;
    public final long c;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1598680rax() {
        long j = 0;
        this(j, j, j, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), Long.valueOf(this.c)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1598680rax) {
            return CheckNpe.checkEqual(((C1598680rax) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DanmakuStat:%s,%s,%s", LIZ());
    }

    public C1598680rax(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    public /* synthetic */ C1598680rax(long j, long j2, long j3, int i) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? 0L : j2, (i & 4) != 0 ? 0L : j3);
    }
}
