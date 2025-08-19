package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ce6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1024030ce6 {
    public final String LIZ;
    public final String LIZIZ;
    public final Boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1024030ce6)) {
            return false;
        }
        C1024030ce6 c1024030ce6 = (C1024030ce6) obj;
        return Intrinsics.areEqual(this.LIZ, c1024030ce6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1024030ce6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1024030ce6.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedirectInitInfo(appVersion=");
        sb.append(this.LIZ);
        sb.append(", cdnSourceUrl=");
        sb.append(this.LIZIZ);
        sb.append(", rtsNeedInit=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1024030ce6(String str, Boolean bool, int i) {
        bool = (i & 4) != 0 ? Boolean.TRUE : bool;
        this.LIZ = str;
        this.LIZIZ = null;
        this.LIZJ = bool;
    }
}
