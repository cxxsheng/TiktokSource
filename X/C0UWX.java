package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.State;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UWX, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UWX implements State {
    public final CharSequence a;

    public C0UWX() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0UWX) && Intrinsics.areEqual(this.a, ((C0UWX) obj).a);
    }

    public final int hashCode() {
        CharSequence charSequence = this.a;
        if (charSequence == null) {
            return 0;
        }
        return charSequence.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InputState(text=");
        sb.append((Object) this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0UWX(int i) {
        this.a = null;
    }
}
