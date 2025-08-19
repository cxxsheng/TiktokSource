package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.027Q, reason: invalid class name */
/* loaded from: classes.dex */
public final class C027Q {

    @SerializedName("value")
    public final Integer LIZ;

    @SerializedName("range_values")
    public final List<Integer> LIZIZ;

    @SerializedName("operation")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C027Q)) {
            return false;
        }
        C027Q c027q = (C027Q) obj;
        return Intrinsics.areEqual(this.LIZ, c027q.LIZ) && Intrinsics.areEqual(this.LIZIZ, c027q.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c027q.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<Integer> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECImageUrlNumberMatcher(value=");
        sb.append(this.LIZ);
        sb.append(", values=");
        sb.append(this.LIZIZ);
        sb.append(", operation=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C027Q() {
        this(null, null, null);
    }

    public final boolean LIZ(Integer num) {
        String str;
        String str2;
        if (num == null || (str = this.LIZJ) == null) {
            return false;
        }
        if (this.LIZIZ != null && Intrinsics.areEqual(str, "range") && this.LIZIZ.size() >= 2) {
            int iIntValue = num.intValue();
            Object orNull = CollectionsKt___CollectionsKt.getOrNull(this.LIZIZ, 0);
            Intrinsics.checkNotNull(orNull);
            if (iIntValue < ((Number) orNull).intValue()) {
                return false;
            }
            int iIntValue2 = num.intValue();
            Object orNull2 = CollectionsKt___CollectionsKt.getOrNull(this.LIZIZ, 1);
            Intrinsics.checkNotNull(orNull2);
            if (iIntValue2 > ((Number) orNull2).intValue()) {
                return false;
            }
            return true;
        }
        if (this.LIZ == null || (str2 = this.LIZJ) == null) {
            return false;
        }
        int iHashCode = str2.hashCode();
        if (iHashCode != 60) {
            if (iHashCode != 62) {
                if (iHashCode != 1921) {
                    if (iHashCode != 1952) {
                        if (iHashCode != 1983 || !str2.equals(">=") || num.intValue() < this.LIZ.intValue()) {
                            return false;
                        }
                    } else {
                        if (!str2.equals("==")) {
                            return false;
                        }
                        return Intrinsics.areEqual(num, this.LIZ);
                    }
                } else if (!str2.equals("<=") || num.intValue() > this.LIZ.intValue()) {
                    return false;
                }
            } else if (!str2.equals(">") || num.intValue() <= this.LIZ.intValue()) {
                return false;
            }
        } else if (!str2.equals("<") || num.intValue() >= this.LIZ.intValue()) {
            return false;
        }
        return true;
    }

    public C027Q(Integer num, List<Integer> list, String str) {
        this.LIZ = num;
        this.LIZIZ = list;
        this.LIZJ = str;
    }
}
