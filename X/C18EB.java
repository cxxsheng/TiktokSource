package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18EB, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18EB {
    public final List<C18EA> LIZ;
    public final List<C18EA> LIZIZ;
    public final List<C18EA> LIZJ;
    public final List<C18EA> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C18EB) {
            return CheckNpe.checkEqual(((C18EB) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PublishBaseStrategy$Publishes:%s,%s,%s,%s", LIZ());
    }

    public C18EB(List<C18EA> events, List<C18EA> checkFailed, List<C18EA> clickPublish, List<C18EA> unClickPublish) {
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(checkFailed, "checkFailed");
        Intrinsics.checkNotNullParameter(clickPublish, "clickPublish");
        Intrinsics.checkNotNullParameter(unClickPublish, "unClickPublish");
        this.LIZ = events;
        this.LIZIZ = checkFailed;
        this.LIZJ = clickPublish;
        this.LIZLLL = unClickPublish;
    }
}
