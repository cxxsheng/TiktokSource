package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iFa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1239470iFa {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static final List<RunnableC1239480iFb> LIZJ = Collections.synchronizedList(new ArrayList());
    public static final List<RunnableC1239480iFb> LIZLLL = Collections.synchronizedList(new ArrayList());
    public static final TransmitHandler LJ;

    public static boolean LIZ() {
        return Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TeenLaunchTaskManager_<clinit>_handler");
        LJ = transmitHandler;
    }

    public static void LIZIZ() {
        if (!LIZ()) {
            EnsureManager.ensureNotReachHere("TeenLaunchTaskManager.notifyVideoRenderFirstFrame inUiThread");
            return;
        }
        LIZIZ = true;
        List<RunnableC1239480iFb> firstFrameTaskList = LIZLLL;
        Intrinsics.checkNotNullExpressionValue(firstFrameTaskList, "firstFrameTaskList");
        if (true ^ firstFrameTaskList.isEmpty()) {
            for (RunnableC1239480iFb runnableC1239480iFb : firstFrameTaskList) {
                TransmitHandler transmitHandler = LJ;
                QmiHandler.removeCallbacks2(transmitHandler, runnableC1239480iFb);
                transmitHandler.post(runnableC1239480iFb);
            }
        }
    }

    public static void LIZJ(Function0 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!LIZ()) {
            callback.invoke();
            return;
        }
        if (LIZ) {
            callback.invoke();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("run windowFocus Task: ");
            sb.append(callback);
            sb.append(", directly");
            StringBuilderCache.release(sb);
            return;
        }
        RunnableC1239480iFb runnableC1239480iFb = new RunnableC1239480iFb(callback, false);
        LIZJ.add(runnableC1239480iFb);
        LJ.postDelayed(runnableC1239480iFb, PageSessionHandleDelay.DEFAULT);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("run windowFocus Task: ");
        sb2.append(callback);
        sb2.append(", delay");
        StringBuilderCache.release(sb2);
    }

    public static void LIZLLL(RunnableC1239480iFb runnableC1239480iFb, boolean z) {
        try {
            if (z) {
                LIZLLL.remove(runnableC1239480iFb);
            } else {
                LIZJ.remove(runnableC1239480iFb);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.lau.uti.tee84", "safremta", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "TeenLaunchTaskManager safeRemoveTask error");
        }
    }
}
