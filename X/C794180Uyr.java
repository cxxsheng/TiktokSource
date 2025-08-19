package X;

import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uyr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C794180Uyr {
    public final String LIZ;
    public final int LIZIZ;
    public final Scene LIZJ;
    public final Step LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C794180Uyr) {
            return CheckNpe.checkEqual(((C794180Uyr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OverseasEmailSendCodeTransformer$Params:%s,%s,%s,%s", LIZ());
    }

    public C794180Uyr(String email, int i, Scene scene, Step step) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        this.LIZ = email;
        this.LIZIZ = i;
        this.LIZJ = scene;
        this.LIZLLL = step;
    }
}
