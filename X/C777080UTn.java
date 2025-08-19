package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UTn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777080UTn {

    @SerializedName("params")
    public final Map<String, List<String>> LIZ;

    @SerializedName("contains")
    public final String LIZIZ;

    @SerializedName("starts_with")
    public final String LIZJ;

    @SerializedName("use_asynchronous")
    public final Boolean LIZLLL;
    public String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C777080UTn)) {
            return false;
        }
        C777080UTn c777080UTn = (C777080UTn) obj;
        return Intrinsics.areEqual(this.LIZ, c777080UTn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c777080UTn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c777080UTn.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c777080UTn.LIZLLL) && Intrinsics.areEqual(this.LJ, c777080UTn.LJ);
    }

    public final int hashCode() {
        Map<String, List<String>> map = this.LIZ;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.LJ;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConfigRule(params=");
        sb.append(this.LIZ);
        sb.append(", contains=");
        sb.append(this.LIZIZ);
        sb.append(", startsWith=");
        sb.append(this.LIZJ);
        sb.append(", useAsynchronous=");
        sb.append(this.LIZLLL);
        sb.append(", abKey=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final Map<String, List<String>> LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final Boolean LIZLLL() {
        return this.LIZLLL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C777080UTn(Map<String, ? extends List<String>> map, String str, String str2, Boolean bool, String str3) {
        this.LIZ = map;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = bool;
        this.LJ = str3;
    }
}
