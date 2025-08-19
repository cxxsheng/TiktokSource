package X;

import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fv0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409590Fv0 {
    public final Function2<Integer, AigcProcessTaskInfoResponse, Unit> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIGCQueryOutPut:%s", this.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C409590Fv0(Function2<? super Integer, ? super AigcProcessTaskInfoResponse, Unit> onFinish) {
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        this.LIZ = onFinish;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C409590Fv0)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C409590Fv0) obj).LIZ}, new Object[]{this.LIZ});
    }
}
