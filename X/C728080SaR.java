package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SaR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C728080SaR extends AbstractC727990SaI {
    public final C1371380lgL LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MobClickEvent$FontClickEvent:%s", this.LIZ);
    }

    public C728080SaR(C1371380lgL textFontStyleData) {
        Intrinsics.checkNotNullParameter(textFontStyleData, "textFontStyleData");
        this.LIZ = textFontStyleData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C728080SaR)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C728080SaR) obj).LIZ}, new Object[]{this.LIZ});
    }
}
