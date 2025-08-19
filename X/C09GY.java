package X;

import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.widget.NestedScrollingRecyclerView;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.09GY, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09GY implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ NestedScrollingRecyclerView a;

    public C09GY(NestedScrollingRecyclerView nestedScrollingRecyclerView) {
        this.a = nestedScrollingRecyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        int iCoerceAtMost;
        if (UiExtKt.LJI().getResources().getConfiguration().orientation == 2) {
            z = true;
        } else {
            z = false;
        }
        int screenWidth = UIUtils.getScreenWidth(UiExtKt.LJI());
        int screenHeight = UIUtils.getScreenHeight(UiExtKt.LJI());
        if (z) {
            iCoerceAtMost = RangesKt___RangesKt.coerceAtLeast(screenWidth, screenHeight);
        } else {
            iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(screenWidth, screenHeight);
        }
        int iDp2px = (iCoerceAtMost - UnitUtils.dp2px(540)) / 2;
        if (iDp2px < 0) {
            iDp2px = 0;
        }
        this.a.setPadding(iDp2px, 0, iDp2px, 0);
    }
}
