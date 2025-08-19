package X;

import com.bytedance.android.gamecp.business.gamedetail.view.GameDetailLynxCardContainer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* renamed from: X.041O, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C041O implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ GameDetailLynxCardContainer a;

    public C041O(GameDetailLynxCardContainer gameDetailLynxCardContainer) {
        this.a = gameDetailLynxCardContainer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.a.requestLayout();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.v.GameDetailLynxCardContainer$removeDefaultPresetHeight$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
