package X;

import android.util.TypedValue;
import android.view.View;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0DVo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C344450DVo extends PagerSnapHelper {
    public InterfaceC344340DVd LIZ;
    public final int LIZIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 35, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;

    public final void LIZ(RecyclerView.LayoutManager layoutManager) {
        View viewFindViewByPosition = layoutManager.findViewByPosition(layoutManager.getItemCount() - 2);
        if (viewFindViewByPosition != null && layoutManager.getWidth() - layoutManager.getDecoratedLeft(viewFindViewByPosition) > this.LIZIZ && !this.LJ) {
            this.LJ = true;
            InterfaceC344340DVd interfaceC344340DVd = this.LIZ;
            if (interfaceC344340DVd != null) {
                interfaceC344340DVd.LIZ();
            }
        }
    }

    @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
    public final View findSnapView(RecyclerView.LayoutManager layoutManager) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        if (!this.LIZJ && !this.LIZLLL) {
            return super.findSnapView(layoutManager);
        }
        LIZ(layoutManager);
        if (this.LJ) {
            return layoutManager.findViewByPosition(layoutManager.getItemCount() - 1);
        }
        int itemCount = layoutManager.getItemCount() - 2;
        View viewFindSnapView = super.findSnapView(layoutManager);
        if (viewFindSnapView == null) {
            return null;
        }
        if (layoutManager.getPosition(viewFindSnapView) == itemCount) {
            return layoutManager.findViewByPosition(itemCount - 1);
        }
        return viewFindSnapView;
    }

    @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
    public final int findTargetSnapPosition(RecyclerView.LayoutManager layoutManager, int i, int i2) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        if (!this.LIZJ && !this.LIZLLL) {
            return super.findTargetSnapPosition(layoutManager, i, i2);
        }
        LIZ(layoutManager);
        if (this.LJ) {
            return layoutManager.getItemCount() - 1;
        }
        int iFindTargetSnapPosition = super.findTargetSnapPosition(layoutManager, i, i2);
        if (iFindTargetSnapPosition == layoutManager.getItemCount() - 2) {
            return iFindTargetSnapPosition - 1;
        }
        return iFindTargetSnapPosition;
    }
}
