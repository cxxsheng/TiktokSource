package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.State;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yHX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1855720yHX implements State {
    public final C1855710yHW a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1855720yHX) && Intrinsics.areEqual(this.a, ((C1855720yHX) obj).a);
    }

    public final int hashCode() {
        C1855710yHW c1855710yHW = this.a;
        if (c1855710yHW == null) {
            return 0;
        }
        return c1855710yHW.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IncentiveIconState2(indicatorDynamicState=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1855720yHX() {
        this(null);
    }

    public C1855720yHX(C1855710yHW c1855710yHW) {
        this.a = c1855710yHW;
    }
}
