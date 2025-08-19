package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lHF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1355820lHF {
    public final String LIZ;
    public final long LIZIZ;
    public final AbstractC1355850lHI LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1355820lHF) {
            return CheckNpe.checkEqual(((C1355820lHF) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentCount:%s,%s,%s", LIZ());
    }

    public C1355820lHF(String aid, long j, AbstractC1355850lHI eventType) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ = aid;
        this.LIZIZ = j;
        this.LIZJ = eventType;
    }
}
