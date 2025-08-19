package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Ao, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19244710Ao {

    @SerializedName("card_cover")
    public final Integer LIZ;

    @SerializedName("card_grid_config")
    public final C109V LIZIZ;

    @SerializedName("card_style")
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19244710Ao)) {
            return false;
        }
        C19244710Ao c19244710Ao = (C19244710Ao) obj;
        return Intrinsics.areEqual(this.LIZ, c19244710Ao.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19244710Ao.LIZIZ) && this.LIZJ == c19244710Ao.LIZJ;
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        C109V c109v = this.LIZIZ;
        return ((iHashCode + (c109v != null ? c109v.hashCode() : 0)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SingleDataTypeCardConfig(cardCover=");
        sb.append(this.LIZ);
        sb.append(", cardGridConfig=");
        sb.append(this.LIZIZ);
        sb.append(", cardStyle=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final C109V LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public C19244710Ao() {
        this(0, null, 300);
    }

    public C19244710Ao(Integer num, C109V c109v, int i) {
        this.LIZ = num;
        this.LIZIZ = c109v;
        this.LIZJ = i;
    }
}
