package X;

import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bi5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C988060bi5 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C988060bi5) {
            return CheckNpe.checkEqual(((C988060bi5) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyEnterStatus:%s,%s,%s,%s", LIZJ());
    }

    public C988060bi5() {
        this("", "", "", "");
    }

    public final String LIZ() {
        if (IMExtensionsKt.isNonNullOrEmpty(this.LIZJ)) {
            return this.LIZJ;
        }
        return this.LIZ;
    }

    public final String LIZIZ() {
        if (IMExtensionsKt.isNonNullOrEmpty(this.LIZLLL)) {
            return this.LIZLLL;
        }
        return this.LIZIZ;
    }

    public C988060bi5(String enterFrom, String enterMethod, String schemaEnterFrom, String schemaEnterMethod) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(schemaEnterFrom, "schemaEnterFrom");
        Intrinsics.checkNotNullParameter(schemaEnterMethod, "schemaEnterMethod");
        this.LIZ = enterFrom;
        this.LIZIZ = enterMethod;
        this.LIZJ = schemaEnterFrom;
        this.LIZLLL = schemaEnterMethod;
    }
}
