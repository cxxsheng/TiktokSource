package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t6P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1656620t6P {
    public final String LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1656620t6P)) {
            return false;
        }
        C1656620t6P c1656620t6P = (C1656620t6P) obj;
        return Intrinsics.areEqual(this.LIZ, c1656620t6P.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1656620t6P.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1656620t6P.LIZJ) && this.LIZLLL == c1656620t6P.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        return ((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SlidesGalleryEvent(aid=");
        sb.append(this.LIZ);
        sb.append(", eventType=");
        sb.append(this.LIZIZ);
        sb.append(", activityHashCode=");
        sb.append(this.LIZJ);
        sb.append(", isEnter=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1656620t6P() {
        this(null, null, null, true);
    }

    public C1656620t6P(String str, String str2, Integer num, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
        this.LIZLLL = z;
    }
}
