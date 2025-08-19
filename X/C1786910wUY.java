package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wUY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1786910wUY {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final int LJ;
    public final String LJFF;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, Long.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1786910wUY) {
            return CheckNpe.checkEqual(((C1786910wUY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LLMAISaveDataItem:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1786910wUY(int i, String messageId, long j, long j2, String sessionId, String content) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZ = j;
        this.LIZIZ = messageId;
        this.LIZJ = sessionId;
        this.LIZLLL = j2;
        this.LJ = i;
        this.LJFF = content;
    }
}
