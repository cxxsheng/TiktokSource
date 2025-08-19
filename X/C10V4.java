package X;

import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10V4, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10V4 {
    public final LightenImageRequestBuilder LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final C373370Edg<Integer> LIZLLL;
    public final Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10V4)) {
            return false;
        }
        C10V4 c10v4 = (C10V4) obj;
        return Intrinsics.areEqual(this.LIZ, c10v4.LIZ) && this.LIZIZ == c10v4.LIZIZ && this.LIZJ == c10v4.LIZJ && Intrinsics.areEqual(this.LIZLLL, c10v4.LIZLLL) && Intrinsics.areEqual(this.LJ, c10v4.LJ);
    }

    public final int hashCode() {
        LightenImageRequestBuilder lightenImageRequestBuilder = this.LIZ;
        int iHashCode = (((((lightenImageRequestBuilder == null ? 0 : lightenImageRequestBuilder.hashCode()) * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        C373370Edg<Integer> c373370Edg = this.LIZLLL;
        int iHashCode2 = (iHashCode + (c373370Edg == null ? 0 : c373370Edg.hashCode())) * 31;
        Integer num = this.LJ;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageColorConfig(imageBuilder=");
        sb.append(this.LIZ);
        sb.append(", color=");
        sb.append(this.LIZIZ);
        sb.append(", useDefaultBackground=");
        sb.append(this.LIZJ);
        sb.append(", colorFuture=");
        sb.append(this.LIZLLL);
        sb.append(", uriHashCode=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C10V4(LightenImageRequestBuilder lightenImageRequestBuilder, int i, boolean z, C373370Edg<Integer> c373370Edg, Integer num) {
        this.LIZ = lightenImageRequestBuilder;
        this.LIZIZ = i;
        this.LIZJ = z;
        this.LIZLLL = c373370Edg;
        this.LJ = num;
    }
}
