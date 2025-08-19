package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nkh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C607040Nkh {

    @SerializedName("item_type")
    public Integer LIZ;

    @SerializedName("product")
    public C608900Nnh LIZIZ;

    @SerializedName("rank")
    public int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C607040Nkh)) {
            return false;
        }
        C607040Nkh c607040Nkh = (C607040Nkh) obj;
        return Intrinsics.areEqual(this.LIZ, c607040Nkh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c607040Nkh.LIZIZ) && this.LIZJ == c607040Nkh.LIZJ;
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        C608900Nnh c608900Nnh = this.LIZIZ;
        return ((iHashCode + (c608900Nnh != null ? c608900Nnh.hashCode() : 0)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowHotLiveProductDTO(itemType=");
        sb.append(this.LIZ);
        sb.append(", product=");
        sb.append(this.LIZIZ);
        sb.append(", rank=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C608900Nnh LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public C607040Nkh() {
        this(null, null, 0);
    }

    public C607040Nkh(Integer num, C608900Nnh c608900Nnh, int i) {
        this.LIZ = num;
        this.LIZIZ = c608900Nnh;
        this.LIZJ = i;
    }
}
