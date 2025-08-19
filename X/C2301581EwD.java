package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EwD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301581EwD {
    public final String LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2301581EwD)) {
            return false;
        }
        C2301581EwD c2301581EwD = (C2301581EwD) obj;
        return Intrinsics.areEqual(this.LIZ, c2301581EwD.LIZ) && this.LIZIZ == c2301581EwD.LIZIZ && this.LIZJ == c2301581EwD.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECPromotionListToastContent(content=");
        sb.append(this.LIZ);
        sb.append(", explainSamePromotion=");
        sb.append(this.LIZIZ);
        sb.append(", msgType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C2301581EwD(String str) {
        this(str, false, -1);
    }

    public C2301581EwD(String str, boolean z, int i) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = i;
    }
}
