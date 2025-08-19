package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F0J, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F0J {
    public final float LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0F0J)) {
            return false;
        }
        C0F0J c0f0j = (C0F0J) obj;
        return C386750EzG.LIZIZ(this.LIZ, c0f0j.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0f0j.LIZIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoverConfig(height=");
        sb.append((Object) C386750EzG.LIZJ(this.LIZ));
        sb.append(", coverUrl=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.LIZ) * 31) + this.LIZIZ.hashCode();
    }

    public C0F0J(float f, String coverUrl) {
        Intrinsics.checkNotNullParameter(coverUrl, "coverUrl");
        this.LIZ = f;
        this.LIZIZ = coverUrl;
    }
}
