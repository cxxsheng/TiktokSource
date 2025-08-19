package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S0F, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S0F {
    public final boolean LIZ = true;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0S0F)) {
            return false;
        }
        C0S0F c0s0f = (C0S0F) obj;
        return this.LIZ == c0s0f.LIZ && Intrinsics.areEqual(this.LIZIZ, c0s0f.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActionBarParams(showBackBtn=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0S0F(String str) {
        this.LIZIZ = str;
    }
}
