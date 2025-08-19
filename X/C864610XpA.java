package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XpA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C864610XpA<T> {
    public static final /* synthetic */ int LJ = 0;
    public final boolean LIZ;
    public final long LIZIZ = 0;
    public final long LIZJ = -1;
    public final T LIZLLL = "search_video_guide_tap.json";

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C864610XpA)) {
            return false;
        }
        C864610XpA c864610XpA = (C864610XpA) obj;
        return this.LIZ == c864610XpA.LIZ && this.LIZIZ == c864610XpA.LIZIZ && this.LIZJ == c864610XpA.LIZJ && Intrinsics.areEqual(this.LIZLLL, c864610XpA.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ ? 1231 : 1237;
        long j = this.LIZIZ;
        int i2 = ((i * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int i3 = (i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        T t2 = this.LIZLLL;
        return i3 + (t2 == null ? 0 : t2.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchGuideData(canShow=");
        sb.append(this.LIZ);
        sb.append(", delay=");
        sb.append(this.LIZIZ);
        sb.append(", duration=");
        sb.append(this.LIZJ);
        sb.append(", source=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C864610XpA(boolean z) {
        this.LIZ = z;
    }
}
