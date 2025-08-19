package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bkh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C989680bkh {
    public static final /* synthetic */ int LJ = 0;
    public final int LIZ;
    public final int LIZIZ;
    public final C989620bkb LIZJ;
    public final boolean LIZLLL;

    public /* synthetic */ C989680bkh() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C989680bkh) {
            return CheckNpe.checkEqual(((C989680bkh) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyRefreshStruct:%s,%s,%s,%s", LIZ());
    }

    public C989680bkh(int i, int i2, C989620bkb refreshStruct, boolean z) {
        Intrinsics.checkNotNullParameter(refreshStruct, "refreshStruct");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = refreshStruct;
        this.LIZLLL = z;
    }
}
