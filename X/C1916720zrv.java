package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zrv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1916720zrv {
    public final String LIZ = "/aweme/v2/poi/user/trade/product/info/";
    public final Map<String, String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1916720zrv)) {
            return false;
        }
        C1916720zrv c1916720zrv = (C1916720zrv) obj;
        return Intrinsics.areEqual(this.LIZ, c1916720zrv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1916720zrv.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, String> map = this.LIZIZ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DitoApiRequestInfo(apiUrlPath=");
        sb.append(this.LIZ);
        sb.append(", params=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1916720zrv(Map map) {
        this.LIZIZ = map;
    }
}
