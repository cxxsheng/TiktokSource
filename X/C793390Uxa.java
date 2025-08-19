package X;

import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uxa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C793390Uxa {
    public final String LIZ;
    public final String LIZIZ;
    public final Step LIZJ;
    public final Scene LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C793390Uxa) {
            return CheckNpe.checkEqual(((C793390Uxa) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OverseasEmailQuickLoginTransformer$Params:%s,%s,%s,%s", LIZ());
    }

    public C793390Uxa(Scene scene, Step step, String email, String code) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = email;
        this.LIZIZ = code;
        this.LIZJ = step;
        this.LIZLLL = scene;
    }
}
