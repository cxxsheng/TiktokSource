package X;

import com.bytedance.android.shopping.mall.homepage.ECMallFragment;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mn9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C583080Mn9 {
    public final Map<String, Object> LIZ;
    public final Object LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C583080Mn9)) {
            return false;
        }
        C583080Mn9 c583080Mn9 = (C583080Mn9) obj;
        return Intrinsics.areEqual(this.LIZ, c583080Mn9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c583080Mn9.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c583080Mn9.LIZJ);
    }

    public final int hashCode() {
        Map<String, Object> map = this.LIZ;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Object obj = this.LIZIZ;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallNetApplierDealParams(queryMap=");
        sb.append(this.LIZ);
        sb.append(", btmNode=");
        sb.append(this.LIZIZ);
        sb.append(", btm=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C583080Mn9(ECMallFragment eCMallFragment, String str, Map map) {
        this.LIZ = map;
        this.LIZIZ = eCMallFragment;
        this.LIZJ = str;
    }
}
