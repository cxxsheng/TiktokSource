package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03k1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C970203k1 {
    public final View LIZ;
    public final List<View> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C970203k1)) {
            return false;
        }
        C970203k1 c970203k1 = (C970203k1) obj;
        return Intrinsics.areEqual(this.LIZ, c970203k1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c970203k1.LIZIZ);
    }

    public final int hashCode() {
        View view = this.LIZ;
        int iHashCode = (view == null ? 0 : view.hashCode()) * 31;
        List<View> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TouchScaleViewConfig(targetView=");
        sb.append(this.LIZ);
        sb.append(", scaleView=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C970203k1(View view, List<? extends View> list) {
        this.LIZ = view;
        this.LIZIZ = list;
    }
}
