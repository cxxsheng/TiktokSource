package X;

import com.airbnb.lottie.LottieComposition;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lHA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1355770lHA {
    public final LottieComposition LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1355770lHA) && Intrinsics.areEqual(this.LIZ, ((C1355770lHA) obj).LIZ);
    }

    public final int hashCode() {
        LottieComposition lottieComposition = this.LIZ;
        if (lottieComposition == null) {
            return 0;
        }
        return lottieComposition.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommerceEggPreloadResource(lottieComposition=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1355770lHA(LottieComposition lottieComposition) {
        this.LIZ = lottieComposition;
    }
}
