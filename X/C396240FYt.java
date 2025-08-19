package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FYt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C396240FYt {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ClearMsgActionEvent:%s", this.LIZ);
    }

    public C396240FYt(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LIZ = conversationId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C396240FYt)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C396240FYt) obj).LIZ}, new Object[]{this.LIZ});
    }
}
