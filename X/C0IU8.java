package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IU8, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IU8 {
    public static final /* synthetic */ int LIZLLL = 0;
    public final boolean LIZ;
    public final List<Integer> LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0IU8) {
            return CheckNpe.checkEqual(((C0IU8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CheckLiveGuidePermissionModel:%s,%s,%s", LIZ());
    }

    public C0IU8(boolean z, List<Integer> banReasons, int i) {
        Intrinsics.checkNotNullParameter(banReasons, "banReasons");
        this.LIZ = z;
        this.LIZIZ = banReasons;
        this.LIZJ = i;
    }
}
