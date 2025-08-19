package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b8q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966210b8q {

    @SerializedName("apply_anr_level")
    public final Integer LIZ;

    @SerializedName("tab_select_rule")
    public final C966240b8t LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C966210b8q)) {
            return false;
        }
        C966210b8q c966210b8q = (C966210b8q) obj;
        return Intrinsics.areEqual(this.LIZ, c966210b8q.LIZ) && Intrinsics.areEqual(this.LIZIZ, c966210b8q.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        C966240b8t c966240b8t = this.LIZIZ;
        return iHashCode + (c966240b8t != null ? c966240b8t.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnrSingleStrategy(applyAnrLevel=");
        sb.append(this.LIZ);
        sb.append(", rule=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final C966240b8t LIZIZ() {
        return this.LIZIZ;
    }

    public C966210b8q() {
        this(0, null);
    }

    public final boolean LIZJ() {
        Integer num;
        C966240b8t c966240b8t = this.LIZIZ;
        if (c966240b8t == null || !c966240b8t.LJ() || (num = this.LIZ) == null || num.intValue() < 1) {
            return false;
        }
        return true;
    }

    public C966210b8q(Integer num, C966240b8t c966240b8t) {
        this.LIZ = num;
        this.LIZIZ = c966240b8t;
    }
}
