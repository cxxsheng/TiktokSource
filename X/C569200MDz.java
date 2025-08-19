package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MDz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C569200MDz {
    public final List<Aweme> LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C569200MDz) {
            return CheckNpe.checkEqual(((C569200MDz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("C2FeedResponse:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C569200MDz(List<? extends Aweme> items, boolean z) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.LIZ = items;
        this.LIZIZ = z;
    }
}
