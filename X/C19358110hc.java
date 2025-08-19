package X;

import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10hc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19358110hc implements InterfaceC1406270mac {
    public final User LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecommendMateNegativeData:%s", this.LIZ);
    }

    public C19358110hc(User recommendUser) {
        Intrinsics.checkNotNullParameter(recommendUser, "recommendUser");
        this.LIZ = recommendUser;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19358110hc)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C19358110hc) obj).LIZ}, new Object[]{this.LIZ});
    }
}
