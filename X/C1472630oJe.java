package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oJe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1472630oJe {
    public final List<C2423709Uy> LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1472630oJe) {
            return CheckNpe.checkEqual(((C1472630oJe) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FollowAction:%s,%s,%s,%s,%s", LIZ());
    }

    public C1472630oJe(int i, String secNickname, String secAvatarURL, String timestamp, List toUsers) {
        Intrinsics.checkNotNullParameter(toUsers, "toUsers");
        Intrinsics.checkNotNullParameter(secNickname, "secNickname");
        Intrinsics.checkNotNullParameter(secAvatarURL, "secAvatarURL");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        this.LIZ = toUsers;
        this.LIZIZ = secNickname;
        this.LIZJ = secAvatarURL;
        this.LIZLLL = i;
        this.LJ = timestamp;
    }
}
