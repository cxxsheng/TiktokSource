package X;

import android.view.animation.Animation;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ama, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C276970Ama {
    public final Animation LIZ;
    public final Animation LIZIZ;

    public C276970Ama() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C276970Ama)) {
            return false;
        }
        C276970Ama c276970Ama = (C276970Ama) obj;
        return Intrinsics.areEqual(this.LIZ, c276970Ama.LIZ) && Intrinsics.areEqual(this.LIZIZ, c276970Ama.LIZIZ);
    }

    public final int hashCode() {
        Animation animation = this.LIZ;
        int iHashCode = (animation == null ? 0 : animation.hashCode()) * 31;
        Animation animation2 = this.LIZIZ;
        return iHashCode + (animation2 != null ? animation2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnimationSpec(inAnimation=");
        sb.append(this.LIZ);
        sb.append(", outAnimation=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C276970Ama(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
    }
}
