package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eg9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C374900Eg9 {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C374900Eg9) {
            return CheckNpe.checkEqual(((C374900Eg9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MentionDetailFeedViewModel$MentionPrivacyRequestPayLoad:%s,%s,%s", LIZ());
    }

    public C374900Eg9(String aid, int i, String secUserId) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(secUserId, "secUserId");
        this.LIZ = aid;
        this.LIZIZ = i;
        this.LIZJ = secUserId;
    }
}
