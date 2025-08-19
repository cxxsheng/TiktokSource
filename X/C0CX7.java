package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CX7, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CX7 {
    public final String LIZ;
    public final Map<String, Object> LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CX7)) {
            return false;
        }
        C0CX7 c0cx7 = (C0CX7) obj;
        return Intrinsics.areEqual(this.LIZ, c0cx7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cx7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0cx7.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, Object> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECCardExtraData(recommendInfo=");
        sb.append(this.LIZ);
        sb.append(", trackCommonData=");
        sb.append(this.LIZIZ);
        sb.append(", trackDataKey=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CX7(String str, Map<String, ? extends Object> map, String str2) {
        this.LIZ = str;
        this.LIZIZ = map;
        this.LIZJ = str2;
    }
}
