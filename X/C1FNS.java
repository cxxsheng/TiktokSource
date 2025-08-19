package X;

import android.text.TextUtils;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FNS, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FNS {
    public static String LIZ() {
        return LJ().getString("key_optimize_recommend_use_last_date", "");
    }

    @JvmStatic
    public static final String LIZJ() {
        return LJ().getString("key_optimize_recommend_tip_show_last_date", "");
    }

    public static Keva LJ() {
        Keva repo = Keva.getRepo("live_optimize_recommend_tip");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }

    @JvmStatic
    public static final long LIZLLL() {
        String strLIZJ = LIZJ();
        if (TextUtils.equals(strLIZJ, "")) {
            return Long.MAX_VALUE;
        }
        return LJI(strLIZJ, LJFF());
    }

    public static String LJFF() {
        String str = new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA).format(new Date());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static long LIZIZ() {
        String strLIZ = LIZ();
        if (TextUtils.equals(strLIZ, "")) {
            LJ().storeString("key_optimize_recommend_use_last_date", LJFF());
            return 0L;
        }
        return LJI(strLIZ, LJFF());
    }

    public static Date LJII(String str) {
        Object objCreateFailure;
        Object obj = null;
        if (str == null) {
            return null;
        }
        try {
            objCreateFailure = new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA).parse(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.dis1.tip1.liv351", "padastr2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            LiveTraceLogger.inst().getClass();
            AbstractC212611182c.LJFF("LiveOptimizeRecommendTipKeva", thM1869exceptionOrNullimpl);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (Date) obj;
    }

    public static long LJI(String str, String str2) {
        Date dateLJII = LJII(str);
        Date dateLJII2 = LJII(str2);
        if (dateLJII == null || dateLJII2 == null) {
            return 0L;
        }
        long time = dateLJII2.getTime() - dateLJII.getTime();
        TimeUnit timeUnit = TimeUnit.DAYS;
        if (time <= 0) {
            return 0L;
        }
        return timeUnit.convert(time, TimeUnit.MILLISECONDS);
    }
}
