package X;

import Y.ACallableS407S0100000_20;
import bolts.Task;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.activitytab.title.ActivityTimeManager;
import com.ss.android.ugc.aweme.sidebar.data.SideBarEntryLocalDataManager;
import com.ss.android.ugc.aweme.sidebar.setting.HomeSideBarNotCheckVersionExp;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XQP, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XQP extends ActivityTimeManager {
    public final C0XQL LIZJ;
    public final Function0<Unit> LIZLLL;

    @Override // com.ss.android.ugc.aweme.activitytab.title.ActivityTimeManager
    public final void LIZLLL() {
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0XQM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strLJII;
                if (this.a.LIZJ.LJIIIIZZ() <= SideBarEntryLocalDataManager.LIZ().getLong("bubble_version", 0L) && !((Boolean) HomeSideBarNotCheckVersionExp.LIZ.getValue()).booleanValue()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("entry bubble has shown:");
                    sb.append(this.a.LIZJ.LJIIIIZZ());
                    ALog.d("SideBarEntryBubbleTimeManager", StringBuilderCache.release(sb));
                    return;
                }
                long serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
                if (serverTime <= 0) {
                    TimeManager.INSTANCE.LIZ(AppContextManager.INSTANCE.getApplicationContext());
                    serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
                }
                if (serverTime <= 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("server time is ");
                    sb2.append(serverTime);
                    sb2.append(", use local time");
                    ALog.d("SideBarEntryBubbleTimeManager", StringBuilderCache.release(sb2));
                    serverTime = System.currentTimeMillis() / 1000;
                }
                if (serverTime < this.a.LIZJ.LIZIZ() && (strLJII = this.a.LIZJ.LJII()) != null && strLJII.length() != 0) {
                    long jLJI = this.a.LIZJ.LJI() - serverTime;
                    if (jLJI > 0) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("timeToStart duration:");
                        sb3.append(jLJI);
                        ALog.d("SideBarEntryBubbleTimeManager", StringBuilderCache.release(sb3));
                        final C0XQP c0xqp = this.a;
                        c0xqp.LJ(jLJI, new Runnable() { // from class: X.0XQS
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ALog.d("SideBarEntryBubbleTimeManager", "trigger by start timer");
                                Task.call(new ACallableS407S0100000_20(c0xqp, 30), Task.UI_THREAD_EXECUTOR);
                            }
                        });
                        return;
                    }
                    ALog.d("SideBarEntryBubbleTimeManager", "trigger by has reached start time");
                    Task.call(new ACallableS407S0100000_20(this.a, 31), Task.UI_THREAD_EXECUTOR);
                    return;
                }
                ALog.d("SideBarEntryBubbleTimeManager", "current time >= end time");
            }
        });
    }

    public C0XQP(C0XQL entryBubbleConfig, Function0<Unit> onShowBubble) {
        Intrinsics.checkNotNullParameter(entryBubbleConfig, "entryBubbleConfig");
        Intrinsics.checkNotNullParameter(onShowBubble, "onShowBubble");
        this.LIZJ = entryBubbleConfig;
        this.LIZLLL = onShowBubble;
    }
}
