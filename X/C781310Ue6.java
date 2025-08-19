package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ue6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781310Ue6 {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C781310Ue6)) {
            return false;
        }
        C781310Ue6 c781310Ue6 = (C781310Ue6) obj;
        return Intrinsics.areEqual(this.LIZ, c781310Ue6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c781310Ue6.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyPopupInfo(innerIdStr=");
        sb.append(this.LIZ);
        sb.append(", innerResourceTaskName=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C781310Ue6() {
        this("", "");
    }

    public C781310Ue6(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
