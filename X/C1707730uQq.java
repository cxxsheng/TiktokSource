package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uQq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1707730uQq {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1707730uQq) {
            return CheckNpe.checkEqual(((C1707730uQq) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FormatEvent$FormatSkillQuerySend:%s,%s,%s,%s", LIZ());
    }

    public C1707730uQq(String query, String conversationId, String messageMethod, String enterFrom) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(messageMethod, "messageMethod");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = query;
        this.LIZIZ = conversationId;
        this.LIZJ = messageMethod;
        this.LIZLLL = enterFrom;
    }
}
