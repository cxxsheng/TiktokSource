package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dUz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1056820dUz extends AbstractC1056970dVE {
    public final InterfaceC1057810dWa LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentPageEvent$DisplayTitleChange:%s", this.LIZ);
    }

    public C1056820dUz(InterfaceC1057810dWa pageItem) {
        Intrinsics.checkNotNullParameter(pageItem, "pageItem");
        this.LIZ = pageItem;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1056820dUz)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1056820dUz) obj).LIZ}, new Object[]{this.LIZ});
    }
}
