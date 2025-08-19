package X;

import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.window.shop.innerflow.holder.element.barrage.BarrageRecycleView;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OJz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C621720OJz {
    public static final void LIZ(BarrageRecycleView barrageRecycleView, int i, Interpolator interpolator) {
        Intrinsics.checkNotNullParameter(barrageRecycleView, "<this>");
        RecyclerView.LayoutManager layoutManager = barrageRecycleView.getLayoutManager();
        if (layoutManager == null || barrageRecycleView.isLayoutFrozen()) {
            return;
        }
        if (!layoutManager.canScrollHorizontally()) {
            i = 0;
        }
        layoutManager.canScrollVertically();
        if (i != 0) {
            barrageRecycleView.mViewFlinger.smoothScrollBy(i, 0, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, interpolator);
        }
    }
}
