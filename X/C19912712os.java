package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12os, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19912712os {

    @SerializedName("in_room")
    public final boolean LIZ;

    @SerializedName("charge_reason")
    public final String LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19912712os) {
            return CheckNpe.checkEqual(((C19912712os) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OpenRechargeDialogParams:%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public C19912712os(boolean z, String chargeReason) {
        Intrinsics.checkNotNullParameter(chargeReason, "chargeReason");
        this.LIZ = z;
        this.LIZIZ = chargeReason;
    }
}
