package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lnq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C558030Lnq {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("QuitChatPageEvent:%s", this.LIZ);
    }

    public C558030Lnq(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LIZ = conversationId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C558030Lnq)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C558030Lnq) obj).LIZ}, new Object[]{this.LIZ});
    }
}
