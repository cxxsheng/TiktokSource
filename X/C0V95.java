package X;

import com.ss.android.ugc.aweme.account.business.qrcode.QrCodeStatus;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V95, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V95 implements C0V3H {
    public final QrCodeStatus LIZ;

    public C0V95() {
        this(0);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AccountQrCodeUIState:%s", this.LIZ);
    }

    public /* synthetic */ C0V95(int i) {
        this(QrCodeStatus.FAILED);
    }

    public C0V95(QrCodeStatus qrCodeStatus) {
        Intrinsics.checkNotNullParameter(qrCodeStatus, "qrCodeStatus");
        this.LIZ = qrCodeStatus;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0V95)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0V95) obj).LIZ}, new Object[]{this.LIZ});
    }
}
