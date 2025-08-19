package X;

import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V0N, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V0N {
    public final String LIZ;
    public final String LIZIZ;
    public final Scene LIZJ;
    public final Step LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0V0N) {
            return CheckNpe.checkEqual(((C0V0N) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OverseasEmailTicketResetPasswordTransformer$Params:%s,%s,%s,%s", LIZ());
    }

    public C0V0N(Scene scene, Step step, String password, String ticket) {
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(ticket, "ticket");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        this.LIZ = password;
        this.LIZIZ = ticket;
        this.LIZJ = scene;
        this.LIZLLL = step;
    }
}
