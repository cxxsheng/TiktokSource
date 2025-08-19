package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PAA, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PAA {
    public final String LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0PAA) {
            return CheckNpe.checkEqual(((C0PAA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoChorusMixConfig:%s,%s,%s", LIZ());
    }

    public C0PAA(String leadSingerRtcUid, boolean z, String subRoomID) {
        Intrinsics.checkNotNullParameter(leadSingerRtcUid, "leadSingerRtcUid");
        Intrinsics.checkNotNullParameter(subRoomID, "subRoomID");
        this.LIZ = leadSingerRtcUid;
        this.LIZIZ = z;
        this.LIZJ = subRoomID;
    }
}
