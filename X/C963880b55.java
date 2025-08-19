package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b55, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963880b55 {

    @SerializedName("data")
    public C1207620hQD LIZ;

    @SerializedName("hide_action_bar")
    public Integer LIZIZ;

    @SerializedName("style")
    public C962000b23 LIZJ;

    @SerializedName("default_tab_canvas")
    public Integer LIZLLL;

    @SerializedName("passive_switch_to_deep_mode")
    public Boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C963880b55)) {
            return false;
        }
        C963880b55 c963880b55 = (C963880b55) obj;
        return Intrinsics.areEqual(this.LIZ, c963880b55.LIZ) && Intrinsics.areEqual(this.LIZIZ, c963880b55.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c963880b55.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c963880b55.LIZLLL) && Intrinsics.areEqual(this.LJ, c963880b55.LJ);
    }

    public final int hashCode() {
        C1207620hQD c1207620hQD = this.LIZ;
        int iHashCode = (c1207620hQD == null ? 0 : c1207620hQD.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        C962000b23 c962000b23 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c962000b23 == null ? 0 : c962000b23.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.LJ;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Display(data=");
        sb.append(this.LIZ);
        sb.append(", hideActionBar=");
        sb.append(this.LIZIZ);
        sb.append(", style=");
        sb.append(this.LIZJ);
        sb.append(", defaultTabCanvas=");
        sb.append(this.LIZLLL);
        sb.append(", passiveSwitchToDeepMode=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1207620hQD LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZJ() {
        return this.LIZIZ;
    }

    public final Boolean LIZLLL() {
        return this.LJ;
    }

    public final C962000b23 LJ() {
        return this.LIZJ;
    }

    public C963880b55() {
        this(null, null, null, null, null);
    }

    public C963880b55(C1207620hQD c1207620hQD, Integer num, C962000b23 c962000b23, Integer num2, Boolean bool) {
        this.LIZ = c1207620hQD;
        this.LIZIZ = num;
        this.LIZJ = c962000b23;
        this.LIZLLL = num2;
        this.LJ = bool;
    }
}
