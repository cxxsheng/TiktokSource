package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hzb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1229560hzb implements InterfaceC534800KrT {
    public final Aweme LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1229560hzb)) {
            return false;
        }
        C1229560hzb c1229560hzb = (C1229560hzb) obj;
        return Intrinsics.areEqual(this.LIZ, c1229560hzb.LIZ) && this.LIZIZ == c1229560hzb.LIZIZ && this.LIZJ == c1229560hzb.LIZJ;
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        return ((((aweme == null ? 0 : aweme.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardPercentChangedEvent(aweme=");
        sb.append(this.LIZ);
        sb.append(", position=");
        sb.append(this.LIZIZ);
        sb.append(", percent=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1229560hzb(int i, int i2, Aweme aweme) {
        this.LIZ = aweme;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
