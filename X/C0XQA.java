package X;

import Y.ACallableS115S0200000_20;
import bolts.Task;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.activitytab.title.ActivityTimeManager;
import com.ss.android.ugc.aweme.sidebar.SideBarMobHelper;
import com.ss.android.ugc.aweme.sidebar.data.SideBarEntryLocalDataManager;
import com.ss.android.ugc.aweme.sidebar.setting.HomeSideBarNotCheckVersionExp;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0XQA, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XQA extends ActivityTimeManager {
    public final List<C0XQ8> LIZJ;
    public final Function1<C0XQ8, Unit> LIZLLL;

    @Override // com.ss.android.ugc.aweme.activitytab.title.ActivityTimeManager
    public final void LIZLLL() {
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0XQ9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strLJIIIIZZ;
                final C0XQA c0xqa = this.a;
                for (final C0XQ8 c0xq8 : c0xqa.LIZJ) {
                    if (c0xq8.LJIILJJIL() <= SideBarEntryLocalDataManager.LIZ().getLong("lottie_version", 0L) && !((Boolean) HomeSideBarNotCheckVersionExp.LIZ.getValue()).booleanValue()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("entry lottie has shown:");
                        sb.append(c0xq8.LJIILJJIL());
                        ALog.d("SideBarEntryLottieTimeManager", StringBuilderCache.release(sb));
                    } else {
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
                            ALog.d("SideBarEntryLottieTimeManager", StringBuilderCache.release(sb2));
                            serverTime = System.currentTimeMillis() / 1000;
                        }
                        if (serverTime < c0xq8.LIZJ() && (strLJIIIIZZ = c0xq8.LJIIIIZZ()) != null && strLJIIIIZZ.length() != 0) {
                            long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(c0xq8.LJIILIIL() - serverTime, 0L);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("start timer duration:");
                            sb3.append(jCoerceAtLeast);
                            ALog.d("SideBarEntryLottieTimeManager", StringBuilderCache.release(sb3));
                            c0xqa.LJ(jCoerceAtLeast + 1, new Runnable() { // from class: X.0XQB
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    ALog.d("SideBarEntryLottieTimeManager", "trigger by start timer");
                                    Task.call(new ACallableS115S0200000_20(c0xqa, c0xq8, 5), Task.UI_THREAD_EXECUTOR);
                                }
                            });
                        } else {
                            String strLJIIIIZZ2 = c0xq8.LJIIIIZZ();
                            if (strLJIIIIZZ2 == null || strLJIIIIZZ2.length() == 0) {
                                String strLIZIZ = c0xq8.LIZIZ();
                                if (strLIZIZ == null) {
                                    strLIZIZ = "";
                                }
                                SideBarMobHelper.LJIJJ(1, 3, "homepage_sidebar", strLIZIZ);
                            }
                            ALog.d("SideBarEntryLottieTimeManager", "current time >= end time or lottieUrl is empty");
                        }
                    }
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0XQA(List<C0XQ8> entryLottieConfigList, Function1<? super C0XQ8, Unit> onShow) {
        Intrinsics.checkNotNullParameter(entryLottieConfigList, "entryLottieConfigList");
        Intrinsics.checkNotNullParameter(onShow, "onShow");
        this.LIZJ = entryLottieConfigList;
        this.LIZLLL = onShow;
    }
}
