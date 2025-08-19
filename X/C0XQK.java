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

/* renamed from: X.0XQK, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XQK extends ActivityTimeManager {
    public final C0XQE LIZJ;
    public final Function0<Unit> LIZLLL;

    @Override // com.ss.android.ugc.aweme.activitytab.title.ActivityTimeManager
    public final void LIZLLL() {
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0XQF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strLJIIJJI;
                if (this.a.LIZJ.LJIIL() <= SideBarEntryLocalDataManager.LIZ().getLong("caption_version", 0L) && !((Boolean) HomeSideBarNotCheckVersionExp.LIZ.getValue()).booleanValue()) {
                    String simpleName = this.a.getClass().getSimpleName();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("entry caption has shown:");
                    sb.append(this.a.LIZJ.LJIIL());
                    ALog.d(simpleName, StringBuilderCache.release(sb));
                    return;
                }
                long serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
                if (serverTime <= 0) {
                    TimeManager.INSTANCE.LIZ(AppContextManager.INSTANCE.getApplicationContext());
                    serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
                }
                if (serverTime <= 0) {
                    String simpleName2 = this.a.getClass().getSimpleName();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("server time is ");
                    sb2.append(serverTime);
                    sb2.append(", use local time");
                    ALog.d(simpleName2, StringBuilderCache.release(sb2));
                    serverTime = System.currentTimeMillis() / 1000;
                }
                if (serverTime < this.a.LIZJ.LIZLLL() && (strLJIIJJI = this.a.LIZJ.LJIIJJI()) != null && strLJIIJJI.length() != 0) {
                    long jLJIIIIZZ = this.a.LIZJ.LJIIIIZZ() - serverTime;
                    if (jLJIIIIZZ > 0) {
                        final C0XQK c0xqk = this.a;
                        c0xqk.LJ(jLJIIIIZZ, new Runnable() { // from class: X.0XQU
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Task.call(new ACallableS407S0100000_20(c0xqk, 32), Task.UI_THREAD_EXECUTOR);
                            }
                        });
                        return;
                    } else {
                        Task.call(new ACallableS407S0100000_20(this.a, 33), Task.UI_THREAD_EXECUTOR);
                        return;
                    }
                }
                ALog.d(this.a.getClass().getSimpleName(), "current time >= end time");
            }
        });
    }

    public C0XQK(C0XQE entryCaptionConfig, Function0<Unit> onShow) {
        Intrinsics.checkNotNullParameter(entryCaptionConfig, "entryCaptionConfig");
        Intrinsics.checkNotNullParameter(onShow, "onShow");
        this.LIZJ = entryCaptionConfig;
        this.LIZLLL = onShow;
    }
}
