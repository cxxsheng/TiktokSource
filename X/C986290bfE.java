package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bfE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C986290bfE {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C986290bfE)) {
            return false;
        }
        C986290bfE c986290bfE = (C986290bfE) obj;
        return Intrinsics.areEqual(this.LIZ, c986290bfE.LIZ) && Intrinsics.areEqual(this.LIZIZ, c986290bfE.LIZIZ);
    }

    public final int hashCode() {
        return (this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append('/');
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public C986290bfE(String channel, String bundle) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.LIZ = channel;
        this.LIZIZ = bundle;
    }
}
