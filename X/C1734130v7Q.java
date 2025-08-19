package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v7Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1734130v7Q {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RedPacketMsgUpdateEvent:%s", this.LIZ);
    }

    public C1734130v7Q(String clientMsgId) {
        Intrinsics.checkNotNullParameter(clientMsgId, "clientMsgId");
        this.LIZ = clientMsgId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1734130v7Q)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1734130v7Q) obj).LIZ}, new Object[]{this.LIZ});
    }
}
