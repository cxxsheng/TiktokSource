package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07oH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2015807oH {
    public final Aweme LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyRemoveCardDataByAwemeEvent:%s", this.LIZ);
    }

    public C2015807oH(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = aweme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2015807oH)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C2015807oH) obj).LIZ}, new Object[]{this.LIZ});
    }
}
