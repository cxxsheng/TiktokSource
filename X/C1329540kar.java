package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kar, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1329540kar {
    public final boolean LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1329540kar)) {
            return false;
        }
        C1329540kar c1329540kar = (C1329540kar) obj;
        return this.LIZ == c1329540kar.LIZ && Intrinsics.areEqual(this.LIZIZ, c1329540kar.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NegativeContentState(hasBackground=");
        sb.append(this.LIZ);
        sb.append(", tips=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1329540kar() {
        this(false, null);
    }

    public C1329540kar(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = str;
    }
}
