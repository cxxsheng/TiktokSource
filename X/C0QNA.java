package X;

import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QNA, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QNA {
    public final Fragment LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0QNA) && Intrinsics.areEqual(this.LIZ, ((C0QNA) obj).LIZ);
    }

    public final int hashCode() {
        Fragment fragment = this.LIZ;
        if (fragment == null) {
            return 0;
        }
        return fragment.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMGreetCardContext(fragment=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0QNA(Fragment fragment) {
        this.LIZ = fragment;
    }
}
