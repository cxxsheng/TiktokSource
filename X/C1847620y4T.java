package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y4T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1847620y4T {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final Message LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1847620y4T) {
            return CheckNpe.checkEqual(((C1847620y4T) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SendMessageResponseState:%s,%s,%s,%s", LIZ());
    }

    public C1847620y4T(Message message, String shareType, String conversationId, boolean z) {
        Intrinsics.checkNotNullParameter(shareType, "shareType");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = shareType;
        this.LIZIZ = conversationId;
        this.LIZJ = z;
        this.LIZLLL = message;
    }
}
