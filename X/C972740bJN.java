package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bJN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C972740bJN implements Comparable<C972740bJN> {
    public static final /* synthetic */ int d = 0;
    public final int a;
    public final int b;
    public final int c;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C972740bJN) {
            return CheckNpe.checkEqual(((C972740bJN) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SemVer:%s,%s,%s", LIZIZ());
    }

    @Override // java.lang.Comparable
    public final int compareTo(C972740bJN c972740bJN) {
        C972740bJN other = c972740bJN;
        Intrinsics.checkNotNullParameter(other, "other");
        int i = this.a;
        int i2 = other.a;
        if (i == i2 && (i = this.b) == (i2 = other.b)) {
            return this.c - other.c;
        }
        return i - i2;
    }

    public C972740bJN(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
