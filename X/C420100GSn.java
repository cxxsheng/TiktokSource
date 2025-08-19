package X;

import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessRequest;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GSn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C420100GSn {
    public final Function0<AigcProcessRequest> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InpaintingSyncRequestResultInput:%s", this.LIZ);
    }

    public C420100GSn(Function0<AigcProcessRequest> reqParam) {
        Intrinsics.checkNotNullParameter(reqParam, "reqParam");
        this.LIZ = reqParam;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C420100GSn)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C420100GSn) obj).LIZ}, new Object[]{this.LIZ});
    }
}
