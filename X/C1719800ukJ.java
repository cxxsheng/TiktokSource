package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.State;

/* renamed from: X.0ukJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1719800ukJ implements State {
    public final boolean a;
    public final boolean b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1719800ukJ)) {
            return false;
        }
        C1719800ukJ c1719800ukJ = (C1719800ukJ) obj;
        return this.a == c1719800ukJ.a && this.b == c1719800ukJ.b;
    }

    public final int hashCode() {
        return ((this.a ? 1231 : 1237) * 31) + (this.b ? 1231 : 1237);
    }

    public C1719800ukJ() {
        this(false, false);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomCardState: visible: ");
        sb.append(this.a);
        return StringBuilderCache.release(sb);
    }

    public C1719800ukJ(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }
}
