package X;

import com.ss.android.ugc.aweme.following.group.FollowGroup;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04sd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1278404sd {
    public final FollowGroup LIZ;
    public boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1278404sd) {
            return CheckNpe.checkEqual(((C1278404sd) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GroupInfoData:%s,%s", LIZ());
    }

    public C1278404sd(FollowGroup groupInfo, boolean z) {
        Intrinsics.checkNotNullParameter(groupInfo, "groupInfo");
        this.LIZ = groupInfo;
        this.LIZIZ = z;
    }
}
