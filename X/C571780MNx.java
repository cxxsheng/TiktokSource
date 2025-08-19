package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MNx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C571780MNx {
    public final Message LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OnceTextRecallEvent:%s", this.LIZ);
    }

    public C571780MNx(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = message;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C571780MNx)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C571780MNx) obj).LIZ}, new Object[]{this.LIZ});
    }
}
