package X;

import android.util.SparseBooleanArray;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0boj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C992180boj extends C991350bnO {
    public final C998060byD LIZIZ;
    public Function1<? super Integer, Unit> LIZJ;
    public boolean LIZLLL;
    public final SparseBooleanArray LJ;
    public ScheduledFuture<?> LJFF;
    public volatile boolean LJI;

    public final void LIZIZ() {
        if (!this.LJI && this.LIZLLL) {
            if (this.LIZIZ.LIZIZ != 0) {
                this.LJ.clear();
            }
            this.LJI = true;
            Function1<? super Integer, Unit> function1 = this.LIZJ;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(this.LJ.size()));
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("count", String.valueOf(this.LJ.size()));
            this.LIZ.LIZ("life_recommend_screen_cards_show_count_tech", linkedHashMap);
        }
    }

    public final void LIZ(int i) {
        if (this.LJI) {
            return;
        }
        try {
            ScheduledFuture<?> scheduledFuture = this.LJFF;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
            this.LJFF = ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable() { // from class: X.0bok
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZIZ();
                }
            }, 2L, TimeUnit.SECONDS);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.per1.mon.ScreenShowMonitor", "recordScreenCardShowMonitor", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (this.LIZIZ.LJIILIIL) {
            return;
        }
        this.LJ.put(i, true);
        Function1<? super Integer, Unit> function1 = this.LIZJ;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(this.LJ.size()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C992180boj(C998060byD ttiMonitor, C1001060c33 etKit) {
        super(etKit);
        Intrinsics.checkNotNullParameter(ttiMonitor, "ttiMonitor");
        Intrinsics.checkNotNullParameter(etKit, "etKit");
        this.LIZIZ = ttiMonitor;
        this.LJ = new SparseBooleanArray();
    }
}
