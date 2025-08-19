package X;

import android.content.Context;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.bdturing.BdTuringConfig;
import com.bytedance.bdturing.EventReport;
import com.bytedance.bdturing.livedetect.pty.TuringPTYManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: X.0WL5, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WL5 {
    public static volatile C0WL5 LIZ;

    public static Pair LIZIZ(AbstractC825440WJn abstractC825440WJn) {
        String string;
        if ((abstractC825440WJn instanceof C0WK6) && (((C0WK6) abstractC825440WJn).LJIILL instanceof C825370WJg)) {
            boolean zLJFF = TuringPTYManager.LIZIZ().LJFF();
            if (!zLJFF) {
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("PTY init not finish:pkg_load=");
                sb2.append(TuringPTYManager.LIZIZ().LJI.get());
                sb2.append(":mInitSate=");
                sb2.append(TuringPTYManager.LIZIZ().LIZ);
                sb2.append(":PTY Env_Available=");
                sb2.append(TuringPTYManager.LIZIZ().LJ());
                sb2.append(":appFirstLaunch=");
                sb2.append(C0WL7.LIZLLL());
                sb2.append(":ptyHostEnable=");
                sb2.append(C0WL7.LIZIZ);
                sb.append(StringBuilderCache.release(sb2));
                string = sb.toString();
            } else {
                string = "";
            }
            return new Pair(Boolean.valueOf(!zLJFF), string);
        }
        return new Pair(Boolean.FALSE, "request in not liveDetectRequest");
    }

    public final void LIZ(C0WK6 c0wk6, C0WJB c0wjb, InterfaceC825730WKq interfaceC825730WKq, String str) {
        Context applicationContext;
        try {
            BdTuringConfig bdTuringConfig = C0WBQ.LIZ.LIZ;
            if (bdTuringConfig != null) {
                applicationContext = bdTuringConfig.getApplicationContext();
            } else {
                applicationContext = null;
            }
            TuringPTYManager.LIZIZ().LIZLLL(applicationContext, new C0WLC(), "live_fall_back_strategy");
            String str2 = ((C825370WJg) c0wk6.LJIILL).LJIILJJIL;
            String str3 = C0WL7.LIZJ() + "live_dispatch";
            HashMap map = new HashMap();
            map.put("detail", str2);
            HashMap map2 = new HashMap();
            map2.put("Content-Type", "application/json; charset=utf-8");
            new C825890WLg(str3, map, null, map2).LIZJ(new C0WL6(this, str, c0wk6, interfaceC825730WKq, c0wjb));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.LiveFallbackStrategy", "doLiveDispatchVerify", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("live verify dispatch fail exception:");
            sb.append(e);
            String strRelease = StringBuilderCache.release(sb);
            JSONObject jSONObject = new JSONObject();
            C01ZZ.LIZIZ("errorMessage", strRelease, jSONObject);
            EventReport.LJIJ(false, str, "", strRelease, c0wk6);
            c0wjb.LIZ(1, jSONObject);
        }
    }
}
