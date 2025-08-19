package X;

import Y.ACallableS421S0100000_34;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.emoji.model.AudioEmoji;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0uN7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class RunnableC1705420uN7 implements Runnable {
    public static final RunnableC1705420uN7 a = new RunnableC1705420uN7();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        List list;
        TransmitHandler transmitHandler;
        ArrayList<C1705400uN5> arrayList = C1705410uN6.LIZJ;
        if (!arrayList.isEmpty()) {
            try {
                Object objClone = arrayList.clone();
                if (objClone instanceof List) {
                    list = (List) objClone;
                } else {
                    list = null;
                }
                arrayList.clear();
                ImTask.callInBackground("IMMessageExposureHelper_mobRunnable", new ACallableS421S0100000_34(list, (List<AudioEmoji>) 49));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ut.IMMessageExposureHelper$mobRunnable$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                IMLog.e("IMMessageLogHelper", "Mob Message Item error" + th);
            }
        }
        if (C1705410uN6.LIZIZ && (transmitHandler = C1705410uN6.LIZ) != null) {
            transmitHandler.postDelayed(C1705410uN6.LJ, 500L);
        }
    }
}
