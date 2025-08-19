package X;

import com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0oN5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1474760oN5<R> {
    public final int LIZ;
    public final BaseOpenMethod<R> LIZIZ;
    public final Function1<JSONObject, Unit> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1474760oN5) {
            return CheckNpe.checkEqual(((C1474760oN5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DoubleBallLoadingEvent:%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1474760oN5(int i, BaseOpenMethod<R> callMethod, Function1<? super JSONObject, Unit> returnCallWithResult) {
        Intrinsics.checkNotNullParameter(callMethod, "callMethod");
        Intrinsics.checkNotNullParameter(returnCallWithResult, "returnCallWithResult");
        this.LIZ = i;
        this.LIZIZ = callMethod;
        this.LIZJ = returnCallWithResult;
    }
}
