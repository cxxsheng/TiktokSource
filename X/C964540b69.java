package X;

import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b69, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964540b69 {
    public final String LIZ;
    public final String LIZIZ;
    public final XReadableMap LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964540b69)) {
            return false;
        }
        C964540b69 c964540b69 = (C964540b69) obj;
        return Intrinsics.areEqual(this.LIZ, c964540b69.LIZ) && Intrinsics.areEqual(this.LIZIZ, c964540b69.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c964540b69.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        XReadableMap xReadableMap = this.LIZJ;
        return iHashCode2 + (xReadableMap != null ? xReadableMap.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JsRequest(method=");
        sb.append(this.LIZ);
        sb.append(", url=");
        sb.append(this.LIZIZ);
        sb.append(", body=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C964540b69(XReadableMap xReadableMap, String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = xReadableMap;
    }
}
