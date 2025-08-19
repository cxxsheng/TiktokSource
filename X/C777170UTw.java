package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.State;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UTw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777170UTw implements State {
    public final Object a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C777170UTw) && Intrinsics.areEqual(this.a, ((C777170UTw) obj).a);
    }

    public final int hashCode() {
        Object obj = this.a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MenuWidgetState(nothing=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C777170UTw() {
        this(null);
    }

    public C777170UTw(Object obj) {
        this.a = obj;
    }
}
