package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X1r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C846280X1r {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C846280X1r) {
            return CheckNpe.checkEqual(((C846280X1r) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedGoldLikeVM$LottieData:%s,%s", LIZ());
    }

    public C846280X1r(String aid, String toast) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(toast, "toast");
        this.LIZ = aid;
        this.LIZIZ = toast;
    }
}
