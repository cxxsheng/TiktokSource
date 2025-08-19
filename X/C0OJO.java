package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OJO, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OJO {
    public static final /* synthetic */ int LJFF = 0;
    public final Map<String, Object> LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Map<String, String> LIZLLL;
    public boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0OJO)) {
            return false;
        }
        C0OJO c0ojo = (C0OJO) obj;
        return Intrinsics.areEqual(this.LIZ, c0ojo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ojo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0ojo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0ojo.LIZLLL) && this.LJ == c0ojo.LJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, String> map = this.LIZLLL;
        return ((iHashCode3 + (map != null ? map.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECBlockTagVO(eTag=");
        sb.append(this.LIZ);
        sb.append(", labelName=");
        sb.append(this.LIZIZ);
        sb.append(", trackTag=");
        sb.append(this.LIZJ);
        sb.append(", eventParams=");
        sb.append(this.LIZLLL);
        sb.append(", visible=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0OJO(Map eTag, String str, String str2, Map map) {
        Intrinsics.checkNotNullParameter(eTag, "eTag");
        this.LIZ = eTag;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = map;
        this.LJ = false;
    }
}
