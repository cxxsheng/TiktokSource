package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AR0, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AR0 {
    public final long LIZ;
    public final String LIZIZ;
    public final Function1<C07L9, Unit> LIZJ;
    public final CompositeDisposable LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0AR0) {
            return CheckNpe.checkEqual(((C0AR0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WatchLaterRequestParams:%s,%s,%s,%s,%s", LIZ());
    }

    public C0AR0(long j, String reqFrom, CompositeDisposable cd, String requestTag, Function1 onSuccess) {
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(cd, "cd");
        Intrinsics.checkNotNullParameter(requestTag, "requestTag");
        this.LIZ = j;
        this.LIZIZ = reqFrom;
        this.LIZJ = onSuccess;
        this.LIZLLL = cd;
        this.LJ = requestTag;
    }
}
