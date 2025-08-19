package X;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.dtrait.constant.DTraitRiskType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorCompletionService;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IA0, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IA0 extends C0IA2 {
    public final Map<String, C0IAL> LJ;
    public final List<String> LJFF;
    public volatile String LJI;

    @Override // X.C0IA2
    public final List<String> LIZIZ() {
        ((ArrayList) this.LJFF).add("d_i0");
        ((ArrayList) this.LJFF).add("d_a0");
        ((ArrayList) this.LJFF).add("d_r0");
        ((ArrayList) this.LJFF).add("d_b0");
        ((ArrayList) this.LJFF).add("d_m0");
        return this.LJFF;
    }

    public final void LIZLLL() {
        if (((ArrayList) this.LIZ).size() <= 0) {
            return;
        }
        ExecutorCompletionService executorCompletionService = new ExecutorCompletionService(C0HH1.LJ.LIZIZ(new Object[0]));
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            executorCompletionService.submit((C0IAM) it.next());
        }
        for (int i = 0; i < ((ArrayList) this.LIZ).size(); i++) {
            try {
                C0IAL c0ial = (C0IAL) executorCompletionService.take().get(5L, TimeUnit.SECONDS);
                ((HashMap) this.LJ).put(c0ial.LIZ, c0ial);
                Logger.debug();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dev4.dtrait.ha.DTraitCollectHandlerImpl", "col1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final void LJ(final JSONObject jSONObject) throws JSONException {
        C466500IAz c466500IAz;
        if (((HashMap) this.LJ).size() <= 0) {
            return;
        }
        final JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry entry : ((HashMap) this.LJ).entrySet()) {
            try {
                jSONObject2.putOpt((String) entry.getKey(), C465320I6l.LIZ(((C0IAL) entry.getValue()).LJ));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dev4.dtrait.ha.DTraitCollectHandlerImpl", "r", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (C0IBQ.LIZ && (c466500IAz = (C466500IAz) C467250IDw.LIZ(C466500IAz.class)) != null) {
            this.LJI = c466500IAz.LIZ.LIZ("[status_collect]", DTraitRiskType.HIGH, 30000).get("x-tt-device-dtrait");
        }
        C0HH1.LIZIZ.LIZIZ(new Object[0]).execute(new Runnable() { // from class: X.0IA3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject.putOpt("encrypted_dtrait", this.c.LJI);
                    jSONObject.putOpt("device_type", Build.MODEL);
                    jSONObject.putOpt("device_platform", "android");
                    jSONObject3.putOpt("header", C465320I6l.LIZ(jSONObject));
                    jSONObject3.putOpt("client_time", Long.valueOf(System.currentTimeMillis() / 1000));
                    jSONObject3.putOpt("data", jSONObject2);
                    jSONObject3.putOpt("version", Integer.valueOf(this.c.LIZLLL.LJFF));
                    TextUtils.equals(C466210I9w.LIZ, "local_test");
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.dev4.dtrait.ha.DTraitCollectHandlerImpl$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
                JSONObject jSONObjectLIZIZ = C0IAK.LIZIZ(this.c.LIZIZ, jSONObject3, C0IA2.LIZJ(jSONObject));
                C0IA6 c0ia6 = this.c.LIZLLL;
                c0ia6.getClass();
                try {
                    if (jSONObjectLIZIZ.optString("message", "").equals("ok")) {
                        String strOptString = jSONObjectLIZIZ.optString("data");
                        if (!TextUtils.isEmpty(strOptString)) {
                            c0ia6.LIZLLL(strOptString);
                            c0ia6.LIZ(strOptString);
                        }
                    }
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.dev4.dtrait.extra_finger.ExtraLoaderConfigHandler", "updateSpLoaderConfig", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public C0IA0(Context context, C0IA6 c0ia6, C0IAH c0iah) {
        super(context, c0ia6, c0iah);
        this.LJI = "";
        this.LJ = new HashMap();
        this.LJFF = new ArrayList();
    }
}
