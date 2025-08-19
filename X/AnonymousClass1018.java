package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1018, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1018 {
    public final String LIZ;
    public final String LIZIZ;
    public final Float LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass1018)) {
            return false;
        }
        AnonymousClass1018 anonymousClass1018 = (AnonymousClass1018) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass1018.LIZ) && Intrinsics.areEqual(this.LIZIZ, anonymousClass1018.LIZIZ) && Intrinsics.areEqual((Object) this.LIZJ, (Object) anonymousClass1018.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f = this.LIZJ;
        return iHashCode2 + (f != null ? f.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabLandGuideVideoLeaveEvent(aid=");
        sb.append(this.LIZ);
        sb.append(", targetLandTabId=");
        sb.append(this.LIZIZ);
        sb.append(", playProgress=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public AnonymousClass1018(String str, String str2, Float f) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = f;
    }
}
