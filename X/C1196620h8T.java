package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h8T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1196620h8T {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1196620h8T) {
            return CheckNpe.checkEqual(((C1196620h8T) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeelGoodCoreParams:%s,%s", LIZ());
    }

    public C1196620h8T(String searchId, String searchKeyword) {
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        Intrinsics.checkNotNullParameter(searchKeyword, "searchKeyword");
        this.LIZ = searchId;
        this.LIZIZ = searchKeyword;
    }
}
