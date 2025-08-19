package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01tB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C517401tB {

    @SerializedName("tag")
    public final String LIZ;

    @SerializedName("data")
    public final Map<String, Object> LIZIZ;

    @SerializedName("schema")
    public final String LIZJ;

    @SerializedName("preload")
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C517401tB)) {
            return false;
        }
        C517401tB c517401tB = (C517401tB) obj;
        return Intrinsics.areEqual(this.LIZ, c517401tB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c517401tB.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c517401tB.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c517401tB.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, Object> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZLLL;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LmtTabItem(tag=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(", schema=");
        sb.append(this.LIZJ);
        sb.append(", preload=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C517401tB() {
        this(null, null, null, null);
    }

    public C517401tB(String str, Map<String, ? extends Object> map, String str2, Integer num) {
        this.LIZ = str;
        this.LIZIZ = map;
        this.LIZJ = str2;
        this.LIZLLL = num;
    }
}
