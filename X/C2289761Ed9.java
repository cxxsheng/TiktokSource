package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ed9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2289761Ed9 {
    public C2289631Ecw LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2289761Ed9) {
            return CheckNpe.checkEqual(((C2289761Ed9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FlexboxHelperExt$FlexlineCrossState:%s,%s,%s,%s", LIZ());
    }

    public C2289761Ed9(C2289631Ecw flexLine) {
        Intrinsics.checkNotNullParameter(flexLine, "flexLine");
        this.LIZ = flexLine;
        this.LIZIZ = 0;
        this.LIZJ = 0;
        this.LIZLLL = Integer.MIN_VALUE;
    }
}
