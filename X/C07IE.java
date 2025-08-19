package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07IE, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07IE {
    public final int LIZ;
    public final CharSequence LIZIZ;
    public final CharSequence LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C07IE) {
            return CheckNpe.checkEqual(((C07IE) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveRoomManageEmptyView$EmptyConfig:%s,%s,%s", LIZ());
    }

    public C07IE(CharSequence emptyTitle, CharSequence emptyTips) {
        Intrinsics.checkNotNullParameter(emptyTitle, "emptyTitle");
        Intrinsics.checkNotNullParameter(emptyTips, "emptyTips");
        this.LIZ = R.drawable.__res_0x7f086780;
        this.LIZIZ = emptyTitle;
        this.LIZJ = emptyTips;
    }
}
