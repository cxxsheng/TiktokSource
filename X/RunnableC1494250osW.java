package X;

import android.os.Looper;
import android.os.MessageQueue;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aweme.cube.Cube;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeGlobalListener;
import com.bytedance.ies.ugc.aweme.cube.api.model.FileLoadOptions;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.KotlinNothingValueException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0osW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class RunnableC1494250osW implements Runnable {
    public CallbackRunnable _d_p;
    public final List<String> a;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final ScheduledExecutorService e;

    @Override // java.lang.Runnable
    public final void run() {
        Object objCreateFailure;
        final String strRemove;
        try {
            if ((!this.a.isEmpty()) && (strRemove = this.a.remove(0)) != null) {
                final boolean z = this.b;
                final boolean z2 = this.c;
                ThreadUtils.runOnUiThread(new Runnable(this) { // from class: X.0osZ
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ RunnableC1494250osW b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        MessageQueue messageQueueMyQueue = Looper.myQueue();
                        final String str = strRemove;
                        final RunnableC1494250osW runnableC1494250osW = this.b;
                        final boolean z3 = z;
                        final boolean z4 = z2;
                        messageQueueMyQueue.addIdleHandler(new MessageQueue.IdleHandler() { // from class: X.0osN
                            @Override // android.os.MessageQueue.IdleHandler
                            public final boolean queueIdle() {
                                final String str2 = str;
                                RunnableC1494250osW runnableC1494250osW2 = runnableC1494250osW;
                                final boolean z5 = z3;
                                final boolean z6 = z4;
                                if (str2 != null) {
                                    try {
                                        ThreadPoolHelper.getSerialExecutor().execute(new Runnable() { // from class: X.0okT
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                Object objCreateFailure2;
                                                String str3 = str2;
                                                boolean z7 = z5;
                                                boolean z8 = z6;
                                                try {
                                                    ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet = Cube.LIZ;
                                                    Cube.LIZJ(str3, true, new FileLoadOptions(z7, false), null, z8, 20);
                                                    objCreateFailure2 = Unit.INSTANCE;
                                                    Result.m1866constructorimpl(objCreateFailure2);
                                                } catch (Throwable th) {
                                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lau.PoiLynxTemplatePredecodeTask$Companion$scheduleIdleTask$2$1$1$1$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                                    objCreateFailure2 = ResultKt.createFailure(th);
                                                    Result.m1866constructorimpl(objCreateFailure2);
                                                }
                                                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure2);
                                                if (thM1869exceptionOrNullimpl != null) {
                                                    Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl);
                                                }
                                            }
                                        });
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lau.PoiLynxTemplatePredecodeTask$Companion$scheduleIdleTask$2$1", "queueIdle", "java/lang/Throwable", ProfileManager.VERSION);
                                        Object objCreateFailure2 = ResultKt.createFailure(th);
                                        Result.m1866constructorimpl(objCreateFailure2);
                                        RunnableC1494250osW runnableC1494250osW3 = runnableC1494250osW;
                                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure2);
                                        if (thM1869exceptionOrNullimpl != null) {
                                            runnableC1494250osW3.e.schedule(runnableC1494250osW3, runnableC1494250osW3.d, TimeUnit.MILLISECONDS);
                                            Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl);
                                            return false;
                                        }
                                        throw new KotlinNothingValueException();
                                    }
                                }
                                runnableC1494250osW2.e.schedule(runnableC1494250osW2, runnableC1494250osW2.d, TimeUnit.MILLISECONDS);
                                return false;
                            }
                        });
                    }
                });
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lau.poi153", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl);
        }
    }

    public RunnableC1494250osW(List<String> allPreDecodeUrls, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(allPreDecodeUrls, "allPreDecodeUrls");
        this.a = allPreDecodeUrls;
        this.b = z;
        this.c = z2;
        this.d = ABManager.getInstance().getLongValue(true, "poi_lynx_decode_interval_time", 31744, 0L);
        this.e = ThreadPoolHelper.getScheduledExecutor();
    }
}
