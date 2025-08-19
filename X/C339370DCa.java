package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DCa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C339370DCa {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C339370DCa) {
            return CheckNpe.checkEqual(((C339370DCa) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MemberShipData:%s,%s,%s,%s", LIZ());
    }

    public C339370DCa(int i, String buttonText, String joinUrl, String defaultButtonText) {
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        Intrinsics.checkNotNullParameter(joinUrl, "joinUrl");
        Intrinsics.checkNotNullParameter(defaultButtonText, "defaultButtonText");
        this.LIZ = i;
        this.LIZIZ = buttonText;
        this.LIZJ = joinUrl;
        this.LIZLLL = defaultButtonText;
    }
}
