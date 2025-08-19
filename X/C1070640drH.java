package X;

import com.ss.android.ugc.aweme.model.FollowGroup;
import com.ss.android.ugc.aweme.model.GroupType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0drH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1070640drH {
    public final FollowGroup LIZ;
    public final GroupType LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1070640drH) {
            return CheckNpe.checkEqual(((C1070640drH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FollowGroupModel:%s,%s", LIZ());
    }

    public C1070640drH(FollowGroup group, GroupType type) {
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = group;
        this.LIZIZ = type;
    }
}
