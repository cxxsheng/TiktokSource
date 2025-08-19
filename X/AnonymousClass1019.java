package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1019, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1019 {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass1019)) {
            return false;
        }
        AnonymousClass1019 anonymousClass1019 = (AnonymousClass1019) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass1019.LIZ) && Intrinsics.areEqual(this.LIZIZ, anonymousClass1019.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabLandGuideVideoShowEvent(aid=");
        sb.append(this.LIZ);
        sb.append(", targetLandTabId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public AnonymousClass1019(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
