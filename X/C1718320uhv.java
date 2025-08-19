package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.State;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uhv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1718320uhv implements State {
    public final C1719250ujQ a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1718320uhv) && Intrinsics.areEqual(this.a, ((C1718320uhv) obj).a);
    }

    public final int hashCode() {
        C1719250ujQ c1719250ujQ = this.a;
        if (c1719250ujQ == null) {
            return 0;
        }
        return c1719250ujQ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioWidgetState(channel=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1718320uhv() {
        this(null);
    }

    public C1718320uhv(C1719250ujQ c1719250ujQ) {
        this.a = c1719250ujQ;
    }
}
