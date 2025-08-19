package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hN4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1205670hN4 {
    public final long LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1205670hN4) {
            return CheckNpe.checkEqual(((C1205670hN4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AiChatNewRound:%s,%s,%s", LIZ());
    }

    public C1205670hN4(long j, int i, String pageId) {
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = pageId;
    }
}
