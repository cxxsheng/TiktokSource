package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S1W, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S1W {
    public final boolean LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0S1W)) {
            return false;
        }
        C0S1W c0s1w = (C0S1W) obj;
        return this.LIZ == c0s1w.LIZ && this.LIZIZ == c0s1w.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0s1w.LIZJ);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AutoEnhanceParams(lightDetectNeeded=");
        sb.append(this.LIZ);
        sb.append(", lightEnhanceThreshold=");
        sb.append(this.LIZIZ);
        sb.append(", hdrFilterDir=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0S1W() {
        this(false, 0, null);
    }

    public C0S1W(boolean z, int i, String str) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = str;
    }
}
