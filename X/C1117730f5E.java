package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f5E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1117730f5E {

    @SerializedName("style")
    public final Integer LIZ;

    @SerializedName("weather")
    public final C959940ayj LIZIZ;

    @SerializedName("location")
    public final C1117760f5H LIZJ;

    @SerializedName("background_url")
    public final String LIZLLL;

    @SerializedName("schema")
    public final String LJ;

    @SerializedName("reward")
    public final C1117750f5G LJFF;

    @SerializedName("downgrade")
    public final Boolean LJI;

    @SerializedName("button")
    public final C1117770f5I LJII;

    @SerializedName("client_trace")
    public final C1117480f4p LJIIIIZZ;

    @SerializedName("task_status")
    public final Integer LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1117730f5E)) {
            return false;
        }
        C1117730f5E c1117730f5E = (C1117730f5E) obj;
        return Intrinsics.areEqual(this.LIZ, c1117730f5E.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1117730f5E.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1117730f5E.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1117730f5E.LIZLLL) && Intrinsics.areEqual(this.LJ, c1117730f5E.LJ) && Intrinsics.areEqual(this.LJFF, c1117730f5E.LJFF) && Intrinsics.areEqual(this.LJI, c1117730f5E.LJI) && Intrinsics.areEqual(this.LJII, c1117730f5E.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1117730f5E.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1117730f5E.LJIIIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        C959940ayj c959940ayj = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c959940ayj == null ? 0 : c959940ayj.hashCode())) * 31;
        C1117760f5H c1117760f5H = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1117760f5H == null ? 0 : c1117760f5H.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        C1117750f5G c1117750f5G = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c1117750f5G == null ? 0 : c1117750f5G.hashCode())) * 31;
        Boolean bool = this.LJI;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        C1117770f5I c1117770f5I = this.LJII;
        int iHashCode8 = (iHashCode7 + (c1117770f5I == null ? 0 : c1117770f5I.hashCode())) * 31;
        C1117480f4p c1117480f4p = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (c1117480f4p == null ? 0 : c1117480f4p.hashCode())) * 31;
        Integer num2 = this.LJIIIZ;
        return iHashCode9 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskPageWeatherWidgetModel(style=");
        sb.append(this.LIZ);
        sb.append(", weather=");
        sb.append(this.LIZIZ);
        sb.append(", location=");
        sb.append(this.LIZJ);
        sb.append(", backgroundUrl=");
        sb.append(this.LIZLLL);
        sb.append(", schema=");
        sb.append(this.LJ);
        sb.append(", reward=");
        sb.append(this.LJFF);
        sb.append(", animationDowngrade=");
        sb.append(this.LJI);
        sb.append(", button=");
        sb.append(this.LJII);
        sb.append(", clientTrace=");
        sb.append(this.LJIIIIZZ);
        sb.append(", taskStatus=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LJI;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final C1117770f5I LIZJ() {
        return this.LJII;
    }

    public final C1117480f4p LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final C1117760f5H LJ() {
        return this.LIZJ;
    }

    public final C1117750f5G LJFF() {
        return this.LJFF;
    }

    public final String LJI() {
        return this.LJ;
    }

    public final Integer LJII() {
        return this.LIZ;
    }

    public final Integer LJIIIIZZ() {
        return this.LJIIIZ;
    }

    public final C959940ayj LJIIIZ() {
        return this.LIZIZ;
    }

    public C1117730f5E() {
        this(null, null, null, null, null, null, Boolean.FALSE, null, null, null);
    }

    public C1117730f5E(Integer num, C959940ayj c959940ayj, C1117760f5H c1117760f5H, String str, String str2, C1117750f5G c1117750f5G, Boolean bool, C1117770f5I c1117770f5I, C1117480f4p c1117480f4p, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = c959940ayj;
        this.LIZJ = c1117760f5H;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = c1117750f5G;
        this.LJI = bool;
        this.LJII = c1117770f5I;
        this.LJIIIIZZ = c1117480f4p;
        this.LJIIIZ = num2;
    }
}
