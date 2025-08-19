package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V05, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V05 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public C0V05() {
        this(null, null, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0V05) {
            return CheckNpe.checkEqual(((C0V05) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LarkAuthCodeLoginRequest:%s,%s,%s", LIZ());
    }

    public C0V05(String authCode, String larkEmployeeLoginTicket, int i) {
        authCode = (i & 1) != 0 ? "" : authCode;
        larkEmployeeLoginTicket = (i & 2) != 0 ? "" : larkEmployeeLoginTicket;
        String verifyTicket = (i & 4) == 0 ? null : "";
        Intrinsics.checkNotNullParameter(authCode, "authCode");
        Intrinsics.checkNotNullParameter(larkEmployeeLoginTicket, "larkEmployeeLoginTicket");
        Intrinsics.checkNotNullParameter(verifyTicket, "verifyTicket");
        this.LIZ = authCode;
        this.LIZIZ = larkEmployeeLoginTicket;
        this.LIZJ = verifyTicket;
    }
}
