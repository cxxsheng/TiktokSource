package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cyE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1036510cyE {
    public final Aweme LIZ;
    public final Object LIZIZ;
    public String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1036510cyE) {
            return CheckNpe.checkEqual(((C1036510cyE) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PhotoEntranceParams:%s,%s", LIZ());
    }

    public C1036510cyE(Aweme aweme, InterfaceC1659530tB6 feedContext) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.LIZ = aweme;
        this.LIZIZ = feedContext;
    }
}
