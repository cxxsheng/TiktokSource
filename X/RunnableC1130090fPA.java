package X;

import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.pendant_base.view.block.ScheduleExtendBlock;

/* renamed from: X.0fPA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class RunnableC1130090fPA implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ScheduleExtendBlock a;

    public RunnableC1130090fPA(ScheduleExtendBlock scheduleExtendBlock) {
        this.a = scheduleExtendBlock;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.a.measure(View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE));
        if (this.a.a.getRealStayOnRight()) {
            this.a.a.LLLILZLLLI(false);
        }
    }
}
