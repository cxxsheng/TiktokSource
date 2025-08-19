package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D5o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C337690D5o {

    @SerializedName("cart_url")
    public final String LIZ;

    @SerializedName("cart_num")
    public final Integer LIZIZ;

    @SerializedName("cart_icon")
    public final ECUrlModel LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C337690D5o)) {
            return false;
        }
        C337690D5o c337690D5o = (C337690D5o) obj;
        return Intrinsics.areEqual(this.LIZ, c337690D5o.LIZ) && Intrinsics.areEqual(this.LIZIZ, c337690D5o.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c337690D5o.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.LIZJ;
        return iHashCode2 + (eCUrlModel != null ? eCUrlModel.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShoppingCart(cartUrl=");
        sb.append(this.LIZ);
        sb.append(", cartNum=");
        sb.append(this.LIZIZ);
        sb.append(", cartIcon=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECUrlModel LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C337690D5o() {
        this(null, null, null);
    }

    public C337690D5o(String str, Integer num, ECUrlModel eCUrlModel) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = eCUrlModel;
    }
}
