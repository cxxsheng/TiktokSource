package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jjy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C504670Jjy {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TransferMsgUpdateEvent:%s", this.LIZ);
    }

    public C504670Jjy(String clientMsgId) {
        Intrinsics.checkNotNullParameter(clientMsgId, "clientMsgId");
        this.LIZ = clientMsgId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C504670Jjy)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C504670Jjy) obj).LIZ}, new Object[]{this.LIZ});
    }
}
