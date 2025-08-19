package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dV2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1056850dV2 extends AbstractC1056970dVE {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentPageEvent$OnNestLayoutDismiss:%s", this.LIZ);
    }

    public C1056850dV2(String clickType) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        this.LIZ = clickType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1056850dV2)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1056850dV2) obj).LIZ}, new Object[]{this.LIZ});
    }
}
