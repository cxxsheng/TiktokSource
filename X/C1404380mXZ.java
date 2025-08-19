package X;

import android.view.View;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mXZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1404380mXZ {
    public final View LIZ;
    public final View LIZIZ;
    public final View LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1404380mXZ)) {
            return false;
        }
        C1404380mXZ c1404380mXZ = (C1404380mXZ) obj;
        return Intrinsics.areEqual(this.LIZ, c1404380mXZ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1404380mXZ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1404380mXZ.LIZJ);
    }

    public final int hashCode() {
        View view = this.LIZ;
        int iHashCode = (view == null ? 0 : view.hashCode()) * 31;
        View view2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (view2 == null ? 0 : view2.hashCode())) * 31;
        View view3 = this.LIZJ;
        return iHashCode2 + (view3 != null ? view3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareView(contentView=");
        sb.append(this.LIZ);
        sb.append(", avatarView=");
        sb.append(this.LIZIZ);
        sb.append(", publishView=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ() {
        View view = this.LIZ;
        if (view != null) {
            view.setTransitionName(null);
        }
        View view2 = this.LIZIZ;
        if (view2 != null) {
            view2.setTransitionName(null);
        }
        View view3 = this.LIZJ;
        if (view3 != null) {
            view3.setTransitionName(null);
        }
    }

    public C1404380mXZ(View view, View view2, SmartImageView smartImageView) {
        this.LIZ = view;
        this.LIZIZ = view2;
        this.LIZJ = smartImageView;
    }
}
