package X;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yHE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1855530yHE {
    public final List<Conversation> LIZ;
    public final long LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1855530yHE) {
            return CheckNpe.checkEqual(((C1855530yHE) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LocalCircleDataResult:%s,%s,%s,%s,%s", LIZ());
    }

    public C1855530yHE(int i, int i2, int i3, long j, List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = list;
        this.LIZIZ = j;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
    }
}
