package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Alg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2193131Alg {
    public static final /* synthetic */ int LJ = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2193131Alg) {
            return CheckNpe.checkEqual(((C2193131Alg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DiversionSongInfo:%s,%s,%s,%s", LIZ());
    }

    public C2193131Alg(String groupId, String mediaType, String groupPaymentLevel, boolean z) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(groupPaymentLevel, "groupPaymentLevel");
        this.LIZ = groupId;
        this.LIZIZ = mediaType;
        this.LIZJ = groupPaymentLevel;
        this.LIZLLL = z;
    }
}
