package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13pQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20170913pQ {
    public final boolean LIZ;
    public final C20171013pR LIZIZ;
    public final boolean LIZJ;

    public C20170913pQ() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20170913pQ) {
            return CheckNpe.checkEqual(((C20170913pQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NunkiDecisionResult:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C20170913pQ(int i) {
        this(false, new C20171013pR(0), true);
    }

    public C20170913pQ(boolean z, C20171013pR nunkiScheduleParam, boolean z2) {
        Intrinsics.checkNotNullParameter(nunkiScheduleParam, "nunkiScheduleParam");
        this.LIZ = z;
        this.LIZIZ = nunkiScheduleParam;
        this.LIZJ = z2;
    }
}
