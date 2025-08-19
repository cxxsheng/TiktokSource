package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uVI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1710490uVI {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1710490uVI) {
            return CheckNpe.checkEqual(((C1710490uVI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AtChatBotEvent:%s,%s", LIZ());
    }

    public C1710490uVI(String conversationId, String botId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(botId, "botId");
        this.LIZ = conversationId;
        this.LIZIZ = botId;
    }
}
