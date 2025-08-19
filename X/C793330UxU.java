package X;

import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UxU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C793330UxU implements C039G {
    public final boolean LIZ;
    public final Fragment LIZIZ;

    public C793330UxU() {
        this(3, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C793330UxU)) {
            return false;
        }
        C793330UxU c793330UxU = (C793330UxU) obj;
        return this.LIZ == c793330UxU.LIZ && Intrinsics.areEqual(this.LIZIZ, c793330UxU.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Fragment fragment = this.LIZIZ;
        return i + (fragment == null ? 0 : fragment.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageChangePageModel(userVisibleHint=");
        sb.append(this.LIZ);
        sb.append(", curFragment=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C793330UxU(int i, boolean z) {
        this((Fragment) null, (i & 1) != 0 ? false : z);
    }

    public C793330UxU(Fragment fragment, boolean z) {
        this.LIZ = z;
        this.LIZIZ = fragment;
    }
}
