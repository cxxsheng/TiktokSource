package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.State;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uZJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1712980uZJ implements State {
    public final boolean a;
    public final C1712920uZD b;

    public C1712980uZJ() {
        this(3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1712980uZJ)) {
            return false;
        }
        C1712980uZJ c1712980uZJ = (C1712980uZJ) obj;
        return this.a == c1712980uZJ.a && Intrinsics.areEqual(this.b, c1712980uZJ.b);
    }

    public final int hashCode() {
        int i = (this.a ? 1231 : 1237) * 31;
        C1712920uZD c1712920uZD = this.b;
        return i + (c1712920uZD == null ? 0 : c1712920uZD.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GreetingEmojiBarSate(show=");
        sb.append(this.a);
        sb.append(", data=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1712980uZJ(int i) {
        this(false, null);
    }

    public C1712980uZJ(boolean z, C1712920uZD c1712920uZD) {
        this.a = z;
        this.b = c1712920uZD;
    }

    public static C1712980uZJ LIZ(C1712980uZJ c1712980uZJ, boolean z, C1712920uZD c1712920uZD, int i) {
        if ((i & 1) != 0) {
            z = c1712980uZJ.a;
        }
        if ((i & 2) != 0) {
            c1712920uZD = c1712980uZJ.b;
        }
        c1712980uZJ.getClass();
        return new C1712980uZJ(z, c1712920uZD);
    }
}
