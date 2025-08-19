package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bN7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C975060bN7 {
    public final String LIZ;
    public final Integer LIZIZ;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C975060bN7)) {
            return false;
        }
        C975060bN7 c975060bN7 = (C975060bN7) obj;
        return Intrinsics.areEqual(this.LIZ, c975060bN7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c975060bN7.LIZIZ) && this.LIZJ == c975060bN7.LIZJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Integer num = this.LIZIZ;
        return ((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Payload(cardData=");
        sb.append(this.LIZ);
        sb.append(", column=");
        sb.append(this.LIZIZ);
        sb.append(", useNewPreloadType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C975060bN7(String cardData, Integer num, boolean z) {
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        this.LIZ = cardData;
        this.LIZIZ = num;
        this.LIZJ = z;
    }
}
