package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.021L, reason: invalid class name */
/* loaded from: classes.dex */
public final class C021L {

    @SerializedName("button_type")
    public final Integer LIZ;

    @SerializedName("msg")
    public final String LIZIZ;

    @SerializedName("level")
    public final Integer LIZJ;

    @SerializedName("cursor")
    public final Long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C021L)) {
            return false;
        }
        C021L c021l = (C021L) obj;
        return Intrinsics.areEqual(this.LIZ, c021l.LIZ) && Intrinsics.areEqual(this.LIZIZ, c021l.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c021l.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c021l.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l = this.LIZLLL;
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LastViewInteractiveButton(buttonType=");
        sb.append(this.LIZ);
        sb.append(", msg=");
        sb.append(this.LIZIZ);
        sb.append(", level=");
        sb.append(this.LIZJ);
        sb.append(", cursor=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final Long LIZIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C021L() {
        this(0, "", 0, 0L);
    }

    public C021L(Integer num, String str, Integer num2, Long l) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = num2;
        this.LIZLLL = l;
    }
}
