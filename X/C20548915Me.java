package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.State;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Me, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20548915Me implements State {
    public final C1E1A a;
    public final C19900912my b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20548915Me)) {
            return false;
        }
        C20548915Me c20548915Me = (C20548915Me) obj;
        return Intrinsics.areEqual(this.a, c20548915Me.a) && Intrinsics.areEqual(this.b, c20548915Me.b);
    }

    public final int hashCode() {
        C1E1A c1e1a = this.a;
        int iHashCode = (c1e1a == null ? 0 : c1e1a.hashCode()) * 31;
        C19900912my c19900912my = this.b;
        return iHashCode + (c19900912my != null ? c19900912my.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FormatLiveMessageState(message=");
        sb.append(this.a);
        sb.append(", promotionCardStatus=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20548915Me() {
        this(null, null);
    }

    public C20548915Me(C1E1A c1e1a, C19900912my c19900912my) {
        this.a = c1e1a;
        this.b = c19900912my;
    }
}
