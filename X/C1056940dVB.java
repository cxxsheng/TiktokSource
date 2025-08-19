package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dVB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1056940dVB extends AbstractC1056950dVC {
    public final InterfaceC2238708j8<C21629419e5> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentPageTabEvent$SetOnInternalEventListener:%s", this.LIZ);
    }

    public C1056940dVB(InterfaceC2238708j8<C21629419e5> onInternalEventListener) {
        Intrinsics.checkNotNullParameter(onInternalEventListener, "onInternalEventListener");
        this.LIZ = onInternalEventListener;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1056940dVB)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1056940dVB) obj).LIZ}, new Object[]{this.LIZ});
    }
}
