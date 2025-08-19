package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CW0, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CW0 {

    @SerializedName("shop_cart_num")
    public final String LIZ;

    @SerializedName("shop_cart_schema")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CW0)) {
            return false;
        }
        C0CW0 c0cw0 = (C0CW0) obj;
        return Intrinsics.areEqual(this.LIZ, c0cw0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cw0.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECShopInnerFlowCartDTO(shopCartNum=");
        sb.append(this.LIZ);
        sb.append(", shopCartSchema=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C0CW0() {
        this("", "");
    }

    public C0CW0(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
