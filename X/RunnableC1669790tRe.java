package X;

import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.pad_api.experiment.PadLongPressSpeedExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0tRe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class RunnableC1669790tRe implements Runnable {
    public static final RunnableC1669790tRe a = new RunnableC1669790tRe();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        C1669780tRd.q = 0L;
        C1669780tRd.r = null;
        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), PadLongPressSpeedExperiment.LIZ().LJI(), null, null, 0, false, null, false, 252, null);
    }
}
