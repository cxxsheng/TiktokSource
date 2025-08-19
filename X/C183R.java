package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import io.reactivex.disposables.Disposable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.183R, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C183R {
    public final C1627510sLS LIZ;
    public final Disposable LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C183R) {
            return CheckNpe.checkEqual(((C183R) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SharedDataContextStore$Entry:%s,%s", LIZ());
    }

    public C183R(C1627510sLS dataContext, Disposable subscription) {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        Intrinsics.checkNotNullParameter(subscription, "subscription");
        this.LIZ = dataContext;
        this.LIZIZ = subscription;
    }
}
