package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uQc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1707590uQc {
    public final Message LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIStreamMessageEvent:%s", this.LIZ);
    }

    public C1707590uQc(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = message;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1707590uQc)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1707590uQc) obj).LIZ}, new Object[]{this.LIZ});
    }
}
