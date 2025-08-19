package X;

import com.ss.android.ugc.aweme.aigc.model.AICreationInfiniAvatar;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GNi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C418750GNi {
    public final boolean LIZ;
    public final int LIZIZ;
    public final List<AICreationInfiniAvatar> LIZJ;

    public C418750GNi() {
        this(false, (List) null, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C418750GNi) {
            return CheckNpe.checkEqual(((C418750GNi) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AvatarState:%s,%s,%s", LIZ());
    }

    public C418750GNi(boolean z, int i, List<AICreationInfiniAvatar> avatarList) {
        Intrinsics.checkNotNullParameter(avatarList, "avatarList");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = avatarList;
    }

    public /* synthetic */ C418750GNi(boolean z, List list, int i) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? -1 : 0, (List<AICreationInfiniAvatar>) ((i & 4) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list));
    }
}
