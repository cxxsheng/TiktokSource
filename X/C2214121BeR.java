package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BeR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2214121BeR {
    public final String LIZ;
    public final long LIZIZ;
    public final String LIZJ;

    public C2214121BeR() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2214121BeR)) {
            return false;
        }
        C2214121BeR c2214121BeR = (C2214121BeR) obj;
        return Intrinsics.areEqual(this.LIZ, c2214121BeR.LIZ) && this.LIZIZ == c2214121BeR.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2214121BeR.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.LIZJ;
        return i + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FamiliarRecommendGuideFreqData(aid=");
        sb.append(this.LIZ);
        sb.append(", time=");
        sb.append(this.LIZIZ);
        sb.append(", action=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C2214121BeR(int i) {
        this(null, 0L, null);
    }

    public C2214121BeR(String str, long j, String str2) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = str2;
    }
}
