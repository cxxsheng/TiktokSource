package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bQX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC977180bQX implements Runnable {
    public CallbackRunnable _d_p;
    public final C977220bQb a;
    public final List<C977230bQc> b;
    public final Map<String, InterfaceC977310bQk> c;
    public final ScheduledExecutorService d;
    public volatile boolean e;
    public Function1<? super C977210bQa, Unit> f;

    @Override // java.lang.Runnable
    public final void run() {
        Object objCreateFailure;
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.per1.pre7.gue19", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (this.e) {
            return;
        }
        synchronized (this.b) {
            while (!this.b.isEmpty()) {
                if (!this.e) {
                    C977230bQc c977230bQcRemove = this.b.remove(0);
                    if (c977230bQcRemove != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("开始预渲染卡片：position:");
                        sb.append(c977230bQcRemove.LIZ);
                        sb.append("，subType:");
                        sb.append(c977230bQcRemove.LIZIZ.LJ());
                        C977300bQj.LIZ(StringBuilderCache.release(sb));
                        InterfaceC977310bQk interfaceC977310bQk = (InterfaceC977310bQk) ((LinkedHashMap) this.c).get(c977230bQcRemove.LIZIZ.LJ());
                        if (interfaceC977310bQk != null) {
                            C977220bQb c977220bQb = this.a;
                            C977210bQa c977210bQaLIZ = interfaceC977310bQk.LIZ(c977220bQb.LIZ, c977220bQb.LIZIZ, c977230bQcRemove.LIZIZ, c977230bQcRemove.LIZ);
                            Function1<? super C977210bQa, Unit> function1 = this.f;
                            if (function1 != null) {
                                function1.invoke(c977210bQaLIZ);
                            }
                        }
                    }
                } else {
                    return;
                }
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl);
            }
        }
    }

    public RunnableC977180bQX(final C977220bQb pagePerfContext, List<C977230bQc> prerenderInfos) {
        Intrinsics.checkNotNullParameter(pagePerfContext, "pagePerfContext");
        Intrinsics.checkNotNullParameter(prerenderInfos, "prerenderInfos");
        this.a = pagePerfContext;
        this.b = prerenderInfos;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.c = linkedHashMap;
        this.d = ThreadPoolHelper.getScheduledExecutor();
        linkedHashMap.put("feed_lynx_card", new InterfaceC977310bQk(pagePerfContext) { // from class: X.0bQZ
            public final C977220bQb LIZ;

            {
                Intrinsics.checkNotNullParameter(pagePerfContext, "pagePerfContext");
                this.LIZ = pagePerfContext;
            }

            /* JADX WARN: Removed duplicated region for block: B:25:0x0071  */
            @Override // X.InterfaceC977310bQk
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C977210bQa LIZ(android.content.Context r18, java.lang.String r19, com.bytedance.locallife.aweme.groupon.guesslike.data.ditoprotocol.GuessLikeNode r20, int r21) {
                /*
                    Method dump skipped, instructions count: 358
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C977200bQZ.LIZ(android.content.Context, java.lang.String, com.bytedance.locallife.aweme.groupon.guesslike.data.ditoprotocol.GuessLikeNode, int):X.0bQa");
            }
        });
    }
}
