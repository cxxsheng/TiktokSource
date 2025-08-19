package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.homepage.experiment.HomeActivityLottieEffectControlExp;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.039r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8396039r {
    public static final Keva LIZ = Keva.getRepo("home_tab_lottie_animation_frequency_repo");

    public static void LIZ(String lottieId) {
        Object objCreateFailure;
        Object objCreateFailure2;
        Intrinsics.checkNotNullParameter(lottieId, "lottieId");
        if (!HomeActivityLottieEffectControlExp.LIZ().LIZIZ()) {
            return;
        }
        int iIntValue = 0;
        try {
            Keva keva = LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(lottieId);
            sb.append("___count");
            objCreateFailure = Integer.valueOf(keva.getInt(StringBuilderCache.release(sb), 0));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.lot.tab10", "reclotanis", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Object obj = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Integer num = (Integer) objCreateFailure;
        if (num != null) {
            iIntValue = num.intValue();
        }
        long jLongValue = 0;
        try {
            objCreateFailure2 = Long.valueOf(LIZ.getLong(lottieId.concat("___last_show_time"), 0L));
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ho.tab.lot.tab10", "reclotanis", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure2)) {
            obj = objCreateFailure2;
        }
        Long l = (Long) obj;
        if (l != null) {
            jLongValue = l.longValue();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (iIntValue >= HomeActivityLottieEffectControlExp.LIZ().LIZJ()) {
            return;
        }
        long j = jCurrentTimeMillis - jLongValue;
        long j2 = 60;
        if (j < HomeActivityLottieEffectControlExp.LIZ().LIZ() * 1000 * j2 * j2) {
            return;
        }
        try {
            Keva keva2 = LIZ;
            keva2.storeInt(lottieId.concat("___count"), iIntValue + 1);
            keva2.storeLong(lottieId.concat("___last_show_time"), jCurrentTimeMillis);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.ho.tab.lot.tab10", "reclotanis", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th3));
        }
    }
}
