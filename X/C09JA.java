package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09JA, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09JA {
    public final String LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C09JA) {
            return CheckNpe.checkEqual(((C09JA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CollectEvent:%s,%s", LIZ());
    }

    public C09JA(String albumId, boolean z) {
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        this.LIZ = albumId;
        this.LIZIZ = z;
    }
}
