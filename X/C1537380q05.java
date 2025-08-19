package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0q05, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1537380q05 {
    public final Map<String, C1537290pzw> LIZ = new LinkedHashMap();

    public final C1537290pzw LIZ(String str) {
        C1537290pzw c1537290pzw = (C1537290pzw) ((LinkedHashMap) this.LIZ).get(str);
        if (c1537290pzw == null) {
            C1537290pzw c1537290pzw2 = new C1537290pzw(0);
            this.LIZ.put(str, c1537290pzw2);
            return c1537290pzw2;
        }
        return c1537290pzw;
    }

    public final void LIZIZ(final String callbackId, final C1537420q09 promiseMetric) {
        Intrinsics.checkNotNullParameter(callbackId, "callbackId");
        Intrinsics.checkNotNullParameter(promiseMetric, "promiseMetric");
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            C607202Ih.LIZ.post(new Runnable() { // from class: X.0pzx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZ(callbackId).LIZLLL = promiseMetric;
                }
            });
        } else {
            LIZ(callbackId).LIZLLL = promiseMetric;
        }
    }

    public final void LIZJ(final InterfaceC1527580pkH process, final String callbackId, final C1537400q07 c1537400q07) throws JSONException {
        C1537290pzw c1537290pzwRemove;
        C1537420q09 c1537420q09;
        int i;
        long j;
        Intrinsics.checkNotNullParameter(process, "process");
        Intrinsics.checkNotNullParameter(callbackId, "callbackId");
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            C607202Ih.LIZ.post(new Runnable() { // from class: X.0q06
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    C1537290pzw c1537290pzwRemove2;
                    C1537420q09 c1537420q092;
                    int i2;
                    long j2;
                    C1537400q07 c1537400q072 = c1537400q07;
                    if (c1537400q072 != null && (c1537290pzwRemove2 = this.LIZ.remove(callbackId)) != null && (c1537420q092 = c1537290pzwRemove2.LIZLLL) != null) {
                        String str = c1537290pzwRemove2.LIZ;
                        long j3 = c1537290pzwRemove2.LIZJ;
                        if (j3 > 0) {
                            i2 = 0;
                        } else {
                            i2 = 1;
                        }
                        C1537410q08 c1537410q08 = new C1537410q08(str, i2, c1537290pzwRemove2.LIZIZ, j3);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status_code", c1537420q092.LIZ);
                        jSONObject.put("promise_status", c1537420q092.LIZ);
                        jSONObject.put("timeout_value", c1537420q092.LIZLLL);
                        jSONObject.put("jsb_status", c1537410q08.LIZIZ);
                        jSONObject.put("jsb_name", c1537410q08.LIZ);
                        JSONObject jSONObject2 = new JSONObject();
                        long j4 = c1537410q08.LIZLLL;
                        if (j4 > 0) {
                            j2 = j4 - c1537410q08.LIZJ;
                        } else {
                            j2 = -1;
                        }
                        jSONObject2.put("jsb_cost", j2);
                        jSONObject2.put("promise_cost", c1537420q092.LIZJ - c1537420q092.LIZIZ);
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("jsb_start", c1537410q08.LIZJ);
                        jSONObject3.put("jsb_end", c1537410q08.LIZLLL);
                        jSONObject3.put("promise_start", c1537420q092.LIZIZ);
                        jSONObject3.put("promise_end", c1537420q092.LIZJ);
                        c1537400q072.LIZIZ(process, new C1537530q0K(jSONObject, jSONObject2, jSONObject3));
                    }
                }
            });
            return;
        }
        if (c1537400q07 == null || (c1537290pzwRemove = this.LIZ.remove(callbackId)) == null || (c1537420q09 = c1537290pzwRemove.LIZLLL) == null) {
            return;
        }
        String str = c1537290pzwRemove.LIZ;
        long j2 = c1537290pzwRemove.LIZJ;
        if (j2 > 0) {
            i = 0;
        } else {
            i = 1;
        }
        C1537410q08 c1537410q08 = new C1537410q08(str, i, c1537290pzwRemove.LIZIZ, j2);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status_code", c1537420q09.LIZ);
        jSONObject.put("promise_status", c1537420q09.LIZ);
        jSONObject.put("timeout_value", c1537420q09.LIZLLL);
        jSONObject.put("jsb_status", c1537410q08.LIZIZ);
        jSONObject.put("jsb_name", c1537410q08.LIZ);
        JSONObject jSONObject2 = new JSONObject();
        long j3 = c1537410q08.LIZLLL;
        if (j3 > 0) {
            j = j3 - c1537410q08.LIZJ;
        } else {
            j = -1;
        }
        jSONObject2.put("jsb_cost", j);
        jSONObject2.put("promise_cost", c1537420q09.LIZJ - c1537420q09.LIZIZ);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("jsb_start", c1537410q08.LIZJ);
        jSONObject3.put("jsb_end", c1537410q08.LIZLLL);
        jSONObject3.put("promise_start", c1537420q09.LIZIZ);
        jSONObject3.put("promise_end", c1537420q09.LIZJ);
        c1537400q07.LIZIZ(process, new C1537530q0K(jSONObject, jSONObject2, jSONObject3));
    }
}
