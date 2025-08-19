package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uma, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C786570Uma {
    public final Object LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WxPayCallbackEvent:%s", this.LIZ);
    }

    public C786570Uma(Object resp) {
        Intrinsics.checkNotNullParameter(resp, "resp");
        this.LIZ = resp;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C786570Uma)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C786570Uma) obj).LIZ}, new Object[]{this.LIZ});
    }
}
