package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FBy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C390310FBy {
    public final C0FOV LIZ;
    public final C387540F1h LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final Object LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C390310FBy)) {
            return false;
        }
        C390310FBy c390310FBy = (C390310FBy) obj;
        return Intrinsics.areEqual(this.LIZ, c390310FBy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c390310FBy.LIZIZ) && this.LIZJ == c390310FBy.LIZJ && this.LIZLLL == c390310FBy.LIZLLL && Intrinsics.areEqual(this.LJ, c390310FBy.LJ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TypefaceRequest(fontFamily=");
        sb.append(this.LIZ);
        sb.append(", fontWeight=");
        sb.append(this.LIZIZ);
        sb.append(", fontStyle=");
        sb.append((Object) C0FD4.LIZ(this.LIZJ));
        sb.append(", fontSynthesis=");
        sb.append((Object) C0FIK.LIZ(this.LIZLLL));
        sb.append(", resourceLoaderCacheKey=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        int iHashCode;
        C0FOV c0fov = this.LIZ;
        int iHashCode2 = 0;
        if (c0fov == null) {
            iHashCode = 0;
        } else {
            iHashCode = c0fov.hashCode();
        }
        int i = ((((((iHashCode * 31) + this.LIZIZ.a) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        Object obj = this.LJ;
        if (obj != null) {
            iHashCode2 = obj.hashCode();
        }
        return i + iHashCode2;
    }

    public C390310FBy(C0FOV c0fov, C387540F1h c387540F1h, int i, int i2, Object obj) {
        this.LIZ = c0fov;
        this.LIZIZ = c387540F1h;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = obj;
    }
}
