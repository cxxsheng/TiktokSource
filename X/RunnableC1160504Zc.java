package X;

import androidx.fragment.app.DialogFragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* renamed from: X.04Zc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class RunnableC1160504Zc implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ DialogFragment a;

    public RunnableC1160504Zc(DialogFragment dialogFragment) {
        this.a = dialogFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.a.dismissAllowingStateLoss();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.con.ful2.NearbyFullScreenFragmentPanel$handleOpenDialog$1$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
