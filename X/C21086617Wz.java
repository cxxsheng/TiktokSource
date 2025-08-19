package X;

import com.bytedance.android.live.profit.fansclub.FansClubUserStatus;
import com.bytedance.android.live.profit.fansclub.GuardStatus;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Wz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21086617Wz {
    public final FansClubUserStatus LIZ;
    public final GuardStatus LIZIZ;

    public C21086617Wz() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21086617Wz) {
            return CheckNpe.checkEqual(((C21086617Wz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FansClubStatus:%s,%s", LIZ());
    }

    public /* synthetic */ C21086617Wz(int i) {
        this(FansClubUserStatus.Unknown, GuardStatus.NoGuard);
    }

    public C21086617Wz(FansClubUserStatus fansClubUserStatus, GuardStatus guardStatus) {
        Intrinsics.checkNotNullParameter(fansClubUserStatus, "fansClubUserStatus");
        Intrinsics.checkNotNullParameter(guardStatus, "guardStatus");
        this.LIZ = fansClubUserStatus;
        this.LIZIZ = guardStatus;
    }
}
