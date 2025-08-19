package X;

import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uen, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1716380uen {
    public final SessionInfo LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NewMessageTipsViewHideEvent:%s", this.LIZ);
    }

    public C1716380uen(SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.LIZ = sessionInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1716380uen)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1716380uen) obj).LIZ}, new Object[]{this.LIZ});
    }
}
