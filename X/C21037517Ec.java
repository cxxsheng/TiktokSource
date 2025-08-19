package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.android.live.link.player.MultiPlayerScene;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Ec, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21037517Ec {
    public final MultiPlayerScene LIZ;
    public final ViewGroup LIZIZ;
    public final C21037717Ee LIZJ;
    public final View LIZLLL;
    public final FrameLayout.LayoutParams LJ;
    public final ViewGroup.LayoutParams LJFF;
    public final View LJI;
    public final View LJII;
    public final FrameLayout.LayoutParams LJIIIIZZ;
    public final FrameLayout.LayoutParams LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21037517Ec)) {
            return false;
        }
        C21037517Ec c21037517Ec = (C21037517Ec) obj;
        return this.LIZ == c21037517Ec.LIZ && Intrinsics.areEqual(this.LIZIZ, c21037517Ec.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21037517Ec.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21037517Ec.LIZLLL) && Intrinsics.areEqual(this.LJ, c21037517Ec.LJ) && Intrinsics.areEqual(this.LJFF, c21037517Ec.LJFF) && Intrinsics.areEqual(this.LJI, c21037517Ec.LJI) && Intrinsics.areEqual(this.LJII, c21037517Ec.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c21037517Ec.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c21037517Ec.LJIIIZ);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31;
        View view = this.LJI;
        int iHashCode2 = (iHashCode + (view == null ? 0 : view.hashCode())) * 31;
        View view2 = this.LJII;
        int iHashCode3 = (iHashCode2 + (view2 == null ? 0 : view2.hashCode())) * 31;
        FrameLayout.LayoutParams layoutParams = this.LJIIIIZZ;
        int iHashCode4 = (iHashCode3 + (layoutParams == null ? 0 : layoutParams.hashCode())) * 31;
        FrameLayout.LayoutParams layoutParams2 = this.LJIIIZ;
        return iHashCode4 + (layoutParams2 != null ? layoutParams2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CanvasAnalyzeData(playerScene=");
        sb.append(this.LIZ);
        sb.append(", playerView=");
        sb.append(this.LIZIZ);
        sb.append(", seiLayouts=");
        sb.append(this.LIZJ);
        sb.append(", renderView=");
        sb.append(this.LIZLLL);
        sb.append(", renderLayouts=");
        sb.append(this.LJ);
        sb.append(", playerLayouts=");
        sb.append(this.LJFF);
        sb.append(", topIv=");
        sb.append(this.LJI);
        sb.append(", bottomIv=");
        sb.append(this.LJII);
        sb.append(", topIvLayouts=");
        sb.append(this.LJIIIIZZ);
        sb.append(", bottomIvLayouts=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21037517Ec(MultiPlayerScene playerScene, ViewGroup playerView, C21037717Ee seiLayouts, View renderView, FrameLayout.LayoutParams renderLayouts, ViewGroup.LayoutParams playerLayouts, View view, View view2, FrameLayout.LayoutParams layoutParams, FrameLayout.LayoutParams layoutParams2) {
        Intrinsics.checkNotNullParameter(playerScene, "playerScene");
        Intrinsics.checkNotNullParameter(playerView, "playerView");
        Intrinsics.checkNotNullParameter(seiLayouts, "seiLayouts");
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        Intrinsics.checkNotNullParameter(renderLayouts, "renderLayouts");
        Intrinsics.checkNotNullParameter(playerLayouts, "playerLayouts");
        this.LIZ = playerScene;
        this.LIZIZ = playerView;
        this.LIZJ = seiLayouts;
        this.LIZLLL = renderView;
        this.LJ = renderLayouts;
        this.LJFF = playerLayouts;
        this.LJI = view;
        this.LJII = view2;
        this.LJIIIIZZ = layoutParams;
        this.LJIIIZ = layoutParams2;
    }
}
