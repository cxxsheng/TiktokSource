package X;

import com.ss.android.ugc.aweme.im.format.rips.title.follow.FollowStatusState;
import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uSI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1708630uSI implements State {
    public final FollowStatusState a;
    public final boolean b;

    public C1708630uSI() {
        this(0);
    }

    public static C1708630uSI LIZ(FollowStatusState followStatus, boolean z) {
        Intrinsics.checkNotNullParameter(followStatus, "followStatus");
        return new C1708630uSI(followStatus, z);
    }

    public final Object[] LIZIZ() {
        return new Object[]{this.a, Boolean.valueOf(this.b)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1708630uSI) {
            return CheckNpe.checkEqual(((C1708630uSI) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FormatTitleFollowState:%s,%s", LIZIZ());
    }

    public /* synthetic */ C1708630uSI(int i) {
        this(FollowStatusState.UNKNOWN, false);
    }

    public C1708630uSI(FollowStatusState followStatus, boolean z) {
        Intrinsics.checkNotNullParameter(followStatus, "followStatus");
        this.a = followStatus;
        this.b = z;
    }
}
