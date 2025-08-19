package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.openplatform.api.model.AuthJsbType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LJS, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LJS {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Bundle LIZLLL;
    public final AuthJsbType LJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0LJS) {
            return CheckNpe.checkEqual(((C0LJS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VerifiedExchangeParams:%s,%s,%s,%s,%s", LIZ());
    }

    public C0LJS(boolean z, String clientKey, Bundle authBundle, AuthJsbType authJsbType) {
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        Intrinsics.checkNotNullParameter(authBundle, "authBundle");
        Intrinsics.checkNotNullParameter(authJsbType, "authJsbType");
        this.LIZ = z;
        this.LIZIZ = "cloud_game";
        this.LIZJ = clientKey;
        this.LIZLLL = authBundle;
        this.LJ = authJsbType;
    }
}
