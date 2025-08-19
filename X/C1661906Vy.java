package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Vy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1661906Vy {
    public final String LIZ = "LiveHotSpotWidget";
    public final String LIZIZ = "VerticalRankEntranceWidget";

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MutexPair(identify1=");
        sb.append(this.LIZ);
        sb.append(", identify2=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        return (this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode();
    }

    public final boolean equals(Object obj) {
        C1661906Vy c1661906Vy = (C1661906Vy) obj;
        if (c1661906Vy == null) {
            return false;
        }
        if ((!Intrinsics.areEqual(c1661906Vy.LIZ, this.LIZ) || !Intrinsics.areEqual(c1661906Vy.LIZIZ, this.LIZIZ)) && (!Intrinsics.areEqual(c1661906Vy.LIZ, this.LIZIZ) || !Intrinsics.areEqual(this.LIZIZ, this.LIZ))) {
            return false;
        }
        return true;
    }
}
