package X;

import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kdR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1331140kdR {
    public final Function1<Continuation<? super IExternalService>, Object> LIZ;
    public final Function1<Continuation<? super AsyncAVService>, Object> LIZIZ;
    public final C1331100kdN LIZJ;
    public final C1330680kch LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1331140kdR) {
            return CheckNpe.checkEqual(((C1331140kdR) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChallengeRecordManager$Scope:%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1331140kdR(Function1<? super Continuation<? super IExternalService>, ? extends Object> externalService, Function1<? super Continuation<? super AsyncAVService>, ? extends Object> asyncAVService, C1331100kdN params, C1330680kch state) {
        Intrinsics.checkNotNullParameter(externalService, "externalService");
        Intrinsics.checkNotNullParameter(asyncAVService, "asyncAVService");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = externalService;
        this.LIZIZ = asyncAVService;
        this.LIZJ = params;
        this.LIZLLL = state;
    }
}
