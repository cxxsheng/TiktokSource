package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fas, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1137350fas {
    public final String LIZ;
    public final String LIZIZ;
    public Object LIZJ;
    public final Boolean LIZLLL;
    public final String LJ;
    public Map<String, Object> LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public C1137350fas() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1137350fas)) {
            return false;
        }
        C1137350fas c1137350fas = (C1137350fas) obj;
        return Intrinsics.areEqual(this.LIZ, c1137350fas.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1137350fas.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1137350fas.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1137350fas.LIZLLL) && Intrinsics.areEqual(this.LJ, c1137350fas.LJ) && Intrinsics.areEqual(this.LJFF, c1137350fas.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Object obj = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (obj == null ? 0 : obj.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Map<String, Object> map = this.LJFF;
        return iHashCode5 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskConstructionInfo(taskType=");
        sb.append(this.LIZ);
        sb.append(", action=");
        sb.append(this.LIZIZ);
        sb.append(", busInfo=");
        sb.append(this.LIZJ);
        sb.append(", isExit=");
        sb.append(this.LIZLLL);
        sb.append(", dataSource=");
        sb.append(this.LJ);
        sb.append(", extra=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1137350fas(String str, Object obj, Boolean bool, String str2, int i) {
        this((i & 1) != 0 ? null : str, null, (i & 4) != 0 ? null : obj, (i & 8) != 0 ? Boolean.FALSE : bool, (i & 16) != 0 ? null : str2, null);
    }

    public C1137350fas(String str, String str2, Object obj, Boolean bool, String str3, Map<String, Object> map) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = obj;
        this.LIZLLL = bool;
        this.LJ = str3;
        this.LJFF = map;
    }
}
