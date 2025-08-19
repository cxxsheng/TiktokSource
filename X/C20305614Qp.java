package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Qp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20305614Qp {
    public final String LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20305614Qp)) {
            return false;
        }
        C20305614Qp c20305614Qp = (C20305614Qp) obj;
        return Intrinsics.areEqual(this.LIZ, c20305614Qp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20305614Qp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20305614Qp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20305614Qp.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SassInAppPermissionBottomBarConfig(contentText=");
        sb.append(this.LIZ);
        sb.append(", actionText=");
        sb.append(this.LIZIZ);
        sb.append(", bottomOffset=");
        sb.append(this.LIZJ);
        sb.append(", dismissTime=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20305614Qp() {
        this(null, null, 16, null);
    }

    public C20305614Qp(String str, String str2, Integer num, Integer num2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
        this.LIZLLL = num2;
    }
}
