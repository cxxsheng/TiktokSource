package X;

import android.view.SurfaceView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16pv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20938416pv extends AbstractC20938816pz {
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SurfaceRenderView(render=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20938416pv(SurfaceView surfaceView) {
        super(surfaceView, true);
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20938416pv(SurfaceView surfaceView, boolean z) {
        super(surfaceView, z);
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
    }
}
