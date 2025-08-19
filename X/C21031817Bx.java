package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Bx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21031817Bx {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21031817Bx) {
            return CheckNpe.checkEqual(((C21031817Bx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RevCustomPkBg:%s,%s,%s,%s", LIZ());
    }

    public C21031817Bx(String topBgUrl, String bottomBgUrl, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(topBgUrl, "topBgUrl");
        Intrinsics.checkNotNullParameter(bottomBgUrl, "bottomBgUrl");
        this.LIZ = topBgUrl;
        this.LIZIZ = bottomBgUrl;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }
}
