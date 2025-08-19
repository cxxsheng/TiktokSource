package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UYO, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UYO {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedPlayTimeDispatcher$Session:%s", this.LIZ);
    }

    public C0UYO(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = id;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UYO)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0UYO) obj).LIZ}, new Object[]{this.LIZ});
    }
}
