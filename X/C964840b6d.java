package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b6d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964840b6d {
    public Integer LIZ;
    public Integer LIZIZ;
    public String LIZJ;
    public String LIZLLL;

    public C964840b6d() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964840b6d)) {
            return false;
        }
        C964840b6d c964840b6d = (C964840b6d) obj;
        return Intrinsics.areEqual(this.LIZ, c964840b6d.LIZ) && Intrinsics.areEqual(this.LIZIZ, c964840b6d.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c964840b6d.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c964840b6d.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StreakInfo(streakState=");
        sb.append(this.LIZ);
        sb.append(", chatDays=");
        sb.append(this.LIZIZ);
        sb.append(", streakLevel=");
        sb.append(this.LIZJ);
        sb.append(", relation=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C964840b6d(int i) {
        this.LIZ = 0;
        this.LIZIZ = 0;
        this.LIZJ = "";
        this.LIZLLL = "";
    }
}
