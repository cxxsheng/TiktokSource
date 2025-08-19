package X;

import android.os.Looper;
import android.os.MessageQueue;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.cube.Cube;
import com.bytedance.locallife.cube.api.i.ICubeGlobalListener;
import com.bytedance.locallife.cube.api.model.FileLoadOptions;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.KotlinNothingValueException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0osX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class RunnableC1494260osX implements Runnable {
    public CallbackRunnable _d_p;
    public final List<String> a;
    public final boolean b;
    public final boolean c;
    public final ScheduledExecutorService d;

    @Override // java.lang.Runnable
    public final void run() {
        Object objCreateFailure;
        final String strRemove;
        try {
            if ((!this.a.isEmpty()) && (strRemove = this.a.remove(0)) != null) {
                final boolean z = this.b;
                final boolean z2 = this.c;
                C952350amU.LIZLLL(new Runnable(this) { // from class: X.0osY
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ RunnableC1494260osX b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        MessageQueue messageQueueMyQueue = Looper.myQueue();
                        final String str = strRemove;
                        final RunnableC1494260osX runnableC1494260osX = this.b;
                        final boolean z3 = z;
                        final boolean z4 = z2;
                        messageQueueMyQueue.addIdleHandler(new MessageQueue.IdleHandler() { // from class: X.0osM
                            @Override // android.os.MessageQueue.IdleHandler
                            public final boolean queueIdle() {
                                final String str2 = str;
                                RunnableC1494260osX runnableC1494260osX2 = runnableC1494260osX;
                                final boolean z5 = z3;
                                final boolean z6 = z4;
                                if (str2 != null) {
                                    try {
                                        ThreadPoolHelper.getSerialExecutor().execute(new Runnable() { // from class: X.0osE
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                Object objCreateFailure2;
                                                String str3 = str2;
                                                boolean z7 = z5;
                                                boolean z8 = z6;
                                                try {
                                                    C1276160jCl<ICubeGlobalListener> c1276160jCl = Cube.LIZ;
                                                    Cube.LIZJ(str3, true, new FileLoadOptions(z7, false), null, z8, 8);
                                                    objCreateFailure2 = Unit.INSTANCE;
                                                    Result.m1866constructorimpl(objCreateFailure2);
                                                } catch (Throwable th) {
                                                    CatcherTrace.reportThrowable(th, "c.b.lo.biz.plu.LynxTemplateDecodePlugin$Companion$scheduleIdleTask$1$1$1$1$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                                    objCreateFailure2 = ResultKt.createFailure(th);
                                                    Result.m1866constructorimpl(objCreateFailure2);
                                                }
                                                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure2);
                                                if (thM1869exceptionOrNullimpl != null) {
                                                    HostServiceUtilsKt.LJJLIIIJJI().ensureNotReachHere(thM1869exceptionOrNullimpl);
                                                }
                                            }
                                        });
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.lo.biz.plu.LynxTemplateDecodePlugin$Companion$scheduleIdleTask$1$1", "queueIdle", "java/lang/Throwable", ProfileManager.VERSION);
                                        Object objCreateFailure2 = ResultKt.createFailure(th);
                                        Result.m1866constructorimpl(objCreateFailure2);
                                        RunnableC1494260osX runnableC1494260osX3 = runnableC1494260osX;
                                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure2);
                                        if (thM1869exceptionOrNullimpl != null) {
                                            runnableC1494260osX3.d.schedule(runnableC1494260osX3, 0L, TimeUnit.MILLISECONDS);
                                            HostServiceUtilsKt.LJJLIIIJJI().ensureNotReachHere(thM1869exceptionOrNullimpl);
                                            return false;
                                        }
                                        throw new KotlinNothingValueException();
                                    }
                                }
                                runnableC1494260osX2.d.schedule(runnableC1494260osX2, 0L, TimeUnit.MILLISECONDS);
                                return false;
                            }
                        });
                    }
                });
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.biz.plu.lyn124", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            HostServiceUtilsKt.LJJLIIIJJI().ensureNotReachHere(thM1869exceptionOrNullimpl);
        }
    }

    public RunnableC1494260osX(List allPreDecodeUrls, boolean z) {
        Intrinsics.checkNotNullParameter(allPreDecodeUrls, "allPreDecodeUrls");
        this.a = allPreDecodeUrls;
        this.b = true;
        this.c = z;
        this.d = ThreadPoolHelper.getScheduledExecutor();
    }
}
