package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.coupon.CNYData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Ei, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2125708Ei {

    @SerializedName("code")
    public final Integer LIZ;

    @SerializedName("msg")
    public final String LIZIZ;

    @SerializedName("data")
    public final CNYData LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2125708Ei)) {
            return false;
        }
        C2125708Ei c2125708Ei = (C2125708Ei) obj;
        return Intrinsics.areEqual(this.LIZ, c2125708Ei.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2125708Ei.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2125708Ei.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        CNYData cNYData = this.LIZJ;
        return iHashCode2 + (cNYData != null ? cNYData.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckBalanceStatusResponse(code=");
        sb.append(this.LIZ);
        sb.append(", msg=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CNYData LIZ() {
        return this.LIZJ;
    }

    public C2125708Ei() {
        this(-1, "", null);
    }

    public C2125708Ei(Integer num, String str, CNYData cNYData) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = cNYData;
    }
}
