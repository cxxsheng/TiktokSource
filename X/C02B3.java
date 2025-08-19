package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02B3, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02B3 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final int hashCode() {
        String str;
        int iHashCode = this.LIZJ.hashCode() * 31;
        int iHashCode2 = 0;
        if (C337620D5h.LIZJ(this.LIZIZ)) {
            String str2 = this.LIZIZ;
            if (str2 != null) {
                iHashCode2 = str2.hashCode();
            }
        } else if (C337620D5h.LIZJ(this.LIZ) && (str = this.LIZ) != null) {
            iHashCode2 = str.hashCode();
        }
        return iHashCode + iHashCode2;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CacheKey(promotionId:");
        sb.append(this.LIZ);
        sb.append(", productId:");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C02B3)) {
            return false;
        }
        C02B3 c02b3 = (C02B3) obj;
        if (!Intrinsics.areEqual(c02b3.LIZJ, this.LIZJ)) {
            return false;
        }
        if (C337620D5h.LIZJ(c02b3.LIZIZ)) {
            return Intrinsics.areEqual(this.LIZIZ, c02b3.LIZIZ);
        }
        if (!C337620D5h.LIZJ(c02b3.LIZ)) {
            return false;
        }
        return Intrinsics.areEqual(this.LIZ, c02b3.LIZ);
    }

    public C02B3(String str, String str2, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = scene;
        if (str == null || str.length() == 0) {
            if (str2 == null || str2.length() == 0) {
                throw new IllegalArgumentException("promotionId 和 productId 不能都为空");
            }
        }
    }
}
