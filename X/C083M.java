package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.083M, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C083M {
    public final View LIZ;
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C083M)) {
            return false;
        }
        C083M c083m = (C083M) obj;
        return Intrinsics.areEqual(this.LIZ, c083m.LIZ) && Intrinsics.areEqual(this.LIZIZ, c083m.LIZIZ);
    }

    public final int hashCode() {
        View view = this.LIZ;
        int iHashCode = (view == null ? 0 : view.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FooterConfig(loadMoreEmptyView=");
        sb.append(this.LIZ);
        sb.append(", height=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C083M() {
        this(null, null);
    }

    public C083M(View view, Integer num) {
        this.LIZ = view;
        this.LIZIZ = num;
    }
}
