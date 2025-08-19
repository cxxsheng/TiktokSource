package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bik, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C988470bik {
    public final String LIZ;
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C988470bik)) {
            return false;
        }
        C988470bik c988470bik = (C988470bik) obj;
        return Intrinsics.areEqual(this.LIZ, c988470bik.LIZ) && Intrinsics.areEqual(this.LIZIZ, c988470bik.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HighLightDiamondParams(viewId=");
        sb.append(this.LIZ);
        sb.append(", state=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C988470bik(String str, Integer num) {
        this.LIZ = str;
        this.LIZIZ = num;
    }
}
