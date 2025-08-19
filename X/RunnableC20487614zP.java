package X;

import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.task.pendant.LuckyDogPendantManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.14zP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class RunnableC20487614zP implements Runnable {
    public static final RunnableC20487614zP a = new RunnableC20487614zP();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        LuckyDogLogger.i("LuckyDogPendantManager", "releasePendantRunnable");
        LuckyDogPendantManager.p.LIZLLL();
        C20486514zE.LIZJ.LJFF(1);
        LuckyDogPendantManager.g = false;
    }
}
