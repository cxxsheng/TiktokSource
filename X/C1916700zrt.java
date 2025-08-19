package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zrt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1916700zrt {
    public final String LIZ = "/aweme/v2/poi/user/trade/product/info/";
    public final Map<String, String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1916700zrt)) {
            return false;
        }
        C1916700zrt c1916700zrt = (C1916700zrt) obj;
        return Intrinsics.areEqual(this.LIZ, c1916700zrt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1916700zrt.LIZIZ);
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

    public C1916700zrt(Map map) {
        this.LIZIZ = map;
    }
}
