package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.lang.ref.WeakReference;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xbk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C856290Xbk {
    public final long LIZ;
    public final String LIZIZ;
    public final C11EK LIZJ;
    public final boolean LIZLLL;
    public final WeakReference<C112J> LJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C856290Xbk) {
            return CheckNpe.checkEqual(((C856290Xbk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PopViewShowingMsg:%s,%s,%s,%s,%s", LIZ());
    }

    public C856290Xbk(long j, String registryId, C11EK barrierCondition, boolean z, WeakReference<C112J> context) {
        Intrinsics.checkNotNullParameter(registryId, "registryId");
        Intrinsics.checkNotNullParameter(barrierCondition, "barrierCondition");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = j;
        this.LIZIZ = registryId;
        this.LIZJ = barrierCondition;
        this.LIZLLL = z;
        this.LJ = context;
    }
}
