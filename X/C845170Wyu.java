package X;

import com.bytedance.ies.ugc.aweme.classroom.bean.Goods;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wyu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C845170Wyu implements InterfaceC842400WuR {
    public final Goods LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C845170Wyu)) {
            return false;
        }
        C845170Wyu c845170Wyu = (C845170Wyu) obj;
        return Intrinsics.areEqual(this.LIZ, c845170Wyu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c845170Wyu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c845170Wyu.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LIZJ;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendGoodsViewItem(goods=");
        sb.append(this.LIZ);
        sb.append(", logId=");
        sb.append(this.LIZIZ);
        sb.append(", rankIndex=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C845170Wyu(Goods goods, String str, Integer num) {
        Intrinsics.checkNotNullParameter(goods, "goods");
        this.LIZ = goods;
        this.LIZIZ = str;
        this.LIZJ = num;
    }
}
