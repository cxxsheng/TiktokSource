package X;

import com.ss.android.ugc.aweme.aigc.LocalAigcProcessResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GEr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C416500GEr {
    public final LocalAigcProcessResponse LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AigcUpdateDraftInput:%s", this.LIZ);
    }

    public C416500GEr(LocalAigcProcessResponse result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZ = result;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C416500GEr)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C416500GEr) obj).LIZ}, new Object[]{this.LIZ});
    }
}
