package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AX2, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AX2 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TransferRemindRequest:%s", this.LIZ);
    }

    public C1AX2(String orderNo) {
        Intrinsics.checkNotNullParameter(orderNo, "orderNo");
        this.LIZ = orderNo;
        this.LIZIZ = "1200007749";
        this.LIZJ = "800077499468";
        this.LIZLLL = "transfer_detail";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1AX2)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1AX2) obj).LIZ}, new Object[]{this.LIZ});
    }
}
