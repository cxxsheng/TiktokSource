package X;

import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.shortvideo.payment.model.PaymentChargePermissionResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TGR, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TGR implements QModel {
    public final PaymentChargePermissionResponse a;
    public final HashMap<String, String> b;
    public final boolean c;

    public final Object[] LIZ() {
        return new Object[]{this.a, this.b, Boolean.valueOf(this.c)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0TGR) {
            return CheckNpe.checkEqual(((C0TGR) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PaymentQuelificationVerificationEnterParam:%s,%s,%s", LIZ());
    }

    public C0TGR(PaymentChargePermissionResponse data, HashMap<String, String> mobParams, boolean z) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.a = data;
        this.b = mobParams;
        this.c = z;
    }
}
