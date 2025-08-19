package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NXg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C599690NXg {

    @SerializedName("gift_type")
    public final Integer LIZ;

    @SerializedName("gift_data")
    public final String LIZIZ;

    @SerializedName("gift_decoration_module")
    public final C599660NXd LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C599690NXg)) {
            return false;
        }
        C599690NXg c599690NXg = (C599690NXg) obj;
        return Intrinsics.areEqual(this.LIZ, c599690NXg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c599690NXg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c599690NXg.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        C599660NXd c599660NXd = this.LIZJ;
        return iHashCode2 + (c599660NXd != null ? c599660NXd.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoreV3FollowGiftDTO(giftType=");
        sb.append(this.LIZ);
        sb.append(", giftData=");
        sb.append(this.LIZIZ);
        sb.append(", giftDecorationModule=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final C599660NXd LIZIZ() {
        return this.LIZJ;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public C599690NXg() {
        this(null, null, null);
    }

    public C599690NXg(Integer num, String str, C599660NXd c599660NXd) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = c599660NXd;
    }
}
