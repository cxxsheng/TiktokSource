package X;

import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Eq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21038917Eq {
    public final RectF LIZ;
    public final C17FV LIZIZ;
    public final C0URY LIZJ;

    public /* synthetic */ C21038917Eq() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21038917Eq)) {
            return false;
        }
        C21038917Eq c21038917Eq = (C21038917Eq) obj;
        return Intrinsics.areEqual(this.LIZ, c21038917Eq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21038917Eq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21038917Eq.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        C0URY c0ury = this.LIZJ;
        return iHashCode + (c0ury == null ? 0 : c0ury.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayoutDescriptor(grid=");
        sb.append(this.LIZ);
        sb.append(", visibleAreaRule=");
        sb.append(this.LIZIZ);
        sb.append(", bussinessData=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21038917Eq(RectF grid, C17FV visibleAreaRule, C0URY c0ury) {
        Intrinsics.checkNotNullParameter(grid, "grid");
        Intrinsics.checkNotNullParameter(visibleAreaRule, "visibleAreaRule");
        this.LIZ = grid;
        this.LIZIZ = visibleAreaRule;
        this.LIZJ = c0ury;
    }
}
