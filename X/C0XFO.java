package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.activitytab.title.ActivityTimeManager;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0XFO, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XFO extends ActivityTimeManager {
    public final long LIZJ;
    public final Function0<Unit> LIZLLL;

    @Override // com.ss.android.ugc.aweme.activitytab.title.ActivityTimeManager
    public final void LIZLLL() {
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0XFN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
                if (serverTime <= 0) {
                    TimeManager.INSTANCE.LIZ(AppContextManager.INSTANCE.getApplicationContext());
                    serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
                }
                if (serverTime <= 0) {
                    C1BQX c1bqx = C1BQX.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("server time is ");
                    sb.append(serverTime);
                    sb.append(", use local time");
                    c1bqx.LIZ("SideBarLynxComponentTimer", StringBuilderCache.release(sb));
                    serverTime = System.currentTimeMillis() / 1000;
                }
                long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(this.a.LIZJ - serverTime, 0L);
                C1BQX c1bqx2 = C1BQX.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("start timer duration:");
                sb2.append(jCoerceAtLeast);
                c1bqx2.LIZLLL("SideBarLynxComponentTimer", StringBuilderCache.release(sb2));
                final C0XFO c0xfo = this.a;
                c0xfo.LJ(jCoerceAtLeast, new Runnable() { // from class: X.0XFP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1BQX.LIZIZ.LIZLLL("SideBarLynxComponentTimer", "trigger by start timer");
                        final Function0<Unit> function0 = c0xfo.LIZLLL;
                        ThreadUtils.runOnUiThread(new Runnable(function0) { // from class: X.0XFQ
                            public CallbackRunnable _d_p;
                            public final /* synthetic */ Function0 a;

                            {
                                Intrinsics.checkNotNullParameter(function0, "function");
                                this.a = function0;
                            }

                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                this.a.invoke();
                            }
                        });
                    }
                });
            }
        });
    }

    public C0XFO(long j, Function0<Unit> onExpired) {
        Intrinsics.checkNotNullParameter(onExpired, "onExpired");
        this.LIZJ = j;
        this.LIZLLL = onExpired;
    }
}
