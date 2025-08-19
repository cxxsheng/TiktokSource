package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VPT, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VPT {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0VPT) {
            return CheckNpe.checkEqual(((C0VPT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HistoryLoginUserInfo:%s,%s,%s,%s", LIZ());
    }

    public C0VPT() {
        this("", "", "", "");
    }

    public C0VPT(String userId, String secUid, String avatarUrl, String showName) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(avatarUrl, "avatarUrl");
        Intrinsics.checkNotNullParameter(showName, "showName");
        this.LIZ = userId;
        this.LIZIZ = secUid;
        this.LIZJ = avatarUrl;
        this.LIZLLL = showName;
    }
}
