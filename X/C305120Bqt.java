package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bqt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C305120Bqt {
    public final boolean LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C305120Bqt) {
            return CheckNpe.checkEqual(((C305120Bqt) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TwiceAccountConfirmResult:%s,%s", LIZ());
    }

    public C305120Bqt() {
        this(false, "");
    }

    public C305120Bqt(boolean z, String smsCodeKey) {
        Intrinsics.checkNotNullParameter(smsCodeKey, "smsCodeKey");
        this.LIZ = z;
        this.LIZIZ = smsCodeKey;
    }
}
