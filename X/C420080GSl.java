package X;

import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GSl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C420080GSl {
    public final Function1<String, Unit> LIZ;
    public final Function1<String, Unit> LIZIZ;
    public final Function3<String, AigcProcessResponse, C0R93, Unit> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C420080GSl) {
            return CheckNpe.checkEqual(((C420080GSl) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InpaintingSyncRequestResultOutput:%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C420080GSl(Function1<? super String, Unit> onLogId, Function1<? super String, Unit> onTaskId, Function3<? super String, ? super AigcProcessResponse, ? super C0R93, Unit> onResult) {
        Intrinsics.checkNotNullParameter(onLogId, "onLogId");
        Intrinsics.checkNotNullParameter(onTaskId, "onTaskId");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        this.LIZ = onLogId;
        this.LIZIZ = onTaskId;
        this.LIZJ = onResult;
    }
}
