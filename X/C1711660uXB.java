package X;

import android.graphics.Rect;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uXB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1711660uXB {
    public final int LIZ;
    public final int LIZIZ;
    public final Rect LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1711660uXB)) {
            return false;
        }
        C1711660uXB c1711660uXB = (C1711660uXB) obj;
        return this.LIZ == c1711660uXB.LIZ && this.LIZIZ == c1711660uXB.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1711660uXB.LIZJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        Rect rect = this.LIZJ;
        return i + (rect == null ? 0 : rect.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiggViewInfo(centerX=");
        sb.append(this.LIZ);
        sb.append(", centerY=");
        sb.append(this.LIZIZ);
        sb.append(", viewRect=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1711660uXB() {
        this(-1, -1, null);
    }

    public C1711660uXB(int i, int i2, Rect rect) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = rect;
    }
}
