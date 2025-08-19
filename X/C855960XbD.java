package X;

import com.ss.android.ugc.aweme.singlecreation.SingleCreationIgnoreTag;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

@SingleCreationIgnoreTag
/* renamed from: X.0XbD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C855960XbD {
    public final String LIZ;
    public final long LIZIZ;
    public final boolean LIZJ;
    public final C112J LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C855960XbD) {
            return CheckNpe.checkEqual(((C855960XbD) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PopViewMonitorData:%s,%s,%s,%s", LIZ());
    }

    public C855960XbD(String id, long j, boolean z, C112J context) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = id;
        this.LIZIZ = j;
        this.LIZJ = z;
        this.LIZLLL = context;
    }
}
