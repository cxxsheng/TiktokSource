package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0y9M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1850650y9M {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1850650y9M) {
            return CheckNpe.checkEqual(((C1850650y9M) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("XrtcChatRoomTopBannerRefreshEvent:%s,%s", LIZ());
    }

    public C1850650y9M() {
        this(false, false);
    }

    public C1850650y9M(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
