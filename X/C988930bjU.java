package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bjU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C988930bjU {
    public final String LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C988930bjU)) {
            return false;
        }
        C988930bjU c988930bjU = (C988930bjU) obj;
        return Intrinsics.areEqual(this.LIZ, c988930bjU.LIZ) && Intrinsics.areEqual(this.LIZIZ, c988930bjU.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c988930bjU.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayDiamondAnimationParams(viewId=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(", dialog_state=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C988930bjU(String str, String str2) {
        this(str, str2, -1);
    }

    public C988930bjU(String str, String str2, Integer num) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
    }
}
