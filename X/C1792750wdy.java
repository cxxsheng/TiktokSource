package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wdy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1792750wdy {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final long LJ;
    public final String LJFF;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, Long.valueOf(this.LJ), this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1792750wdy) {
            return CheckNpe.checkEqual(((C1792750wdy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LLMAIDataItem:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1792750wdy(long j, String str, String str2, String str3, String str4) {
        this(j, System.currentTimeMillis(), str, str2, str3, str4);
    }

    public C1792750wdy(long j, long j2, String messageId, String sessionId, String messageType, String content) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(messageType, "messageType");
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZ = j;
        this.LIZIZ = messageId;
        this.LIZJ = sessionId;
        this.LIZLLL = messageType;
        this.LJ = j2;
        this.LJFF = content;
    }
}
