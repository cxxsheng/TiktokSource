package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FBg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C390130FBg {
    public final String LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final List<C390150FBi> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C390130FBg)) {
            return false;
        }
        C390130FBg c390130FBg = (C390130FBg) obj;
        return Intrinsics.areEqual(this.LIZ, c390130FBg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c390130FBg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c390130FBg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c390130FBg.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<C390150FBi> list = this.LIZLLL;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubscribeSetRequest(serviceAccountId=");
        sb.append(this.LIZ);
        sb.append(", serviceAccountSubStatus=");
        sb.append(this.LIZIZ);
        sb.append(", disturbStatus=");
        sb.append(this.LIZJ);
        sb.append(", subcategorySubscribeInfos=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C390130FBg(Integer num, Integer num2, String str, List list, int i) {
        num = (i & 2) != 0 ? null : num;
        num2 = (i & 4) != 0 ? null : num2;
        list = (i & 8) != 0 ? null : list;
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = list;
    }
}
