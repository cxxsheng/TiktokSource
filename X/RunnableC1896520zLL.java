package X;

import android.os.Looper;
import android.os.MessageQueue;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.host.tempo2.preload.TempoPreloadHelper;
import com.bytedance.locallife.tempo2.engine.TempoEngine;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.KotlinNothingValueException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zLL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class RunnableC1896520zLL implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1902950zVi a;
    public final /* synthetic */ String b;

    public RunnableC1896520zLL(C1902950zVi c1902950zVi, String str) {
        this.a = c1902950zVi;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MessageQueue messageQueueMyQueue = Looper.myQueue();
        final C1902950zVi c1902950zVi = this.a;
        final String str = this.b;
        messageQueueMyQueue.addIdleHandler(new MessageQueue.IdleHandler() { // from class: X.0yfV
            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                String strLIZJ;
                C1902950zVi c1902950zVi2 = c1902950zVi;
                int i = 0;
                try {
                    if (Intrinsics.areEqual(c1902950zVi2.LIZIZ(), str)) {
                        String strLIZIZ = c1902950zVi2.LIZIZ();
                        if (Intrinsics.areEqual(strLIZIZ, "proto_tree")) {
                            String strLIZJ2 = c1902950zVi2.LIZJ();
                            if (strLIZJ2 != null && !TempoPreloadHelper.LIZJ) {
                                TempoPreloadHelper.LIZ().LJI(strLIZJ2);
                                return false;
                            }
                        } else if (Intrinsics.areEqual(strLIZIZ, "view_tree") && (strLIZJ = c1902950zVi2.LIZJ()) != null && !TempoPreloadHelper.LIZJ) {
                            TempoEngine.LJIIIIZZ(TempoPreloadHelper.LIZ(), strLIZJ, new C961590b1O(new C961580b1N(c1902950zVi2.LJI()), 2, i));
                        }
                    }
                    return false;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.hos.tempo2.pre1.TempoPreloadHelper$preload$1$1", "queueIdle", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                        return false;
                    }
                    throw new KotlinNothingValueException();
                }
            }
        });
    }
}
