package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Fu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2384309Fu {
    public final boolean LIZ;
    public final CardContextState LIZIZ;

    public C2384309Fu() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2384309Fu)) {
            return false;
        }
        C2384309Fu c2384309Fu = (C2384309Fu) obj;
        return this.LIZ == c2384309Fu.LIZ && Intrinsics.areEqual(this.LIZIZ, c2384309Fu.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        CardContextState cardContextState = this.LIZIZ;
        return i + (cardContextState == null ? 0 : cardContextState.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardFocusState(isGainFocus=");
        sb.append(this.LIZ);
        sb.append(", contextState=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C2384309Fu(int i) {
        this(false, null);
    }

    public C2384309Fu(boolean z, CardContextState cardContextState) {
        this.LIZ = z;
        this.LIZIZ = cardContextState;
    }
}
