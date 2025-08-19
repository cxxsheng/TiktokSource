package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Ug, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21079517Ug extends AbstractC21080217Un {
    public final C21072517Ro LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LotteryApiDataSource$LotteryReviewResult$Approve:%s", this.LIZ);
    }

    public C21079517Ug(C21072517Ro info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.LIZ = info;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21079517Ug)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C21079517Ug) obj).LIZ}, new Object[]{this.LIZ});
    }
}
