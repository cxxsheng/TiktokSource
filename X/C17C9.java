package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17C9, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17C9 {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C17C9) {
            return CheckNpe.checkEqual(((C17C9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RevCustomMultiBg:%s,%s,%s", LIZ());
    }

    public C17C9(String topBgUrl, String bottomBgUrl, boolean z) {
        Intrinsics.checkNotNullParameter(topBgUrl, "topBgUrl");
        Intrinsics.checkNotNullParameter(bottomBgUrl, "bottomBgUrl");
        this.LIZ = topBgUrl;
        this.LIZIZ = bottomBgUrl;
        this.LIZJ = z;
    }
}
