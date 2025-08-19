package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14RS, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14RS implements C07VH {
    public JSONArray a = new JSONArray();
    public final CopyOnWriteArrayList<JSONObject> b = new CopyOnWriteArrayList<>();
    public JSONObject c = new JSONObject();

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GiftPanelTraceService_onStop");
        transmitHandler.post(new Runnable() { // from class: X.14RT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.a = new JSONArray();
                this.a.b.clear();
                this.a.c = new JSONObject();
            }
        });
    }

    public final void LIZIZ(final JSONObject state) {
        Intrinsics.checkNotNullParameter(state, "state");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GiftPanelTraceService_addStateTrace");
        transmitHandler.post(new Runnable() { // from class: X.14Qo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.c = state;
            }
        });
    }

    public final void LIZJ(final String traceInfo) {
        Intrinsics.checkNotNullParameter(traceInfo, "traceInfo");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GiftPanelTraceService_addTraceString");
        transmitHandler.post(new Runnable() { // from class: X.14RU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.a.put(traceInfo);
            }
        });
    }

    public final void LIZ(final String actionName, final String actionInfo) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(actionInfo, "actionInfo");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GiftPanelTraceService_addActionTrace");
        transmitHandler.post(new Runnable() { // from class: X.14Ps
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                C14RS c14rs = this.a;
                CopyOnWriteArrayList<JSONObject> copyOnWriteArrayList = c14rs.b;
                String str = actionName;
                String str2 = actionInfo;
                c14rs.getClass();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(str, str2);
                copyOnWriteArrayList.add(jSONObject);
            }
        });
    }
}
