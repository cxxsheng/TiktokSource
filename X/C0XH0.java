package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XH0, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XH0<Key> {
    public final String LIZ;
    public final C0XH1<Key> LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0XH0)) {
            return false;
        }
        C0XH0 c0xh0 = (C0XH0) obj;
        return Intrinsics.areEqual(this.LIZ, c0xh0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0xh0.LIZIZ) && this.LIZJ == c0xh0.LIZJ && this.LIZLLL == c0xh0.LIZLLL && this.LJ == c0xh0.LJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C0XH1<Key> c0xh1 = this.LIZIZ;
        int iHashCode2 = c0xh1 == null ? 0 : c0xh1.hashCode();
        long j = this.LIZJ;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZLLL;
        return ((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EzPagingMonitorInfo(sceneName=");
        sb.append(this.LIZ);
        sb.append(", pagingParam=");
        sb.append(this.LIZIZ);
        sb.append(", triggerTime=");
        sb.append(this.LIZJ);
        sb.append(", duration=");
        sb.append(this.LIZLLL);
        sb.append(", success=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0XH0(String sceneName, C0XH1<Key> c0xh1, long j, long j2, boolean z) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        this.LIZ = sceneName;
        this.LIZIZ = c0xh1;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = z;
    }
}
