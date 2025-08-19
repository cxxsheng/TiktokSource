package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Bq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2118708Bq {

    @SerializedName("rules")
    public final List<C777080UTn> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2118708Bq) && Intrinsics.areEqual(this.LIZ, ((C2118708Bq) obj).LIZ);
    }

    public final int hashCode() {
        List<C777080UTn> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MainHandlerOptConfig(rules=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C777080UTn> LIZ() {
        return this.LIZ;
    }

    public C2118708Bq() {
        this(null);
    }

    public C2118708Bq(List<C777080UTn> list) {
        this.LIZ = list;
    }

    public final void LIZIZ(String key, List mergeTarget) {
        Intrinsics.checkNotNullParameter(mergeTarget, "mergeTarget");
        Intrinsics.checkNotNullParameter(key, "key");
        List<C777080UTn> list = this.LIZ;
        if (list != null && !list.isEmpty()) {
            Iterator<T> it = this.LIZ.iterator();
            while (it.hasNext()) {
                ((C777080UTn) it.next()).LJ = key;
            }
            mergeTarget.addAll(this.LIZ);
        }
    }
}
