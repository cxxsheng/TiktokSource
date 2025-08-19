package X;

import android.animation.LayoutTransition;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zqq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C916610Zqq {
    public final ViewGroup LIZ;
    public final LayoutTransition LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C916610Zqq)) {
            return false;
        }
        C916610Zqq c916610Zqq = (C916610Zqq) obj;
        return Intrinsics.areEqual(this.LIZ, c916610Zqq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c916610Zqq.LIZIZ);
    }

    public final int hashCode() {
        ViewGroup viewGroup = this.LIZ;
        int iHashCode = (viewGroup == null ? 0 : viewGroup.hashCode()) * 31;
        LayoutTransition layoutTransition = this.LIZIZ;
        return iHashCode + (layoutTransition != null ? layoutTransition.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PriorityLayoutTransition(parentViewGroup=");
        sb.append(this.LIZ);
        sb.append(", layoutTransition=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C916610Zqq(ViewGroup viewGroup, LayoutTransition layoutTransition) {
        this.LIZ = viewGroup;
        this.LIZIZ = layoutTransition;
    }
}
