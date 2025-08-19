package X;

import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MQ2, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MQ2 {
    public final SessionInfo LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DeleteGreetMessageEvent:%s", this.LIZ);
    }

    public C0MQ2(SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.LIZ = sessionInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0MQ2)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0MQ2) obj).LIZ}, new Object[]{this.LIZ});
    }
}
