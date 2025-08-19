package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vkY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758390vkY {
    public final boolean LIZ;
    public final String LIZIZ;

    public C1758390vkY() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1758390vkY)) {
            return false;
        }
        C1758390vkY c1758390vkY = (C1758390vkY) obj;
        return this.LIZ == c1758390vkY.LIZ && Intrinsics.areEqual(this.LIZIZ, c1758390vkY.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CustomData(isExpanding=");
        sb.append(this.LIZ);
        sb.append(", timeString=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1758390vkY(int i) {
        this(false, null);
    }

    public C1758390vkY(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = str;
    }
}
