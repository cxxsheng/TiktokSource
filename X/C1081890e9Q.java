package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e9Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1081890e9Q {
    public final String LIZ;
    public final String LIZIZ;
    public int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1081890e9Q) {
            return CheckNpe.checkEqual(((C1081890e9Q) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GroupShowInfo:%s,%s,%s", LIZ());
    }

    public C1081890e9Q() {
        this("", "", 0);
    }

    public C1081890e9Q(String uidFirst, String uidSecond, int i) {
        Intrinsics.checkNotNullParameter(uidFirst, "uidFirst");
        Intrinsics.checkNotNullParameter(uidSecond, "uidSecond");
        this.LIZ = uidFirst;
        this.LIZIZ = uidSecond;
        this.LIZJ = i;
    }
}
