package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.locallife.aweme.groupon.guesslike.lynx.GuessLikeLynxCard;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.diamond.preload.TriggerAction;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bLD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC973880bLD implements Runnable {
    public CallbackRunnable _d_p;
    public final Context a;
    public final String b;
    public final List<C968010bBk> c;
    public final TriggerAction d;
    public final Function2<C968050bBo, C973900bLF, Unit> e;
    public final ScheduledExecutorService f;
    public final C973930bLI g;
    public volatile boolean h;

    @Override // java.lang.Runnable
    public final void run() {
        Object objCreateFailure;
        final C968010bBk c968010bBkRemove;
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.per1.pre1.pre177", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (this.h) {
            return;
        }
        synchronized (this.c) {
            if ((!this.c.isEmpty()) && (c968010bBkRemove = this.c.remove(0)) != null && !this.h) {
                new Runnable() { // from class: X.0bLE
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Object objCreateFailure2;
                        GuessLikeLynxCard guessLikeLynxCardLIZ;
                        if (this.a.h) {
                            return;
                        }
                        RunnableC973880bLD runnableC973880bLD = this.a;
                        C968010bBk c968010bBk = c968010bBkRemove;
                        try {
                            C973930bLI c973930bLI = runnableC973880bLD.g;
                            Context context = runnableC973880bLD.a;
                            String scene = runnableC973880bLD.b;
                            boolean z = c968010bBk.LIZJ;
                            TriggerAction triggerAction = runnableC973880bLD.d;
                            c973930bLI.getClass();
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(scene, "scene");
                            Intrinsics.checkNotNullParameter(triggerAction, "triggerAction");
                            if (!c973930bLI.LIZ) {
                                c973930bLI.LIZ = true;
                                c973930bLI.LIZJ = z;
                            }
                            guessLikeLynxCardLIZ = c973930bLI.LIZ(runnableC973880bLD.a, runnableC973880bLD.b, runnableC973880bLD.d, c968010bBk.LIZ);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.lo.aw.groupon.gue.per1.pre1.PreloadAbility$PreloadTask$scheduleIdleTask$runnable$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure2 = ResultKt.createFailure(th2);
                            Result.m1866constructorimpl(objCreateFailure2);
                        }
                        if (runnableC973880bLD.h) {
                            return;
                        }
                        runnableC973880bLD.e.invoke(new C968050bBo(c968010bBk.LIZ), new C973900bLF(guessLikeLynxCardLIZ, runnableC973880bLD.d));
                        objCreateFailure2 = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure2);
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure2);
                        if (thM1869exceptionOrNullimpl != null) {
                            Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl);
                        }
                    }
                }.run();
                run();
            }
        }
        objCreateFailure = Unit.INSTANCE;
        Result.m1866constructorimpl(objCreateFailure);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RunnableC973880bLD(Context context, C977220bQb pagePerfContext, String scene, List<C968010bBk> preloadInfos, TriggerAction triggerAction, Function2<? super C968050bBo, ? super C973900bLF, Unit> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pagePerfContext, "pagePerfContext");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(preloadInfos, "preloadInfos");
        Intrinsics.checkNotNullParameter(triggerAction, "triggerAction");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = context;
        this.b = scene;
        this.c = preloadInfos;
        this.d = triggerAction;
        this.e = callback;
        this.f = ThreadPoolHelper.getScheduledExecutor();
        this.g = new C973930bLI(pagePerfContext);
    }
}
