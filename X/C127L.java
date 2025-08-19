package X;

import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.127L, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C127L extends AnonymousClass1285 {
    public final IXPlayApiForLive.IQueueToken LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("QueueState$Ready:%s", this.LIZ);
    }

    public C127L(IXPlayApiForLive.IQueueToken token) {
        Intrinsics.checkNotNullParameter(token, "token");
        this.LIZ = token;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C127L)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C127L) obj).LIZ}, new Object[]{this.LIZ});
    }
}
