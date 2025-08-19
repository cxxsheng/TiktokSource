package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.State;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uZL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1713000uZL implements State {
    public final boolean a;
    public final C575790MbO b;

    public C1713000uZL() {
        this(3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1713000uZL)) {
            return false;
        }
        C1713000uZL c1713000uZL = (C1713000uZL) obj;
        return this.a == c1713000uZL.a && Intrinsics.areEqual(this.b, c1713000uZL.b);
    }

    public final int hashCode() {
        int i = (this.a ? 1231 : 1237) * 31;
        C575790MbO c575790MbO = this.b;
        return i + (c575790MbO == null ? 0 : c575790MbO.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SayHelloState(show=");
        sb.append(this.a);
        sb.append(", data=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1713000uZL(int i) {
        this(false, null);
    }

    public C1713000uZL(boolean z, C575790MbO c575790MbO) {
        this.a = z;
        this.b = c575790MbO;
    }
}
