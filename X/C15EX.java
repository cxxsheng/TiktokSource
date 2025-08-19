package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.15EX, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15EX extends C15EV {
    public static final /* synthetic */ int e = 0;
    public final HashMap<String, IPushPermissionGuideData> c = new HashMap<>();
    public final HashMap<String, InterfaceC1761330vpI> d = new HashMap<>();

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        super.release();
        this.d.clear();
        EventBusWrapper.unregister(this);
    }

    public C15EX() {
        EventBusWrapper.register(this);
    }

    @Subscribe
    public final void onPermissionResultEvent(C20526815Dr event) {
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC1761330vpI interfaceC1761330vpI = this.d.get(event.LIZ);
        if (interfaceC1761330vpI != null) {
            C15EZ c15ez = new C15EZ();
            int i = event.LIZIZ;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            c15ez.LIZIZ = "0";
                        }
                    } else {
                        c15ez.LIZIZ = ProfileManager.VERSION;
                    }
                } else {
                    c15ez.LIZ = "0";
                }
            } else {
                c15ez.LIZ = ProfileManager.VERSION;
            }
            interfaceC1761330vpI.LIZ(c15ez, "");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LIZ(X.C15EY r6) throws org.json.JSONException {
        /*
            java.lang.String r5 = "1"
            org.json.JSONObject r4 = new org.json.JSONObject
            r4.<init>()
            java.lang.String r2 = "toast_enable"
            com.bytedance.ies.xbridge.XReadableMap r0 = r6.LIZJ     // Catch: org.json.JSONException -> L35
            if (r0 == 0) goto L15
            boolean r1 = r0.hasKey(r2)     // Catch: org.json.JSONException -> L35
            r0 = 1
            if (r1 != r0) goto L15
            goto L16
        L15:
            r0 = 0
        L16:
            if (r0 == 0) goto L21
            com.bytedance.ies.xbridge.XReadableMap r0 = r6.LIZJ     // Catch: org.json.JSONException -> L35
            java.lang.String r0 = r0.getString(r2)     // Catch: org.json.JSONException -> L35
            r4.put(r2, r0)     // Catch: org.json.JSONException -> L35
        L21:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: org.json.JSONException -> L35
            r2.<init>()     // Catch: org.json.JSONException -> L35
            java.lang.String r0 = "enable_skip_permission_fc"
            r2.put(r0, r5)     // Catch: org.json.JSONException -> L35
            java.lang.String r1 = "string_features"
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r2)     // Catch: org.json.JSONException -> L35
            r4.put(r1, r0)     // Catch: org.json.JSONException -> L35
            return r4
        L35:
            r3 = move-exception
            java.lang.String r2 = "org/json/JSONException"
            java.lang.String r1 = "c.s.a.u.pus.per3.js.not52"
            java.lang.String r0 = "cexd"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C15EX.LIZ(X.15EY):org.json.JSONObject");
    }

    public static void LIZIZ(int i, Boolean bool, String str) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i);
        if (str != null && str.length() != 0) {
            jSONObject.put("err_msg", str);
        }
        if (bool != null) {
            jSONObject.put("open", bool.booleanValue());
        }
        EventCenter.enqueueEvent(new Event("onPushGuideCallback", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
    }
}
