package X;

import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V03, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V03 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Scene LIZLLL;
    public final Step LJ;
    public final String LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0V03) {
            return CheckNpe.checkEqual(((C0V03) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BindSafeMobileRequestParams:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C0V03(String phoneNumber, String code, String ticket, Scene scene, Step step, String source) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(ticket, "ticket");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = phoneNumber;
        this.LIZIZ = code;
        this.LIZJ = ticket;
        this.LIZLLL = scene;
        this.LJ = step;
        this.LJFF = source;
    }
}
