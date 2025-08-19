package X;

import android.graphics.RectF;
import com.bytedance.live.layout.AdjustBase;
import com.bytedance.live.layout.LayoutAlign;
import com.bytedance.live.layout.LayoutScale;
import com.bytedance.live.layout.LayoutStrategy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17F9, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17F9 {
    public final AdjustBase LIZ;
    public final LayoutScale LIZIZ;
    public final LayoutAlign LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final float LJFF;
    public final RectF LJI;
    public final LayoutStrategy LJII;
    public final RectF LJIIIIZZ;
    public final boolean LJIIIZ;
    public final boolean LJIIJ;
    public final int LJIIJJI;

    public C17F9(AdjustBase base, LayoutScale scale, LayoutAlign align, int i, int i2, float f, RectF grid, LayoutStrategy strategy, RectF uiContainer, boolean z, boolean z2, int i3) {
        Intrinsics.checkNotNullParameter(base, "base");
        Intrinsics.checkNotNullParameter(scale, "scale");
        Intrinsics.checkNotNullParameter(align, "align");
        Intrinsics.checkNotNullParameter(grid, "grid");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(uiContainer, "uiContainer");
        this.LIZ = base;
        this.LIZIZ = scale;
        this.LIZJ = align;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = f;
        this.LJI = grid;
        this.LJII = strategy;
        this.LJIIIIZZ = uiContainer;
        this.LJIIIZ = z;
        this.LJIIJ = z2;
        this.LJIIJJI = i3;
    }
}
