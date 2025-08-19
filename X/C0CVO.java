package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CVO, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CVO {
    public final Integer LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CVO)) {
            return false;
        }
        C0CVO c0cvo = (C0CVO) obj;
        return Intrinsics.areEqual(this.LIZ, c0cvo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cvo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0cvo.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShopRefreshProductEvent(tabId=");
        sb.append(this.LIZ);
        sb.append(", productTabParams=");
        sb.append(this.LIZIZ);
        sb.append(", productTabPassThroughApi=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CVO(Integer num, String str, String str2) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
