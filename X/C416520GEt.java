package X;

import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GEt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C416520GEt {
    public final AigcProcessTaskInfoResponse LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIGCRawImageListInput:%s", this.LIZ);
    }

    public C416520GEt(AigcProcessTaskInfoResponse queryResponse) {
        Intrinsics.checkNotNullParameter(queryResponse, "queryResponse");
        this.LIZ = queryResponse;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C416520GEt)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C416520GEt) obj).LIZ}, new Object[]{this.LIZ});
    }
}
