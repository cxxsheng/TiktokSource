package X;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0klC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1335950klC extends AbstractC1335980klF {
    public final BaseResponse LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TrendsCollectResultBasic:%s", this.LIZ);
    }

    public C1335950klC(BaseResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        this.LIZ = response;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1335950klC)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1335950klC) obj).LIZ}, new Object[]{this.LIZ});
    }
}
