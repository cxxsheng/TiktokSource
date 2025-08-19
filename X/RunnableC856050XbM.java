package X;

import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorOccasionManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XbM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class RunnableC856050XbM implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;

    public RunnableC856050XbM(boolean z) {
        this.a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strRQ;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null && (strRQ = bottomTabAbility.rQ()) != null) {
            boolean z = this.a;
            DialogMonitorOccasionManager.LIZ.getClass();
            if (!Intrinsics.areEqual(DialogMonitorOccasionManager.LJ, strRQ) || z) {
                DialogMonitorOccasionManager.LJ = strRQ;
                DialogMonitorOccasionManager.LIZLLL(strRQ);
            }
        }
    }
}
