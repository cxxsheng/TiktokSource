package X;

import android.view.ViewGroup;
import com.bytedance.android.livesdk.preview.merge.IPreviewDynamicWidget;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a5X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C925720a5X {
    public final IPreviewDynamicWidget LIZ;
    public final ViewGroup LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C925720a5X)) {
            return false;
        }
        C925720a5X c925720a5X = (C925720a5X) obj;
        return Intrinsics.areEqual(this.LIZ, c925720a5X.LIZ) && Intrinsics.areEqual(this.LIZIZ, c925720a5X.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        ViewGroup viewGroup = this.LIZIZ;
        return iHashCode + (viewGroup == null ? 0 : viewGroup.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DynamicWithContianer(widget=");
        sb.append(this.LIZ);
        sb.append(", container=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C925720a5X(IPreviewDynamicWidget widget, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.LIZ = widget;
        this.LIZIZ = viewGroup;
    }
}
