package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qOD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1552340qOD implements Comparable<C1552340qOD> {
    public final long a;
    public final C1103410ei8 b;

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.a), this.b};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1552340qOD) {
            return CheckNpe.checkEqual(((C1552340qOD) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AbsMixHandler$SubPerf:%s,%s", LIZIZ());
    }

    @Override // java.lang.Comparable
    public final int compareTo(C1552340qOD c1552340qOD) {
        C1552340qOD other = c1552340qOD;
        Intrinsics.checkNotNullParameter(other, "other");
        return ((int) other.a) - ((int) this.a);
    }

    public C1552340qOD(long j, C1103410ei8 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = j;
        this.b = data;
    }
}
