package X;

import com.ss.android.ugc.aweme.feed.event.RefreshFragmentType;
import com.ss.android.ugc.aweme.feed.event.RefreshType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UPh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C775980UPh {
    public final RefreshType LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final RefreshFragmentType LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C775980UPh) {
            return CheckNpe.checkEqual(((C775980UPh) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PullRefreshEvent:%s,%s,%s,%s", LIZ());
    }

    public C775980UPh(RefreshType type, float f, float f2, RefreshFragmentType fragmentTpe) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(fragmentTpe, "fragmentTpe");
        this.LIZ = type;
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = fragmentTpe;
    }
}
