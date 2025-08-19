package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bFb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970400bFb {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InitSelectedMsgChangeEvent:%s", this.LIZ);
    }

    public C970400bFb(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LIZ = conversationId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C970400bFb)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C970400bFb) obj).LIZ}, new Object[]{this.LIZ});
    }
}
