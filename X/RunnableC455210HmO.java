package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.usergrowth.data.deviceinfo.HostCommonServices;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0HmO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC455210HmO implements Runnable, InterfaceC455300HmX {
    public CallbackRunnable _d_p;
    public final Context a;
    public final int b;
    public final long c;
    public final boolean d;
    public final boolean e;
    public JSONObject f;
    public List<List<String>> g;
    public final JSONArray h = new JSONArray();
    public final AtomicInteger i = new AtomicInteger(0);
    public final HandlerC455290HmW j;

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        SharedPreferences sharedPreferences;
        try {
            String strLIZ = C455240HmR.LIZ("/weasel/v1/scheme_list/");
            Uri.Builder builderBuildUpon = Uri.parse(strLIZ).buildUpon();
            if (builderBuildUpon != null) {
                builderBuildUpon.appendQueryParameter("cid", "3");
                strLIZ = builderBuildUpon.toString();
            }
            HashMap map = new HashMap();
            InterfaceC455200HmN interfaceC455200HmN = (InterfaceC455200HmN) C455610Hn2.LIZ(InterfaceC455200HmN.class);
            String string = null;
            if (interfaceC455200HmN != null) {
                try {
                    str = interfaceC455200HmN.get(strLIZ, HostCommonServices.LIZ(map));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.use88.dat.dev32.HostCommonServices", "executeGetRequest", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            } else {
                str = null;
            }
            List<List<String>> listLIZ = LIZ(str);
            this.g = listLIZ;
            if (this.d && ((ArrayList) listLIZ).isEmpty()) {
                SharedPreferences sharedPreferences2 = C437130GyK.LIZ(this.a).LIZ;
                if (sharedPreferences2 != null) {
                    string = sharedPreferences2.getString("VALID_RESPONSE_CACHE", null);
                }
                if (!TextUtils.isEmpty(string) && !string.equals(str)) {
                    this.g = LIZ(string);
                }
            }
            if (((ArrayList) this.g).isEmpty()) {
                return;
            }
            if (this.d && TextUtils.isEmpty(string) && (sharedPreferences = C437130GyK.LIZ(this.a).LIZ) != null) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putString("VALID_RESPONSE_CACHE", str);
                editorEdit.apply();
            }
            this.j.post(new RunnableC455220HmP(this));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.SchemeCheckTask", "ru", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // X.InterfaceC455300HmX
    public final void handleMsg(Message message) {
        if (message != null && message.what == 11) {
            this.j.postDelayed(new Runnable() { // from class: X.0HmQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    HostCommonServices.LIZIZ(new RunnableC455220HmP(this.a));
                }
            }, this.c);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<java.util.List<java.lang.String>> LIZ(java.lang.String r11) {
        /*
            r10 = this;
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            boolean r0 = android.text.TextUtils.isEmpty(r11)
            if (r0 == 0) goto Lc
            return r4
        Lc:
            boolean r0 = android.text.TextUtils.isEmpty(r11)
            java.lang.String r6 = "1"
            java.lang.String r5 = ""
            r9 = 0
            if (r0 != 0) goto L3d
            java.lang.String r0 = "\""
            java.lang.String r0 = r11.replace(r0, r5)     // Catch: java.lang.Exception -> L2c
            byte[] r1 = com.bytedance.security.Sword.Sword.clientUnpackedBase64(r0)     // Catch: java.lang.Exception -> L2c
            if (r1 == 0) goto L3d
            int r0 = r1.length     // Catch: java.lang.Exception -> L2c
            if (r0 == 0) goto L3d
            java.lang.String r2 = new java.lang.String     // Catch: java.lang.Exception -> L2c
            r2.<init>(r1)     // Catch: java.lang.Exception -> L2c
            goto L3e
        L2c:
            r3 = move-exception
            java.lang.String r2 = "c.b.use88.dat.dev32.EncryptUtils"
            java.lang.String r1 = "decryptWithSWord"
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r2, r1, r0, r6)
            java.lang.String r1 = "EncryptUtils"
            java.lang.String r0 = "decryptWithSWord()..."
            X.C455090HmC.LIZJ(r1, r0, r3)
        L3d:
            r2 = r9
        L3e:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            r8 = 0
            if (r0 != 0) goto L96
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L50
            r1.<init>(r2)     // Catch: org.json.JSONException -> L50
            goto L60
        L50:
            r3 = move-exception
            java.lang.String r2 = "c.b.use88.dat.dev32.SchemeCheckTask"
            java.lang.String r1 = "pares1"
            java.lang.String r0 = "org/json/JSONException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r2, r1, r0, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r3)
            r1 = r9
        L60:
            if (r1 == 0) goto L96
            java.lang.String r0 = "msg"
            java.lang.String r2 = r1.optString(r0, r5)
            java.lang.String r0 = "result"
            org.json.JSONObject r1 = r1.optJSONObject(r0)
            java.lang.String r0 = "success"
            boolean r0 = r0.equalsIgnoreCase(r2)
            if (r0 == 0) goto L94
            if (r1 == 0) goto L94
            java.lang.String r0 = "url_list"
            org.json.JSONArray r2 = r1.optJSONArray(r0)
        L81:
            if (r2 == 0) goto L96
            r1 = 0
        L84:
            int r0 = r2.length()
            if (r1 >= r0) goto L96
            java.lang.String r0 = r2.optString(r1)
            r7.add(r0)
            int r1 = r1 + 1
            goto L84
        L94:
            r2 = r9
            goto L81
        L96:
            boolean r0 = r7.isEmpty()
            if (r0 == 0) goto L9d
            return r4
        L9d:
            int r3 = r7.size()
            long r5 = r10.c
            r1 = 0
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 <= 0) goto Le0
            int r0 = r10.b
            if (r0 <= 0) goto Le0
            if (r3 < r0) goto Le0
            java.util.Iterator r3 = r7.iterator()
        Lb3:
            r2 = r9
        Lb4:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lda
            java.lang.Object r1 = r3.next()
            int r0 = r10.b
            int r0 = r8 % r0
            if (r0 != 0) goto Lc9
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        Lc9:
            if (r2 == 0) goto Lce
            r2.add(r1)
        Lce:
            int r8 = r8 + 1
            int r0 = r10.b
            int r0 = r8 % r0
            if (r0 != 0) goto Lb4
            r4.add(r2)
            goto Lb3
        Lda:
            if (r2 == 0) goto Ldf
            r4.add(r2)
        Ldf:
            return r4
        Le0:
            r4.add(r7)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC455210HmO.LIZ(java.lang.String):java.util.List");
    }

    public RunnableC455210HmO(Context context, JSONObject jSONObject, JSONObject jSONObject2) {
        boolean z;
        HandlerC455290HmW handlerC455290HmW = new HandlerC455290HmW(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(handlerC455290HmW, "SchemeCheckTask_<init>_mHandler");
        this.j = handlerC455290HmW;
        this.a = context;
        this.c = jSONObject.optLong("scheme_check_interval");
        this.b = jSONObject.optInt("scheme_check_number");
        if (jSONObject.optInt("scheme_check_with_sp", 0) > 0) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        this.e = jSONObject.optInt("collect_app_more_info", 1) > 0;
        this.f = jSONObject2;
    }
}
