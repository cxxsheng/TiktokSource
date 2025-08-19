package X;

import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ability.ICrashlyticsAbility;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsAbilityImpl;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12oQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19909912oQ {
    public static boolean LIZIZ;
    public static long LJ;
    public static long LJFF;
    public static long LJI;
    public static long LJII;
    public static long LJIIIZ;
    public static long LJIIJ;
    public static long LJIIJJI;
    public static long LJIIL;
    public static boolean LIZ = true;
    public static int LIZJ = -1;
    public static int LIZLLL = -1;
    public static int LJIIIIZZ = -1;

    @JvmStatic
    public static final void LIZ(boolean z) {
        final long j;
        final long j2;
        final long j3;
        final long j4;
        final long j5;
        final int i = LIZJ;
        final int i2 = LIZLLL;
        if (LIZ) {
            j = LJ - C997103oM.LIZ.LJIIIIZZ;
        } else {
            j = 0;
        }
        if (LIZ) {
            j2 = LJI - LJFF;
            j3 = LJII - C997103oM.LIZ.LJIIIIZZ;
        } else {
            j2 = 0;
            j3 = 0;
        }
        final int i3 = LJIIIIZZ;
        long j6 = LJIIIZ;
        final long j7 = j6 - LJ;
        if (z) {
            j4 = LJIIJ - j6;
        } else {
            j4 = 0;
        }
        if (LIZ) {
            j5 = LJIIJJI - C997103oM.LIZ.LJIIIIZZ;
        } else {
            j5 = 0;
        }
        long j8 = LJIIL;
        final long j9 = 0;
        if (j8 > 0) {
            j9 = j8 - C997103oM.LIZ.LJIIIIZZ;
        }
        Task.callInBackground(new Callable() { // from class: X.01bm
            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                ICrashlyticsAbility iCrashlyticsAbilityLIZ;
                try {
                    JSONObject jSONObject = new JSONObject();
                    int i4 = i;
                    int i5 = i2;
                    long j10 = j;
                    long j11 = j2;
                    long j12 = j3;
                    int i6 = i3;
                    long j13 = j7;
                    long j14 = j4;
                    long j15 = j5;
                    long j16 = j9;
                    jSONObject.put("adver_type", i4);
                    jSONObject.put("adver_sub_type", i5);
                    if (j10 > 0) {
                        jSONObject.put("adver_first_show_duration", j10);
                    }
                    if (j11 > 0) {
                        jSONObject.put("adver_create_duration", j11);
                    }
                    if (j12 > 0) {
                        jSONObject.put("app_cold_start_duration", j12);
                    }
                    jSONObject.put("adv_status", i6);
                    jSONObject.put("adver_close_duration", j13);
                    if (j14 > 0) {
                        jSONObject.put("feed_first_show_duration", j14);
                    }
                    if (j15 > 0) {
                        jSONObject.put("adver_query_duration", j15);
                    }
                    if (j16 > 0) {
                        jSONObject.put("splash_video_render_duration", j16);
                    }
                    TrackerAttributionWrapper.appLogNewUtilsOnEventV3("adver_first_frame", jSONObject, "com.ss.android.ugc.aweme.logger.SplashInfoReport", "com.ss.android.ugc.aweme.logger.SplashInfoReport$report$1", "call", "()Ljava/lang/Object;", "0");
                    String.valueOf(jSONObject);
                    return 0;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.log3.SplashInfoReport$report$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICrashlyticsAbility.class, false);
                    if (serviceFromMap != null) {
                        iCrashlyticsAbilityLIZ = (ICrashlyticsAbility) serviceFromMap;
                    } else {
                        iCrashlyticsAbilityLIZ = CrashlyticsAbilityImpl.LIZ();
                    }
                    iCrashlyticsAbilityLIZ.catchException(e);
                    return Unit.INSTANCE;
                }
            }
        });
        LIZ = false;
        LIZIZ = false;
    }
}
