package X;

import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V0v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C795100V0v {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final Scene LIZLLL;
    public final Step LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C795100V0v) {
            return CheckNpe.checkEqual(((C795100V0v) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OverseasEmailCheckCodeTransformer$Params:%s,%s,%s,%s,%s", LIZ());
    }

    public C795100V0v(String email, String code, Scene scene, Step step) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        this.LIZ = email;
        this.LIZIZ = code;
        this.LIZJ = 4;
        this.LIZLLL = scene;
        this.LJ = step;
    }
}
