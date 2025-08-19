package X;

import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uZ6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1712850uZ6 {
    public final SessionInfo LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GreetingEmojiBarDismissEvent:%s", this.LIZ);
    }

    public C1712850uZ6(SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.LIZ = sessionInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1712850uZ6)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1712850uZ6) obj).LIZ}, new Object[]{this.LIZ});
    }
}
