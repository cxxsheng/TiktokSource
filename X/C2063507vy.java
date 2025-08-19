package X;

import com.ss.android.ugc.aweme.recuser.core.api.resp.RecommendList;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07vy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2063507vy extends AbstractC2063307vw {
    public final RecommendList LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecUserResponseState$Success:%s", this.LIZ);
    }

    public C2063507vy(RecommendList resp) {
        Intrinsics.checkNotNullParameter(resp, "resp");
        this.LIZ = resp;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2063507vy)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C2063507vy) obj).LIZ}, new Object[]{this.LIZ});
    }
}
