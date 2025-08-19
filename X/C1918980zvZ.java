package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zvZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1918980zvZ {
    public static final /* synthetic */ int LIZJ = 0;
    public final C21342218Xh LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1918980zvZ)) {
            return false;
        }
        C1918980zvZ c1918980zvZ = (C1918980zvZ) obj;
        return Intrinsics.areEqual(this.LIZ, c1918980zvZ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1918980zvZ.LIZIZ);
    }

    public final int hashCode() {
        C21342218Xh c21342218Xh = this.LIZ;
        return ((c21342218Xh == null ? 0 : c21342218Xh.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SplashSearchInfo(iconInfo=");
        sb.append(this.LIZ);
        sb.append(", keyword=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1918980zvZ(C21342218Xh c21342218Xh, String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        this.LIZ = c21342218Xh;
        this.LIZIZ = keyword;
    }
}
