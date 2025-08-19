package X;

import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.core.event.SplashAdViewEventDispatcher;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18YN, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18YN implements C18XA {
    public final C18ZQ LIZ;
    public volatile boolean LIZIZ;
    public final View LIZJ;

    public final void LIZ() {
        this.LIZIZ = true;
        C18WQ c18wqLJIIJ = C18WQ.LJIIJ();
        c18wqLJIIJ.getClass();
        c18wqLJIIJ.LIZ = null;
    }

    public C18YN(C18ZD c18zd, C18ZQ c18zq) {
        this.LIZJ = c18zd;
        this.LIZ = c18zq;
    }

    public final boolean LIZIZ(C18YD c18yd, C18YS c18ys, Function0<Boolean> function0) throws JSONException {
        String str;
        String str2;
        String str3;
        String str4;
        C1570330qrE c1570330qrE;
        if (this.LIZIZ) {
            SplashAdLogger.SHOW.d("SplashAdInteractionImpl", "mAdEnded");
            return false;
        }
        SplashAdLogger.SHOW.d("SplashAdInteractionImpl", "onSplashAdInteract");
        String str5 = c18yd.w;
        if (c18ys.LIZJ) {
            Lazy<SplashAdViewEventDispatcher> lazy = SplashAdViewEventDispatcher.LIZIZ;
            SplashAdViewEventDispatcher splashAdViewEventDispatcherLIZ = C18XT.LIZ();
            String label = c18ys.LIZIZ;
            splashAdViewEventDispatcherLIZ.getClass();
            Intrinsics.checkNotNullParameter(label, "label");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("ad_fetch_time", c18yd.c);
                if (!C20464714vi.LIZIZ(c18yd.getLogExtra())) {
                    jSONObject.put("log_extra", c18yd.getLogExtra());
                }
                jSONObject.put("is_ad_event", ProfileManager.VERSION);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.ev.SplashAdViewEventDispatcher", "sendAdClickExtraEvent", "java/lang/Exception", ProfileManager.VERSION);
                SplashAdLogger splashAdLogger = SplashAdLogger.DEFAULT;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sendAdClickExtraEvent: ");
                sb.append(e.getMessage());
                splashAdLogger.d("SplashAdViewEventDispatcher", StringBuilderCache.release(sb));
            }
            C18XO.LIZ().onEvent(c18yd.k, "splash_ad", label, jSONObject);
        }
        C18YQ c18yq = c18ys.LJIIIZ;
        if (c18yq != null) {
            if (!TextUtils.isEmpty(c18yq.LJ)) {
                str5 = c18yq.LJ;
            }
            str = c18yq.LIZ;
            str2 = c18yq.LIZIZ;
            str3 = c18yq.LIZJ;
            str4 = c18yq.LIZLLL;
        } else {
            str = c18yd.l;
            str2 = c18yd.n;
            str3 = c18yd.v;
            str4 = c18yd.o;
        }
        Lazy<SplashAdViewEventDispatcher> lazy2 = SplashAdViewEventDispatcher.LIZIZ;
        C18XT.LIZ().getClass();
        HashMap<String, Object> map = new HashMap<>();
        map.put("end_type", 0);
        if (str != null) {
            map.put("open_url", str);
        }
        if (str3 != null) {
            map.put("web_url", str3);
        }
        if (str2 != null) {
            map.put("micro_url", str2);
        }
        if (str4 != null) {
            map.put("wechat_info", str4);
        }
        map.put("cid", Long.valueOf(c18yd.k));
        JSONObject jSONObject2 = c18yd.x2;
        if (jSONObject2 != null) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "it.toString()");
            map.put("raw_live", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
        C18XO.LIZ().LIZLLL(c18yd, 0L, "splash_over_info", null, map);
        SplashAdLogger.DEFAULT.aLogI("SplashAdViewEventDispatcher", "上报[splash_over_info]埋点", c18yd.k);
        String str6 = c18yd.f4461m;
        JSONObject jSONObject3 = c18yd.x2;
        C18YP c18yp = new C18YP();
        c18yp.LIZIZ = C21342318Xi.LJIJJLI(str6);
        c18yp.LIZ = C21342318Xi.LJIJJLI(str);
        c18yp.LIZJ = C21342318Xi.LJIJJLI(str2);
        if (!TextUtils.isEmpty(str4)) {
            c1570330qrE = new C1570330qrE(str4, 6);
        } else {
            c1570330qrE = null;
        }
        c18yp.LJ = c1570330qrE;
        c18yp.LIZLLL = C21342318Xi.LJIJJLI(str3);
        if (jSONObject3 != null) {
            c18yp.LJFF = new C1570330qrE("", 7);
        }
        C18YO c18yo = new C18YO(c18yp);
        String str7 = c18yd.C3;
        if (!c18yo.LJI && (str7 == null || str7.isEmpty())) {
            return false;
        }
        if (function0 != null) {
            function0.invoke();
        }
        C18YM c18ymLJJIJIL = c18yd.LJJIJIL(str5);
        c18ymLJJIJIL.LJIIIZ = c18yo;
        c18ymLJJIJIL.LJIIZILJ = c18ys.LJ;
        this.LIZ.n3(this.LIZJ, c18ymLJJIJIL);
        if (c18ys.LJFF) {
            C18XT.LIZ().LJI(c18yd, c18ys);
        }
        LIZ();
        return true;
    }
}
