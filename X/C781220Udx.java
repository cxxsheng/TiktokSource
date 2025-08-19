package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Udx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781220Udx {
    public String LIZ;
    public final long LIZIZ;
    public final Aweme LIZJ;
    public final float LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C781220Udx)) {
            return false;
        }
        C781220Udx c781220Udx = (C781220Udx) obj;
        return Intrinsics.areEqual(this.LIZ, c781220Udx.LIZ) && this.LIZIZ == c781220Udx.LIZIZ && Intrinsics.areEqual(this.LIZJ, c781220Udx.LIZJ) && Float.compare(this.LIZLLL, c781220Udx.LIZLLL) == 0;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        Aweme aweme = this.LIZJ;
        return ((i + (aweme != null ? aweme.hashCode() : 0)) * 31) + Float.floatToIntBits(this.LIZLLL);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoSpeedScene(eventType=");
        sb.append(this.LIZ);
        sb.append(", timeMillis=");
        sb.append(this.LIZIZ);
        sb.append(", aweme=");
        sb.append(this.LIZJ);
        sb.append(", speed=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C781220Udx() {
        this(null, 0L, null, 1.0f);
    }

    public C781220Udx(String str, long j, Aweme aweme, float f) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = aweme;
        this.LIZLLL = f;
    }
}
