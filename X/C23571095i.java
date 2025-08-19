package X;

import com.ss.android.ugc.aweme.feed.cocreate.model.CoCreatorInvitationAction;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.095i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23571095i {
    public final Aweme LIZ;
    public final CoCreatorInvitationAction LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C23571095i) {
            return CheckNpe.checkEqual(((C23571095i) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CoCreatorActionResultEvent:%s,%s,%s", LIZ());
    }

    public C23571095i(Aweme aweme, CoCreatorInvitationAction action, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = aweme;
        this.LIZIZ = action;
        this.LIZJ = z;
    }
}
