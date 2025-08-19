package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uei, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781690Uei {

    @SerializedName("schema")
    public String LIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C781690Uei)) {
            return false;
        }
        C781690Uei c781690Uei = (C781690Uei) obj;
        return Intrinsics.areEqual(this.LIZ, c781690Uei.LIZ) && Intrinsics.areEqual(this.LIZIZ, c781690Uei.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PhotoSearchGoodsNotBuyConfig(schema=");
        sb.append(this.LIZ);
        sb.append(", extra=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C781690Uei() {
        this("aweme://lynxview/?bundle=photo_search_top_goods_card%2Ftemplate.js&channel=fe_lynx_ecom_normal_search&dynamic=1", null);
    }

    public C781690Uei(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
