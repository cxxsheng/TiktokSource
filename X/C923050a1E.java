package X;

import android.graphics.Rect;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a1E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C923050a1E {
    public static final C923050a1E LJ = new C923050a1E(null, 0, 15);
    public final boolean LIZ;
    public final Rect LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public C923050a1E() {
        this(null, 0, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C923050a1E)) {
            return false;
        }
        C923050a1E c923050a1E = (C923050a1E) obj;
        return this.LIZ == c923050a1E.LIZ && Intrinsics.areEqual(this.LIZIZ, c923050a1E.LIZIZ) && this.LIZJ == c923050a1E.LIZJ && this.LIZLLL == c923050a1E.LIZLLL;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Rect rect = this.LIZIZ;
        return ((((i + (rect == null ? 0 : rect.hashCode())) * 31) + this.LIZJ) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PartRenderConfig(ellipsis=");
        sb.append(this.LIZ);
        sb.append(", textBackgroundPaddings=");
        sb.append(this.LIZIZ);
        sb.append(", textBackgroundRadius=");
        sb.append(this.LIZJ);
        sb.append(", textImageGap=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C923050a1E(Rect rect, int i, int i2) {
        this(false, (i2 & 2) != 0 ? null : rect, (i2 & 4) != 0 ? 0 : i, 0);
    }

    public C923050a1E(boolean z, Rect rect, int i, int i2) {
        this.LIZ = z;
        this.LIZIZ = rect;
        this.LIZJ = i;
        this.LIZLLL = i2;
    }
}
