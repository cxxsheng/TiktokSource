package X;

import com.ss.android.ugc.aweme.following.group.FollowGroup;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XL0, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XL0 {
    public List<FollowGroup> LIZ;
    public boolean LIZIZ;
    public long LIZJ;

    public C0XL0() {
        this(null);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0XL0) {
            return CheckNpe.checkEqual(((C0XL0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FollowingGroupListPayload:%s,%s,%s", LIZ());
    }

    public C0XL0(Object obj) {
        List<FollowGroup> list = CollectionsKt__CollectionsKt.emptyList();
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = list;
        this.LIZIZ = false;
        this.LIZJ = 0L;
    }
}
