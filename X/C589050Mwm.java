package X;

import android.os.SystemClock;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Mwm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C589050Mwm {
    public static final C589050Mwm LIZ = new C589050Mwm();

    public static void LIZ(final JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ECHybrid.INSTANCE.getClass();
        ECHybrid.LIZIZ().submit(new Runnable() { // from class: X.0Mwo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                IHybridHostABService hostAB;
                C589050Mwm c589050Mwm = C589050Mwm.LIZ;
                JSONObject params2 = params;
                c589050Mwm.getClass();
                Intrinsics.checkNotNullParameter(params2, "params");
                C589050Mwm.LIZJ(params2);
                C589050Mwm.LIZLLL(params2);
                IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
                if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && hostAB.LJIIL()) {
                    Lazy lazy = ECMallLogUtil.LIZ;
                    C589390MxK c589390MxK = C589390MxK.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ies_ecommerce_client_custom_log: ");
                    sb.append(params2);
                    ECMallLogUtil.LIZLLL(c589390MxK, StringBuilderCache.release(sb));
                }
            }
        });
    }

    public static void LIZLLL(JSONObject jSONObject) throws JSONException {
        Long lLJFF = HybridAppInfoService.INSTANCE.LJFF();
        if (lLJFF != null) {
            jSONObject.putOpt("t_app_launch_time", Long.valueOf(System.currentTimeMillis() - (SystemClock.uptimeMillis() - lLJFF.longValue())));
        }
        jSONObject.putOpt("EVENT_ORIGIN_FEATURE", "TEMAI");
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("ies_ecommerce_client_custom_log", jSONObject, "com.bytedance.android.shopping.mall.homepage.tools.EventUtil", "com.bytedance.android.shopping.mall.homepage.tools.EventUtil", "innerReport", "(Lorg/json/JSONObject;)V", "0");
    }

    public static void LIZJ(JSONObject jSONObject) {
        Unit unit;
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("detail");
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.putOpt(next, jSONObjectOptJSONObject.opt(next));
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.t.EventUtil", "flattenDetail", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZIZ(C589050Mwm c589050Mwm, JSONObject params, Integer num, boolean z, int i) {
        boolean z2 = false;
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            z2 = true;
        }
        c589050Mwm.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        ECHybrid.INSTANCE.getClass();
        ECHybrid.LIZIZ().submit(new RunnableC589060Mwn(params, num, z, z2));
    }
}
