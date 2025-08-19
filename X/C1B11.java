package X;

import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B11, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B11 {
    public final List<C2Model> LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1B11) {
            return CheckNpe.checkEqual(((C1B11) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedData:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1B11(List<? extends C2Model> feed, boolean z) {
        Intrinsics.checkNotNullParameter(feed, "feed");
        this.LIZ = feed;
        this.LIZIZ = z;
    }
}
