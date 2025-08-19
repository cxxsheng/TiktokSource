package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b8p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966200b8p {

    @SerializedName("strategy_list")
    public final List<C966210b8q> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C966200b8p) && Intrinsics.areEqual(this.LIZ, ((C966200b8p) obj).LIZ);
    }

    public final int hashCode() {
        List<C966210b8q> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnrStrategy(strategyList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C966200b8p() {
        this(null);
    }

    public final boolean LIZIZ() {
        List<C966210b8q> list = this.LIZ;
        if (list == null || list.isEmpty()) {
            return false;
        }
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            if (!((C966210b8q) it.next()).LIZJ()) {
                return false;
            }
        }
        return true;
    }

    public C966200b8p(List<C966210b8q> list) {
        this.LIZ = list;
    }

    public final C966240b8t LIZ(int i) {
        List<C966210b8q> list;
        int iIntValue;
        Integer numLIZ;
        if (!LIZIZ() || i < 1 || (list = this.LIZ) == null || list.isEmpty()) {
            return null;
        }
        C966210b8q c966210b8q = null;
        for (C966210b8q c966210b8q2 : this.LIZ) {
            if (c966210b8q2.LIZJ()) {
                Integer numLIZ2 = c966210b8q2.LIZ();
                Intrinsics.checkNotNull(numLIZ2);
                if (i >= numLIZ2.intValue()) {
                    if (c966210b8q != null && (numLIZ = c966210b8q.LIZ()) != null) {
                        iIntValue = numLIZ.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (iIntValue < c966210b8q2.LIZ().intValue()) {
                        c966210b8q = c966210b8q2;
                    }
                }
            }
        }
        if (c966210b8q == null) {
            return null;
        }
        return c966210b8q.LIZIZ();
    }
}
