package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c0g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C999590c0g {
    public final boolean LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C999590c0g)) {
            return false;
        }
        C999590c0g c999590c0g = (C999590c0g) obj;
        return this.LIZ == c999590c0g.LIZ && Intrinsics.areEqual(this.LIZIZ, c999590c0g.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FullRefreshEvent(isTriggeredByNav=");
        sb.append(this.LIZ);
        sb.append(", poiId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C999590c0g(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = str;
    }
}
