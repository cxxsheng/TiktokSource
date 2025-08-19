package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b56, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963890b56 {
    public final Integer LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C963890b56)) {
            return false;
        }
        C963890b56 c963890b56 = (C963890b56) obj;
        return Intrinsics.areEqual(this.LIZ, c963890b56.LIZ) && Intrinsics.areEqual(this.LIZIZ, c963890b56.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c963890b56.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c963890b56.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubmitSpeaker(position=");
        sb.append(this.LIZ);
        sb.append(", speakerId=");
        sb.append(this.LIZIZ);
        sb.append(", effectID=");
        sb.append(this.LIZJ);
        sb.append(", hasSelfTone=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C963890b56() {
        this(null, null, null, Boolean.FALSE);
    }

    public C963890b56(Integer num, String str, String str2, Boolean bool) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = bool;
    }
}
