package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lG7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1355120lG7 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1355120lG7)) {
            return false;
        }
        C1355120lG7 c1355120lG7 = (C1355120lG7) obj;
        return Intrinsics.areEqual(this.LIZ, c1355120lG7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1355120lG7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1355120lG7.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1355120lG7.LIZLLL) && Intrinsics.areEqual(this.LJ, c1355120lG7.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJ;
        return iHashCode4 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LegouMallPreloadImageItem(url=");
        sb.append(this.LIZ);
        sb.append(", bizTag=");
        sb.append(this.LIZIZ);
        sb.append(", sceneTag=");
        sb.append(this.LIZJ);
        sb.append(", resizeWidth=");
        sb.append(this.LIZLLL);
        sb.append(", resizeHeight=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1355120lG7() {
        this(null, null, null, null, null);
    }

    public C1355120lG7(String str, String str2, String str3, Integer num, Integer num2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = num;
        this.LJ = num2;
    }
}
