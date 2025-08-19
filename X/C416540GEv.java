package X;

import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GEv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C416540GEv {
    public final AigcProcessTaskInfoResponse LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIGCDownloadResourceInput:%s", this.LIZ);
    }

    public C416540GEv(AigcProcessTaskInfoResponse queryResponse) {
        Intrinsics.checkNotNullParameter(queryResponse, "queryResponse");
        this.LIZ = queryResponse;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C416540GEv)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C416540GEv) obj).LIZ}, new Object[]{this.LIZ});
    }
}
