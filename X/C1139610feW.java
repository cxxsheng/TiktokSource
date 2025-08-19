package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.task.tribute.bean.PayTributeTokenData;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0feW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1139610feW {
    public static final /* synthetic */ int LIZ = 0;

    public static PayTributeTokenData LIZ() {
        if (!AccountProxyService.userService().isLogin()) {
            return null;
        }
        try {
            return (PayTributeTokenData) GsonUtil.fromJson(LIZJ().getString("timer_token", ""), PayTributeTokenData.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ta.tri.ta.pay10", "getCacheToken$task_release", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static Keva LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("douyin_pay_tribute_repo_");
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
    }

    public static int LIZIZ(String timerTaskKey) {
        Intrinsics.checkNotNullParameter(timerTaskKey, "timerTaskKey");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(timerTaskKey);
        sb.append("_increase_time");
        return LIZJ().getInt(StringBuilderCache.release(sb), 0);
    }

    public static int LIZLLL(String timerTaskKey) {
        Intrinsics.checkNotNullParameter(timerTaskKey, "timerTaskKey");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(timerTaskKey);
        sb.append("_total_reported_time");
        return LIZJ().getInt(StringBuilderCache.release(sb), 0);
    }

    public static void LJFF(PayTributeTokenData payTributeTokenData) {
        if (payTributeTokenData == null) {
            LIZJ().erase("timer_token");
            return;
        }
        try {
            LIZJ().storeString("timer_token", GsonUtil.toJson(payTributeTokenData));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ta.tri.ta.pay10", "setCacheToken$task_release", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LJ(int i, String timerTaskKey) {
        Intrinsics.checkNotNullParameter(timerTaskKey, "timerTaskKey");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(timerTaskKey);
        sb.append("_background_increase_time");
        LIZJ().storeInt(StringBuilderCache.release(sb), i);
    }

    public static void LJI(int i, String timerTaskKey) {
        Intrinsics.checkNotNullParameter(timerTaskKey, "timerTaskKey");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(timerTaskKey);
        sb.append("_increase_time");
        LIZJ().storeInt(StringBuilderCache.release(sb), i);
    }

    public static void LJII(int i, String timerTaskKey) {
        Intrinsics.checkNotNullParameter(timerTaskKey, "timerTaskKey");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(timerTaskKey);
        sb.append("_total_reported_time");
        LIZJ().storeInt(StringBuilderCache.release(sb), i);
    }
}
