package X;

import com.ss.android.ugc.aweme.account.model.LoginPageInteractionAction;
import com.ss.android.ugc.aweme.account.model.LoginPageInteractionTiming;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VGx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C799280VGx {
    public final LoginPageInteractionAction LIZ;
    public final LoginPageInteractionTiming LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C799280VGx) {
            return CheckNpe.checkEqual(((C799280VGx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LoginPageInteractionResult:%s,%s", LIZ());
    }

    public C799280VGx(LoginPageInteractionAction action, LoginPageInteractionTiming type) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = action;
        this.LIZIZ = type;
    }
}
