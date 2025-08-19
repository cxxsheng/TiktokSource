package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OJP, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OJP {
    public static final /* synthetic */ int LJ = 0;
    public final List<C0OJO> LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Map<String, String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0OJP)) {
            return false;
        }
        C0OJP c0ojp = (C0OJP) obj;
        return Intrinsics.areEqual(this.LIZ, c0ojp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ojp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0ojp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0ojp.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, String> map = this.LIZLLL;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECBlockTagsVO(tagList=");
        sb.append(this.LIZ);
        sb.append(", splitterTemplate=");
        sb.append(this.LIZIZ);
        sb.append(", tagGroupJsonString=");
        sb.append(this.LIZJ);
        sb.append(", tagGroupAllEventParams=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0OJP(String str, String str2, List tagList, Map map) {
        Intrinsics.checkNotNullParameter(tagList, "tagList");
        this.LIZ = tagList;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = map;
    }
}
