package X;

import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gHp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1163980gHp {
    public final Fragment LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1163980gHp) && Intrinsics.areEqual(this.LIZ, ((C1163980gHp) obj).LIZ);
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
        sb.append("SocialBigCardContext(fragment=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1163980gHp(Fragment fragment) {
        this.LIZ = fragment;
    }
}
