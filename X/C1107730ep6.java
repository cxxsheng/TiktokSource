package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ep6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1107730ep6 {
    public final C1107600eot LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1107730ep6) && Intrinsics.areEqual(this.LIZ, ((C1107730ep6) obj).LIZ);
    }

    public final int hashCode() {
        C1107600eot c1107600eot = this.LIZ;
        if (c1107600eot == null) {
            return 0;
        }
        return c1107600eot.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoinHotSwitchEvent(coinConf=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1107730ep6(C1107600eot c1107600eot) {
        this.LIZ = c1107600eot;
    }
}
