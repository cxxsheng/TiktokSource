package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.State;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UTr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777120UTr implements State {
    public final Boolean a;

    public C777120UTr() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C777120UTr) && Intrinsics.areEqual(this.a, ((C777120UTr) obj).a);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraState(open=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C777120UTr(int i) {
        this.a = Boolean.FALSE;
    }
}
