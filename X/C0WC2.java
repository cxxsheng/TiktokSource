package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.accountseal.BdAccountSeal;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0WC2, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WC2 implements InterfaceC823350WBm {
    @Override // X.InterfaceC823350WBm
    public final String methodName() {
        return "unblock.network.request";
    }

    public static void LIZIZ(C823480WBz c823480WBz, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(MiPushMessage.KEY_CONTENT, str);
            jSONObject = new JSONObject(str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.acc10.met1.CallNativeRequest", "responseToJs", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        c823480WBz.LIZIZ(jSONObject);
    }

    @Override // X.InterfaceC823350WBm
    public final void LIZ(InterfaceC823370WBo interfaceC823370WBo, final C823480WBz c823480WBz) {
        String string;
        try {
            JSONObject jSONObject = new JSONObject(c823480WBz.LIZJ);
            final String string2 = JSONObjectProtectorUtils.getString(jSONObject, "url");
            String string3 = JSONObjectProtectorUtils.getString(jSONObject, "method");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("query");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data");
            final String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            if (jSONObjectOptJSONObject != null) {
                StringBuilder sb = new StringBuilder(string2);
                sb.append("?");
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (jSONObjectOptJSONObject.get(next) != null) {
                        string = jSONObjectOptJSONObject.get(next).toString();
                    } else {
                        string = null;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("&");
                    sb2.append(next);
                    sb2.append("=");
                    sb.append(StringBuilderCache.release(sb2));
                    sb.append(string);
                }
                string2 = sb.toString();
            }
            if (jSONObjectOptJSONObject2 != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject2);
            }
            final HashMap map = new HashMap();
            map.put("Content-Type", "text/json; charset=utf-8");
            BdAccountSeal bdAccountSeal = BdAccountSeal.INSTANCE;
            bdAccountSeal.getConfig().getClass();
            final C0HO0 c0ho0 = new C0HO0();
            Object value = bdAccountSeal.getConfig().LJIIJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-innerLooper>(...)");
            TransmitHandler transmitHandler = new TransmitHandler((Looper) value);
            QmiHandler.setName2(transmitHandler, "CallNativeRequest_handle_handler");
            if (string3.equals("post")) {
                transmitHandler.post(new Runnable() { // from class: X.0WCS
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        String str = new String(c0ho0.post(string2, map, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes()), Charsets.UTF_8);
                        C0WC2 c0wc2 = this.f;
                        C823480WBz c823480WBz2 = c823480WBz;
                        c0wc2.getClass();
                        C0WC2.LIZIZ(c823480WBz2, str);
                    }
                });
            } else {
                final String str = string2;
                transmitHandler.post(new Runnable() { // from class: X.0WCP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        String str2 = new String(c0ho0.get(str, map), Charsets.UTF_8);
                        C0WC2 c0wc2 = this.e;
                        C823480WBz c823480WBz2 = c823480WBz;
                        c0wc2.getClass();
                        C0WC2.LIZIZ(c823480WBz2, str2);
                    }
                });
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.acc10.met1.CallNativeRequest", "h", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
