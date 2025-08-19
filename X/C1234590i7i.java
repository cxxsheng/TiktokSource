package X;

import com.bytedance.android.livesdk.link.model.IBattleRival;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i7i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1234590i7i {
    public final List<IBattleRival> LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1234590i7i) {
            return CheckNpe.checkEqual(((C1234590i7i) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LinkSortFollowedListV2:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1234590i7i(List<? extends IBattleRival> sortRivals, int i) {
        Intrinsics.checkNotNullParameter(sortRivals, "sortRivals");
        this.LIZ = sortRivals;
        this.LIZIZ = i;
    }
}
