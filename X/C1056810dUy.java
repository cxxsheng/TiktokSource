package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dUy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1056810dUy extends AbstractC1056870dV4 {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PageStateEvent$OnHide:%s", this.LIZ);
    }

    public C1056810dUy(String closeType) {
        Intrinsics.checkNotNullParameter(closeType, "closeType");
        this.LIZ = closeType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1056810dUy)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1056810dUy) obj).LIZ}, new Object[]{this.LIZ});
    }
}
