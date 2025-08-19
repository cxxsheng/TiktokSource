package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b6Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964790b6Y {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964790b6Y)) {
            return false;
        }
        C964790b6Y c964790b6Y = (C964790b6Y) obj;
        return Intrinsics.areEqual(this.LIZ, c964790b6Y.LIZ) && Intrinsics.areEqual(this.LIZIZ, c964790b6Y.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c964790b6Y.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c964790b6Y.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LIZLLL;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public C964790b6Y() {
        this(null, null, null, 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("contentId=");
        sb.append(this.LIZ);
        sb.append(", contentParentId=");
        sb.append(this.LIZIZ);
        sb.append(", containerId=");
        sb.append(this.LIZJ);
        sb.append(", videoType=");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    public C964790b6Y(String str, String str2, String str3, Integer num) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = num;
    }
}
