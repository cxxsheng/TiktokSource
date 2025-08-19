package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lGN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1355280lGN {
    public final int LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1355280lGN)) {
            return false;
        }
        C1355280lGN c1355280lGN = (C1355280lGN) obj;
        return this.LIZ == c1355280lGN.LIZ && Intrinsics.areEqual(this.LIZIZ, c1355280lGN.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdHalfWebPageShowParams(delay=");
        sb.append(this.LIZ);
        sb.append(", eventType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1355280lGN(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
