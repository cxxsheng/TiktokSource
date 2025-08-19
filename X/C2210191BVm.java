package X;

import com.ss.android.ugc.aweme.homepage.tab.pztask.BadgeTask;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BVm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2210191BVm {
    public final BadgeTask LIZ;
    public final C2210601BXb LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2210191BVm) {
            return CheckNpe.checkEqual(((C2210191BVm) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BadgeVerifyResult:%s,%s,%s", LIZ());
    }

    public C2210191BVm(BadgeTask badgeTask, C2210601BXb pzResult, int i) {
        Intrinsics.checkNotNullParameter(badgeTask, "badgeTask");
        Intrinsics.checkNotNullParameter(pzResult, "pzResult");
        this.LIZ = badgeTask;
        this.LIZIZ = pzResult;
        this.LIZJ = i;
    }
}
