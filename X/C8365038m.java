package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.038m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8365038m {

    @SerializedName("passive_anim_config")
    public final List<Object> LIZ;

    @SerializedName("active_anim_config")
    public List<Object> LIZIZ;

    @SerializedName("back_to_feed_anim_config")
    public final List<Object> LIZJ;

    @SerializedName("is_hit_allowance")
    public final Boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8365038m)) {
            return false;
        }
        C8365038m c8365038m = (C8365038m) obj;
        return Intrinsics.areEqual(this.LIZ, c8365038m.LIZ) && Intrinsics.areEqual(this.LIZIZ, c8365038m.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c8365038m.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c8365038m.LIZLLL);
    }

    public final int hashCode() {
        List<Object> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Object> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Object> list3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AllowanceAnimConfig(passiveAnimConfig=");
        sb.append(this.LIZ);
        sb.append(", activeAnimConfig=");
        sb.append(this.LIZIZ);
        sb.append(", backToFeedAnimConfig=");
        sb.append(this.LIZJ);
        sb.append(", isHitAllowance=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Object> LIZ() {
        return this.LIZIZ;
    }

    public final List<Object> LIZIZ() {
        return this.LIZ;
    }

    public final Boolean LIZJ() {
        return this.LIZLLL;
    }

    public C8365038m() {
        this(null, null, null, Boolean.FALSE);
    }

    public C8365038m(List<Object> list, List<Object> list2, List<Object> list3, Boolean bool) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = list3;
        this.LIZLLL = bool;
    }
}
