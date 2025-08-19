package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vc6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1753150vc6 {
    public static int LIZLLL;
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FoldStatus(status=");
        sb.append(this.LIZ);
        sb.append(", firstShowingSubType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        return this.LIZJ;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C1753150vc6.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.feature.aggregationbar.FoldStatus");
        C1753150vc6 c1753150vc6 = (C1753150vc6) obj;
        if (this.LIZ == c1753150vc6.LIZ && this.LIZIZ == c1753150vc6.LIZIZ && this.LIZJ == c1753150vc6.LIZJ) {
            return true;
        }
        return false;
    }

    public C1753150vc6(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        int i3 = LIZLLL;
        LIZLLL = i3 + 1;
        this.LIZJ = i3;
    }
}
