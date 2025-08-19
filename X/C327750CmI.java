package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CmI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C327750CmI {

    @SerializedName("product_id")
    public String LIZ;

    @SerializedName("combo_num")
    public int LIZIZ;

    @SerializedName("cart_id")
    public String LIZJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C327750CmI)) {
            return false;
        }
        C327750CmI c327750CmI = (C327750CmI) obj;
        return Intrinsics.areEqual(this.LIZ, c327750CmI.LIZ) && this.LIZIZ == c327750CmI.LIZIZ && Intrinsics.areEqual(this.LIZJ, c327750CmI.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c327750CmI.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CartItem(productId=");
        sb.append(this.LIZ);
        sb.append(", comboNum=");
        sb.append(this.LIZIZ);
        sb.append(", cartId=");
        sb.append(this.LIZJ);
        sb.append(", extra=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C327750CmI() {
        this(null, 0, null, null);
    }

    public C327750CmI(String str, int i, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = str2;
        this.LIZLLL = str3;
    }
}
