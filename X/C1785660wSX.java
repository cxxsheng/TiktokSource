package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wSX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1785660wSX {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1785660wSX) {
            return CheckNpe.checkEqual(((C1785660wSX) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UpsellInfoEntity:%s,%s", LIZ());
    }

    public C1785660wSX(String storKey, String response) {
        Intrinsics.checkNotNullParameter(storKey, "storKey");
        Intrinsics.checkNotNullParameter(response, "response");
        this.LIZ = storKey;
        this.LIZIZ = response;
    }
}
