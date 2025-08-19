package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0aJk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C934530aJk {
    public final C934540aJl LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public boolean LIZLLL;
    public long LJ;
    public boolean LJFF;
    public boolean LJI;

    public C934530aJk(C934540aJl model, String str) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
        this.LIZIZ = str;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.LIZJ = string;
    }

    public final void LIZIZ(String str, boolean z) {
        if (this.LJI) {
            return;
        }
        this.LJI = true;
        if (z) {
            LIZJ("adtrace_show_success", null);
            return;
        }
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("err_code", -1);
        if (str == null) {
            str = "unknown";
        }
        pairArr[1] = TuplesKt.to("err_msg", str);
        LIZJ("adtrace_show_fail", MapsKt__MapsKt.mutableMapOf(pairArr));
    }

    public final void LIZ(String str, boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LJ;
        if (z) {
            LIZJ("adtrace_load_success", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("duration", Long.valueOf(jCurrentTimeMillis))));
            return;
        }
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("duration", Long.valueOf(jCurrentTimeMillis));
        pairArr[1] = TuplesKt.to("err_code", -1);
        if (str == null) {
            str = "unknown";
        }
        pairArr[2] = TuplesKt.to("err_msg", str);
        LIZJ("adtrace_load_fail", MapsKt__MapsKt.mutableMapOf(pairArr));
    }

    public final void LIZJ(String str, Map<String, ? extends Object> map) {
        Object objCreateFailure;
        IAppLogDepend iAppLogDepend;
        String str2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("tag", "draw_ad");
            jSONObject.put("refer", "hybrid_mask");
            if (map != null) {
                for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
            try {
                String str3 = this.LIZ.LJ;
                if (str3 == null) {
                    str3 = "";
                }
                objCreateFailure = new JSONObject(str3);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.mas.ut.web46", "sene", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            JSONObject jSONObject2 = (JSONObject) objCreateFailure;
            if (jSONObject2 != null) {
                jSONObject.put("rit", jSONObject2.optInt("rit", -1));
            }
            jSONObject.put("label", str);
            jSONObject.put("value", String.valueOf(this.LIZ.LIZ));
            jSONObject.put("session", this.LIZJ);
            JSONObject jSONObject3 = new JSONObject();
            String str4 = this.LIZIZ;
            if (str4 != null) {
                jSONObject.put("origin_url", str4);
                if (StringsKt__StringsKt.contains$default((CharSequence) str4, (CharSequence) "://lynxview", false, 2, (Object) null)) {
                    str2 = "lynx";
                } else {
                    str2 = "web";
                }
                jSONObject.put("kit_type", str2);
            }
            jSONObject.put(MiPushMessage.KEY_EXTRA, jSONObject3);
            if (str.length() > 0 && (iAppLogDepend = C1544500qBZ.LIZIZ) != null) {
                iAppLogDepend.onEventV3Json(str, jSONObject);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.mas.ut.web46", "sene", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
