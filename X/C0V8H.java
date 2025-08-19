package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V8H, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V8H implements C0V3H {
    public final boolean LIZ;
    public final Bundle LIZIZ;
    public final boolean LIZJ;

    public C0V8H() {
        this(false, (Bundle) null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0V8H)) {
            return false;
        }
        C0V8H c0v8h = (C0V8H) obj;
        return this.LIZ == c0v8h.LIZ && Intrinsics.areEqual(this.LIZIZ, c0v8h.LIZIZ) && this.LIZJ == c0v8h.LIZJ;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Bundle bundle = this.LIZIZ;
        return ((i + (bundle == null ? 0 : bundle.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ThemeUIState(isHalfPage=");
        sb.append(this.LIZ);
        sb.append(", pageArguments=");
        sb.append(this.LIZIZ);
        sb.append(", useTitleExtra=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0V8H(Bundle bundle, boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = bundle;
        this.LIZJ = z2;
    }

    public /* synthetic */ C0V8H(boolean z, Bundle bundle, int i) {
        this((i & 2) != 0 ? null : bundle, (i & 1) != 0 ? false : z, (i & 4) != 0);
    }
}
