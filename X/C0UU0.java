package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.State;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UU0, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UU0 implements State {
    public final Boolean a;

    public C0UU0() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0UU0) && Intrinsics.areEqual(this.a, ((C0UU0) obj).a);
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
        sb.append("GifSearchState(show=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0UU0(int i) {
        this(Boolean.FALSE);
    }

    public C0UU0(Boolean bool) {
        this.a = bool;
    }
}
