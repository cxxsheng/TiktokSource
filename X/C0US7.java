package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0US7, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0US7 {
    public final JSONObject LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECAutoApplyCouponEvent:%s", this.LIZ);
    }

    public C0US7(JSONObject couponApply) {
        Intrinsics.checkNotNullParameter(couponApply, "couponApply");
        this.LIZ = couponApply;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0US7)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0US7) obj).LIZ}, new Object[]{this.LIZ});
    }
}
