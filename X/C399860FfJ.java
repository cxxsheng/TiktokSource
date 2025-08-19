package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FfJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C399860FfJ {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C399860FfJ)) {
            return false;
        }
        C399860FfJ c399860FfJ = (C399860FfJ) obj;
        return Intrinsics.areEqual(this.LIZ, c399860FfJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c399860FfJ.LIZIZ) && this.LIZJ == c399860FfJ.LIZJ && Intrinsics.areEqual(this.LIZLLL, c399860FfJ.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        long j = this.LIZJ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        Integer num = this.LIZLLL;
        return i + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ComponentDiggHelperData(awemeId=");
        sb.append(this.LIZ);
        sb.append(", diggCountStr=");
        sb.append(this.LIZIZ);
        sb.append(", diggCount=");
        sb.append(this.LIZJ);
        sb.append(", userDigg=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C399860FfJ(long j, String str, Integer num, String diggCountStr) {
        Intrinsics.checkNotNullParameter(diggCountStr, "diggCountStr");
        this.LIZ = str;
        this.LIZIZ = diggCountStr;
        this.LIZJ = j;
        this.LIZLLL = num;
    }
}
