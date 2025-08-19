package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.shopping.deepfeed.ui.DeepFeedProductRecyclerview;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lV7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1364420lV7 {
    public final RecyclerView LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1364420lV7) && Intrinsics.areEqual(this.LIZ, ((C1364420lV7) obj).LIZ);
    }

    public final int hashCode() {
        RecyclerView recyclerView = this.LIZ;
        if (recyclerView == null) {
            return 0;
        }
        return recyclerView.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(recyclerView=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1364420lV7(DeepFeedProductRecyclerview deepFeedProductRecyclerview) {
        this.LIZ = deepFeedProductRecyclerview;
    }
}
