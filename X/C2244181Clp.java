package X;

import com.ss.android.ugc.aweme.friends.model.SummonFriendList;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Clp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2244181Clp {
    public final boolean LIZ;
    public final SummonFriendList LIZIZ;
    public final Set<String> LIZJ;

    public C2244181Clp() {
        this(null, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2244181Clp) {
            return CheckNpe.checkEqual(((C2244181Clp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CurrentPageInfo:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C2244181Clp(SummonFriendList summonFriendList, int i) {
        boolean z;
        LinkedHashSet linkedHashSet;
        SummonFriendList summonFriendList2 = summonFriendList;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        summonFriendList2 = (i & 2) != 0 ? new SummonFriendList(new ArrayList(), 0L, false, "") : summonFriendList2;
        if ((i & 4) != 0) {
            linkedHashSet = new LinkedHashSet();
        } else {
            linkedHashSet = null;
        }
        this(z, summonFriendList2, linkedHashSet);
    }

    public C2244181Clp(boolean z, SummonFriendList summonFriendList, Set<String> uidSet) {
        Intrinsics.checkNotNullParameter(summonFriendList, "summonFriendList");
        Intrinsics.checkNotNullParameter(uidSet, "uidSet");
        this.LIZ = z;
        this.LIZIZ = summonFriendList;
        this.LIZJ = uidSet;
    }
}
