package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M4A, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M4A {
    public final Aweme LIZ;
    public final C0M43 LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0M4A) {
            return CheckNpe.checkEqual(((C0M4A) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedItemParam:%s,%s", LIZ());
    }

    public C0M4A(Aweme aweme, C0M43 feedVM) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedVM, "feedVM");
        this.LIZ = aweme;
        this.LIZIZ = feedVM;
    }
}
