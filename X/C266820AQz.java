package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AQz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266820AQz {
    public final long LIZ;
    public final Function1<List<C07N2>, Unit> LIZIZ;
    public final CompositeDisposable LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C266820AQz) {
            return CheckNpe.checkEqual(((C266820AQz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LLPanelRequestParams:%s,%s,%s,%s", LIZ());
    }

    public C266820AQz(long j, CompositeDisposable cd, String requestTag, Function1 onSuccess) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(cd, "cd");
        Intrinsics.checkNotNullParameter(requestTag, "requestTag");
        this.LIZ = j;
        this.LIZIZ = onSuccess;
        this.LIZJ = cd;
        this.LIZLLL = requestTag;
    }
}
