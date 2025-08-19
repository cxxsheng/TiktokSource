package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.State;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UU3, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UU3 implements State {
    public final Boolean a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0UU3) && Intrinsics.areEqual(this.a, ((C0UU3) obj).a);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContinuesState(simpleHalfMode=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0UU3() {
        this(null);
    }

    public C0UU3(Boolean bool) {
        this.a = bool;
    }
}
