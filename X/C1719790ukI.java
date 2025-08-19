package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.State;

/* renamed from: X.0ukI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1719790ukI implements State {
    public final boolean a;
    public final boolean b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1719790ukI)) {
            return false;
        }
        C1719790ukI c1719790ukI = (C1719790ukI) obj;
        return this.a == c1719790ukI.a && this.b == c1719790ukI.b;
    }

    public final int hashCode() {
        return ((this.a ? 1231 : 1237) * 31) + (this.b ? 1231 : 1237);
    }

    public C1719790ukI() {
        this(false, false);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomCardState: visible: ");
        sb.append(this.a);
        return StringBuilderCache.release(sb);
    }

    public C1719790ukI(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }
}
