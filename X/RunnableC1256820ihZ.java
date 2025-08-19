package X;

import com.ss.android.ugc.aweme.homepage.quickshoot.FamiliarStoryTask;
import com.ss.android.ugc.aweme.impl.AppUpdateService;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0ihZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1256820ihZ implements Runnable {
    public static final RunnableC1256820ihZ a = new RunnableC1256820ihZ();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        Lego.Transaction transaction = Lego.INSTANCE.transaction("MainFirstFocused");
        transaction.add((LegoTask) new FamiliarStoryTask());
        LegoRequest checkUpdateTask = AppUpdateService.LIZ().getCheckUpdateTask();
        if (checkUpdateTask != null) {
            transaction.add(checkUpdateTask);
        }
        transaction.commit();
    }
}
