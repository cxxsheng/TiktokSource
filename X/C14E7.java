package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14E7, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14E7 {
    public final Fragment LIZ;
    public ViewGroup LIZIZ;
    public View LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14E7)) {
            return false;
        }
        C14E7 c14e7 = (C14E7) obj;
        return Intrinsics.areEqual(this.LIZ, c14e7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c14e7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c14e7.LIZJ);
    }

    public final int hashCode() {
        Fragment fragment = this.LIZ;
        int iHashCode = (fragment == null ? 0 : fragment.hashCode()) * 31;
        ViewGroup viewGroup = this.LIZIZ;
        int iHashCode2 = (iHashCode + (viewGroup == null ? 0 : viewGroup.hashCode())) * 31;
        View view = this.LIZJ;
        return iHashCode2 + (view != null ? view.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabLandBackViewInfo(containerFragment=");
        sb.append(this.LIZ);
        sb.append(", containerView=");
        sb.append(this.LIZIZ);
        sb.append(", backView=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C14E7() {
        this(null, null, null);
    }

    public C14E7(View view, ViewGroup viewGroup, Fragment fragment) {
        this.LIZ = fragment;
        this.LIZIZ = viewGroup;
        this.LIZJ = view;
    }
}
