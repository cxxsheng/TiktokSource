package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdturing.BdTuringConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0WCC, reason: invalid class name */
/* loaded from: classes14.dex */
public class C0WCC implements InterfaceC823360WBn {
    public void LIZIZ() {
    }

    public void LIZJ() {
    }

    public void LIZLLL(C0WC0 c0wc0) {
    }

    public void LJ(C0WC0 c0wc0) {
    }

    public void LJFF(C0WC0 c0wc0) {
    }

    public void LJII() {
    }

    public void LJIIIIZZ(int i, int i2, boolean z) {
    }

    public void LJIIIZ(int i, int i2, boolean z) {
    }

    public void LJIIJ(String str, C0WCD c0wcd) {
    }

    public void LJIIJJI(String str, String str2, String str3, int i, JSONObject jSONObject) {
    }

    public void LJIIL(String str) {
    }

    public void LJIILIIL(String str, String str2) {
    }

    public void LJIILL() {
    }

    public void LJIILLIIL(int i, String str) {
    }

    public final void LJI(final C0WC0 c0wc0) {
        final String strReplaceAll;
        String string;
        try {
            JSONObject jSONObject = new JSONObject(c0wc0.LIZIZ);
            final String string2 = JSONObjectProtectorUtils.getString(jSONObject, "url");
            String string3 = JSONObjectProtectorUtils.getString(jSONObject, "method");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("query");
            Object objOpt = jSONObject.opt("data");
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
            if (objOpt == null) {
                strReplaceAll = "";
            } else {
                strReplaceAll = objOpt.toString().replaceAll("\\\\/", "/");
            }
            final HashMap map = new HashMap();
            map.put("Content-Type", "application/json; charset=utf-8");
            if (string3.equals("post")) {
                C0WCB c0wcb = C0WBR.LIZ;
                Runnable runnable = new Runnable() { // from class: X.0WCR
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        String str;
                        C0HQO httpClient;
                        BdTuringConfig bdTuringConfig = C0WBQ.LIZ.LIZ;
                        if (bdTuringConfig != null && (httpClient = bdTuringConfig.getHttpClient()) != null) {
                            str = new String(httpClient.post(string2, map, strReplaceAll.getBytes()), Charsets.UTF_8);
                        } else {
                            str = "";
                        }
                        C0WCC c0wcc = this.e;
                        C0WC0 c0wc02 = c0wc0;
                        c0wcc.getClass();
                        C0WCC.LJIILJJIL(c0wc02, str);
                    }
                };
                HandlerC826170WMi handlerC826170WMi = c0wcb.LIZIZ;
                if (handlerC826170WMi != null) {
                    handlerC826170WMi.post(runnable);
                    return;
                }
                return;
            }
            C0WCB c0wcb2 = C0WBR.LIZ;
            Runnable runnable2 = new Runnable() { // from class: X.0WCQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    String str;
                    C0HQO httpClient;
                    BdTuringConfig bdTuringConfig = C0WBQ.LIZ.LIZ;
                    if (bdTuringConfig != null && (httpClient = bdTuringConfig.getHttpClient()) != null) {
                        str = new String(httpClient.get(string2, map), Charsets.UTF_8);
                    } else {
                        str = "";
                    }
                    C0WCC c0wcc = this.d;
                    C0WC0 c0wc02 = c0wc0;
                    c0wcc.getClass();
                    C0WCC.LJIILJJIL(c0wc02, str);
                }
            };
            HandlerC826170WMi handlerC826170WMi2 = c0wcb2.LIZIZ;
            if (handlerC826170WMi2 != null) {
                handlerC826170WMi2.post(runnable2);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.met1.VerifyDialogHandler", "nativeRequest", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f8  */
    /* JADX WARN: Type inference failed for: r0v78, types: [X.0WCD] */
    @Override // X.InterfaceC823360WBn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(final X.C0WC0 r21) {
        /*
            Method dump skipped, instructions count: 720
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0WCC.LIZ(X.0WC0):void");
    }

    public static void LJIILJJIL(C0WC0 c0wc0, String str) throws JSONException {
        int i = !TextUtils.isEmpty(str) ? 1 : 0;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(MiPushMessage.KEY_CONTENT, str);
            jSONObject = new JSONObject(str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.met1.VerifyDialogHandler", "responseToJs", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            i = 0;
        }
        c0wc0.LIZLLL(i, jSONObject);
    }
}
