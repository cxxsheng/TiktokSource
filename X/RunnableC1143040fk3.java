package X;

import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.taskpage.ITaskPage;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0fk3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class RunnableC1143040fk3 implements Runnable {
    public static final RunnableC1143040fk3 a = new RunnableC1143040fk3();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        ITaskPage taskPage = GoldBoosterDowngradeImpl.LIZ().getTaskPage();
        if (taskPage != null) {
            taskPage.tryHideMoneyGrowthFragment();
        }
    }
}
