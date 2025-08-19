package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b8s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966230b8s {

    @SerializedName("strategy_list")
    public final List<C966220b8r> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C966230b8s) && Intrinsics.areEqual(this.LIZ, ((C966230b8s) obj).LIZ);
    }

    public final int hashCode() {
        List<C966220b8r> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LowMemoryStrategy(strategyList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C966230b8s() {
        this(null);
    }

    public final boolean LIZIZ() {
        List<C966220b8r> list = this.LIZ;
        if (list == null || list.isEmpty()) {
            return false;
        }
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            if (!((C966220b8r) it.next()).LIZLLL()) {
                return false;
            }
        }
        return true;
    }

    public C966230b8s(List<C966220b8r> list) {
        this.LIZ = list;
    }

    public final C966240b8t LIZ(long j, long j2) {
        List<C966220b8r> list;
        long jLongValue;
        long jLongValue2;
        if (!LIZIZ() || j < 0 || j2 < 0 || (list = this.LIZ) == null || list.isEmpty()) {
            return null;
        }
        C966220b8r c966220b8r = null;
        for (C966220b8r c966220b8r2 : this.LIZ) {
            if (c966220b8r2.LIZLLL()) {
                Long lLIZ = c966220b8r2.LIZ();
                Intrinsics.checkNotNull(lLIZ);
                if (j <= lLIZ.longValue()) {
                    Long lLIZIZ = c966220b8r2.LIZIZ();
                    Intrinsics.checkNotNull(lLIZIZ);
                    if (j2 >= lLIZIZ.longValue()) {
                        if (c966220b8r != null) {
                            Long lLIZ2 = c966220b8r.LIZ();
                            if (lLIZ2 != null) {
                                jLongValue = lLIZ2.longValue();
                            } else {
                                jLongValue = Long.MAX_VALUE;
                            }
                            if (jLongValue >= c966220b8r2.LIZ().longValue()) {
                                Long lLIZIZ2 = c966220b8r.LIZIZ();
                                if (lLIZIZ2 != null) {
                                    jLongValue2 = lLIZIZ2.longValue();
                                } else {
                                    jLongValue2 = 0;
                                }
                                if (jLongValue2 <= c966220b8r2.LIZIZ().longValue()) {
                                }
                            }
                        }
                        c966220b8r = c966220b8r2;
                    }
                }
            }
        }
        if (c966220b8r != null) {
            return c966220b8r.LIZJ();
        }
        return null;
    }
}
