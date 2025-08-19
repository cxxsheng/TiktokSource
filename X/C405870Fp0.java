package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fp0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405870Fp0 {
    public final String LIZ;
    public final Number LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C405870Fp0) {
            return CheckNpe.checkEqual(((C405870Fp0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CloseCToBMigratingAuthorizationTipsEvent:%s,%s", LIZ());
    }

    public C405870Fp0(String conversationShort, Number apiCode) {
        Intrinsics.checkNotNullParameter(conversationShort, "conversationShort");
        Intrinsics.checkNotNullParameter(apiCode, "apiCode");
        this.LIZ = conversationShort;
        this.LIZIZ = apiCode;
    }
}
