package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CwO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2250731CwO {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2250731CwO) {
            return CheckNpe.checkEqual(((C2250731CwO) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OpenJoinGroupParam:%s,%s,%s,%s,%s", LIZ());
    }

    public C2250731CwO(String clientKey, String openId, String groupId, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        Intrinsics.checkNotNullParameter(openId, "openId");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        this.LIZ = clientKey;
        this.LIZIZ = openId;
        this.LIZJ = groupId;
        this.LIZLLL = z;
        this.LJ = z2;
    }
}
