package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Hv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19518411Hv {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19518411Hv)) {
            return false;
        }
        C19518411Hv c19518411Hv = (C19518411Hv) obj;
        return Intrinsics.areEqual(this.LIZ, c19518411Hv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19518411Hv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19518411Hv.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabLandGuideEntranceInfo(enterMethod=");
        sb.append(this.LIZ);
        sb.append(", from_group_id=");
        sb.append(this.LIZIZ);
        sb.append(", author_id=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19518411Hv(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
