package X;

import android.net.Uri;
import com.bytedance.android.shopping.api.anchorv3.PdpCustomizableParams;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CgD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C323980CgD {
    public static final C317630CQk LIZJ = new Object() { // from class: X.0CQk
    };
    public final Uri LIZ;
    public final PdpCustomizableParams LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C323980CgD) {
            return CheckNpe.checkEqual(((C323980CgD) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PdpStarterParamSnapshot:%s,%s", LIZ());
    }

    public C323980CgD(Uri uri, PdpCustomizableParams pdpParams) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(pdpParams, "pdpParams");
        this.LIZ = uri;
        this.LIZIZ = pdpParams;
    }
}
