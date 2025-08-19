package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oJd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1472620oJd {
    public final List<C2423709Uy> LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1472620oJd) {
            return CheckNpe.checkEqual(((C1472620oJd) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Comment:%s,%s,%s,%s,%s", LIZ());
    }

    public C1472620oJd(List<C2423709Uy> toUsers, String secNickname, String secAvatarURL, String content, String timestamp) {
        Intrinsics.checkNotNullParameter(toUsers, "toUsers");
        Intrinsics.checkNotNullParameter(secNickname, "secNickname");
        Intrinsics.checkNotNullParameter(secAvatarURL, "secAvatarURL");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        this.LIZ = toUsers;
        this.LIZIZ = secNickname;
        this.LIZJ = secAvatarURL;
        this.LIZLLL = content;
        this.LJ = timestamp;
    }
}
