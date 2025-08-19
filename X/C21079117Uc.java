package X;

import com.bytedance.android.live.profit.lottery.ICheckUserRightResult;
import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Uc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21079117Uc {
    public final JsonObject LIZ;
    public final ICheckUserRightResult LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21079117Uc) {
            return CheckNpe.checkEqual(((C21079117Uc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LotteryApiDataSource$LotteryResult:%s,%s", LIZ());
    }

    public C21079117Uc(JsonObject rawResponse, ICheckUserRightResult response) {
        Intrinsics.checkNotNullParameter(rawResponse, "rawResponse");
        Intrinsics.checkNotNullParameter(response, "response");
        this.LIZ = rawResponse;
        this.LIZIZ = response;
    }
}
