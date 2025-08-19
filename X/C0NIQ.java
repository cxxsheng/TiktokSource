package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.service.models.BottomThemeConfig;
import com.ss.android.ugc.aweme.commerce.service.models.ThemeConfig;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0NIQ, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NIQ {
    public static final C0NIQ LIZ = new C0NIQ();
    public static final List<Function1<Boolean, Unit>> LIZIZ = new ArrayList();
    public static final TransmitHandler LIZJ;
    public static ThemeConfig LIZLLL;
    public static BottomThemeConfig LJ;
    public static boolean LJFF;
    public static boolean LJI;
    public static boolean LJII;
    public static boolean LJIIIIZZ;
    public static Boolean LJIIIZ;
    public static String LJIIJ;
    public static final C0NIS LJIIJJI;
    public static final C0NIU LJIIL;
    public static final C0NIR LJIILIIL;
    public static final C0NIT LJIILJJIL;

    public static boolean LIZIZ() {
        if (C01ZB.LIZJ) {
            Boolean bool = LJIIIZ;
            if (bool != null) {
                return bool.booleanValue();
            }
            return LJFF;
        }
        return LJFF;
    }

    public static void LJII() {
        LJFF = LJI;
        Iterator it = ((ArrayList) LIZIZ).iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(Boolean.valueOf(LJFF));
        }
        LJII = LJIIIIZZ;
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TabMallTheme_<clinit>_themeHandler");
        LIZJ = transmitHandler;
        LIZLLL = C616680O0p.LJ();
        LJ = C616680O0p.LIZIZ();
        LJIIJ = "";
        LJIIJJI = C0NIS.a;
        LJIIL = C0NIU.a;
        LJIILIIL = C0NIR.a;
        LJIILJJIL = C0NIT.a;
        if (C01ZB.LIZJ) {
            String strLIZJ = C583750MoE.LIZJ(AppContextManager.INSTANCE.getApplicationContext(), null);
            if (!C1020003s3.LIZIZ(strLIZJ) && !C1020003s3.LIZ(LJIIJ, strLIZJ)) {
                try {
                    JSONObject jSONObject = new JSONObject(new JSONObject(strLIZJ).optString(MiPushMessage.KEY_EXTRA));
                    if (jSONObject.has("is_dark_mode") && jSONObject.has("use_cms_control_skin") && jSONObject.optBoolean("use_cms_control_skin")) {
                        LJIIIZ = Boolean.valueOf(jSONObject.optBoolean("is_dark_mode"));
                        if (strLIZJ != null) {
                            LJIIJ = strLIZJ;
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.TabMallTheme", "getCacheSkinInfo", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        long jLIZLLL = C616680O0p.LIZLLL();
        LIZ.getClass();
        LIZLLL(jLIZLLL);
        LIZJ(jLIZLLL);
    }

    public static void LIZ(Function1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) LIZIZ).add(listener);
    }

    public static void LJ(Function1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ArrayList arrayList = (ArrayList) LIZIZ;
        if (arrayList.contains(listener)) {
            arrayList.remove(listener);
        }
    }

    public static String LJFF(boolean z) {
        if (z) {
            return "dark";
        }
        if (!z) {
            return "light";
        }
        throw new NoWhenBranchMatchedException();
    }

    public static boolean LJI(String str) {
        if (Intrinsics.areEqual(str, "dark")) {
            return true;
        }
        Intrinsics.areEqual(str, "light");
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [T, kotlin.Unit] */
    public static void LIZJ(long j) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        BottomThemeConfig bottomThemeConfig = LJ;
        if (bottomThemeConfig != null && bottomThemeConfig.getStartTime() != null && bottomThemeConfig.getEndTime() != null) {
            Long startTime = bottomThemeConfig.getStartTime();
            Intrinsics.checkNotNull(startTime);
            if (j < startTime.longValue()) {
                TransmitHandler transmitHandler = LIZJ;
                C0NIR c0nir = LJIILIIL;
                Long startTime2 = bottomThemeConfig.getStartTime();
                Intrinsics.checkNotNull(startTime2);
                transmitHandler.postDelayed(c0nir, startTime2.longValue() - j);
                return;
            }
            Long startTime3 = bottomThemeConfig.getStartTime();
            Intrinsics.checkNotNull(startTime3);
            if (startTime3.longValue() > j) {
                return;
            }
            Long endTime = bottomThemeConfig.getEndTime();
            Intrinsics.checkNotNull(endTime);
            if (j >= endTime.longValue()) {
                return;
            }
            C0NIQ c0niq = LIZ;
            String theme = bottomThemeConfig.getTheme();
            c0niq.getClass();
            boolean zLJI = LJI(theme);
            LJIIIIZZ = zLJI;
            LJII = zLJI;
            Long endTime2 = bottomThemeConfig.getEndTime();
            if (endTime2 == null) {
                return;
            }
            long jLongValue = endTime2.longValue();
            TransmitHandler transmitHandler2 = LIZJ;
            C0NIT c0nit = LJIILJJIL;
            QmiHandler.removeCallbacks2(transmitHandler2, c0nit);
            transmitHandler2.postDelayed(c0nit, jLongValue - C616680O0p.LIZLLL());
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [T, kotlin.Unit] */
    public static void LIZLLL(long j) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        ThemeConfig themeConfig = LIZLLL;
        if (themeConfig != null && themeConfig.getStartTime() != null && themeConfig.getEndTime() != null) {
            Long startTime = themeConfig.getStartTime();
            Intrinsics.checkNotNull(startTime);
            if (j < startTime.longValue()) {
                TransmitHandler transmitHandler = LIZJ;
                C0NIS c0nis = LJIIJJI;
                Long startTime2 = themeConfig.getStartTime();
                Intrinsics.checkNotNull(startTime2);
                transmitHandler.postDelayed(c0nis, startTime2.longValue() - j);
                return;
            }
            Long startTime3 = themeConfig.getStartTime();
            Intrinsics.checkNotNull(startTime3);
            if (startTime3.longValue() > j) {
                return;
            }
            Long endTime = themeConfig.getEndTime();
            Intrinsics.checkNotNull(endTime);
            if (j >= endTime.longValue()) {
                return;
            }
            C0NIQ c0niq = LIZ;
            String theme = themeConfig.getTheme();
            c0niq.getClass();
            boolean zLJI = LJI(theme);
            LJI = zLJI;
            LJFF = zLJI;
            Long endTime2 = themeConfig.getEndTime();
            if (endTime2 == null) {
                return;
            }
            long jLongValue = endTime2.longValue();
            TransmitHandler transmitHandler2 = LIZJ;
            C0NIU c0niu = LJIIL;
            QmiHandler.removeCallbacks2(transmitHandler2, c0niu);
            transmitHandler2.postDelayed(c0niu, jLongValue - C616680O0p.LIZLLL());
        }
    }

    public static void LJIIIIZZ(String config) {
        boolean z;
        Intrinsics.checkNotNullParameter(config, "config");
        if (!C01ZB.LIZJ || C1020003s3.LIZ(LJIIJ, config)) {
            return;
        }
        boolean z2 = true;
        try {
            JSONObject jSONObject = new JSONObject(new JSONObject(config).optString(MiPushMessage.KEY_EXTRA));
            if (jSONObject.has("is_dark_mode") && jSONObject.has("use_cms_control_skin") && jSONObject.optBoolean("use_cms_control_skin")) {
                boolean zOptBoolean = jSONObject.optBoolean("is_dark_mode");
                if ((LJIIIZ == null || Intrinsics.areEqual(Boolean.valueOf(zOptBoolean), LJIIIZ)) && (LJIIIZ != null || zOptBoolean == LJFF)) {
                    z = false;
                } else {
                    z = true;
                }
                LJIIIZ = Boolean.valueOf(zOptBoolean);
                LJIIJ = config;
                if (z) {
                    LJII();
                    return;
                }
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.TabMallTheme", "updateSkinConfig", "java/lang/Exception", ProfileManager.VERSION);
        }
        Boolean bool = LJIIIZ;
        if (bool == null || Intrinsics.areEqual(bool, Boolean.valueOf(LJFF))) {
            z2 = false;
        }
        LJIIIZ = null;
        LJIIJ = config;
        if (z2) {
            LJII();
        }
    }
}
