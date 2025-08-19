package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ctL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1033480ctL extends AbstractC1033500ctN {
    public final String LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1033480ctL) {
            return CheckNpe.checkEqual(((C1033480ctL) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CouponBottomVo:%s,%s", LIZIZ());
    }

    @Override // X.AbstractC1033500ctN
    public final int LIZ() {
        return this.LIZJ;
    }

    public C1033480ctL(String bottomDesText, boolean z) {
        Intrinsics.checkNotNullParameter(bottomDesText, "bottomDesText");
        this.LIZ = bottomDesText;
        this.LIZIZ = z;
        this.LIZJ = 3;
    }
}
