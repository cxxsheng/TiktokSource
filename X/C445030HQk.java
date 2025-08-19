package X;

import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.dispatchersdk.dispatch.URLDispatcher;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.lang.ref.WeakReference;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0HQk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C445030HQk implements InterfaceC284410Aya {
    public static PthreadHandlerThreadV2 LJI;
    public static HandlerC284400AyZ LJII;
    public static String LJIIIIZZ;
    public static volatile C445030HQk LJIIIZ;
    public int LIZ = 120;
    public int LIZIZ = 10;
    public final List<String> LIZJ;
    public int LIZLLL;
    public final AtomicLong LJ;
    public final AtomicBoolean LJFF;

    public final void LIZJ() {
        Message messageObtain = Message.obtain();
        messageObtain.what = 2;
        messageObtain.obj = this;
        LJII.sendMessageDelayed(messageObtain, this.LIZIZ * 1000);
    }

    public C445030HQk() {
        ArrayList arrayList = new ArrayList();
        this.LIZJ = arrayList;
        this.LIZLLL = 0;
        this.LJ = new AtomicLong(0L);
        this.LJFF = new AtomicBoolean(false);
        ((C445050HQm) URLDispatcher.inst().getTNCDepend()).LIZ.LIZ.getClass();
        String[] strArr = C443560HKt.LIZIZ;
        ((C445050HQm) URLDispatcher.inst().getTNCDepend()).LIZ.LIZ.getClass();
        arrayList.addAll(Arrays.asList(strArr));
        try {
            LIZLLL();
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("TNC-Handler");
        LJI = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        final Looper looper = LJI.getLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looper, this) { // from class: X.0AyZ
            public final WeakReference<InterfaceC284410Aya> r;

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    InterfaceC284410Aya interfaceC284410Aya = this.r.get();
                    if (interfaceC284410Aya != null && message != null) {
                        interfaceC284410Aya.handleMsg(message);
                    }
                } finally {
                    StackCarrier.restore();
                }
            }

            {
                this.r = new WeakReference<>(this);
            }
        };
        QmiHandler.setName2(transmitHandler, "TNCManager_<init>_mHandler");
        LJII = (HandlerC284400AyZ) transmitHandler;
        LJIIIIZZ = "0.1.4-douyin";
    }

    public final void LIZLLL() throws ParseException {
        ((C445050HQm) URLDispatcher.inst().getTNCDepend()).LIZ.LIZ.getClass();
        String string = KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "dispatchersdk_tnc_config", 0).getString("tnc_config", "");
        if (TextUtils.isEmpty(string)) {
            ((C445050HQm) URLDispatcher.inst().getTNCDepend()).LIZ.LIZ.getClass();
            string = "{\n    \"data\":{\n        \"ttnet_url_dispatcher_enabled\":1,\n        \"ttnet_dispatch_actions_epoch\":1,\n        \"ttnet_dispatch_actions\":[\n            {\n                \"act_priority\":30003,\n                \"action\":\"tc\",\n                \"param\":{\n                    \"host_group\":[\n                        \"*\"\n                    ],\n                    \"host_replace\":\"api3-core-c.amemv.com\",\n                    \"pattern_group\":[\n                        \"/aweme/v\\\\d+/aweme/post/\",\n                        \"/aweme/v\\\\d+/create/aweme/\",\n                        \"/aweme/v\\\\d+/feed/\",\n                        \"/aweme/v\\\\d+/follow/feed/\",\n                        \"/aweme/v\\\\d+/nearby/feed/\",\n                        \"/aweme/v\\\\d+/notice/\",\n                        \"/aweme/v\\\\d+/user/\",\n                        \"/aweme/v\\\\d+/user/profile/other/\",\n                        \"/aweme/v\\\\d+/user/profile/self/\",\n                        \"/video/openapi/v\\\\d+/\"\n                    ]\n                }\n            }\n        ],\n        \"dispatch_sdk_tnc_config\":{\n            \"send_tnc_host_arrays\":[\n                \"tnc3-alisc1.snssdk.com\",\n                \"tnc3-aliec2.snssdk.com\",\n                \"tnc3-bjlgy.snssdk.com\"\n            ],\n            \"tnc_update_interval\":120,\n            \"tnc_update_fail_interval\":10\n        },\n        \"enable_dispatchsdk_httpdns\":1,\n        \"dispatch_sdk_httpdns\":{\n            \"httpdns_domain\":\"dig.bdurl.net\",\n            \"ttnet_http_dns_preload_batch_host\":[\n            ],\n            \"httpdns_hardcode_ips\":[\n                \"34.102.215.99\"\n            ],\n            \"localdns_cache_ttl\":60,\n            \"httpdns_prefer_time_ms\":2000,\n            \"httpdns_stale_cache_interval\":60,\n            \"enable_compare_localdns_httpdns\":1,\n            \"ttnet_http_dns_timeout\":5,\n            \"ttnet_local_dns_time_out\":5,\n            \"ttnet_http_dns_prefer\":1\n        }\n    },\n    \"message\":\"success\"\n}";
            if (TextUtils.isEmpty("{\n    \"data\":{\n        \"ttnet_url_dispatcher_enabled\":1,\n        \"ttnet_dispatch_actions_epoch\":1,\n        \"ttnet_dispatch_actions\":[\n            {\n                \"act_priority\":30003,\n                \"action\":\"tc\",\n                \"param\":{\n                    \"host_group\":[\n                        \"*\"\n                    ],\n                    \"host_replace\":\"api3-core-c.amemv.com\",\n                    \"pattern_group\":[\n                        \"/aweme/v\\\\d+/aweme/post/\",\n                        \"/aweme/v\\\\d+/create/aweme/\",\n                        \"/aweme/v\\\\d+/feed/\",\n                        \"/aweme/v\\\\d+/follow/feed/\",\n                        \"/aweme/v\\\\d+/nearby/feed/\",\n                        \"/aweme/v\\\\d+/notice/\",\n                        \"/aweme/v\\\\d+/user/\",\n                        \"/aweme/v\\\\d+/user/profile/other/\",\n                        \"/aweme/v\\\\d+/user/profile/self/\",\n                        \"/video/openapi/v\\\\d+/\"\n                    ]\n                }\n            }\n        ],\n        \"dispatch_sdk_tnc_config\":{\n            \"send_tnc_host_arrays\":[\n                \"tnc3-alisc1.snssdk.com\",\n                \"tnc3-aliec2.snssdk.com\",\n                \"tnc3-bjlgy.snssdk.com\"\n            ],\n            \"tnc_update_interval\":120,\n            \"tnc_update_fail_interval\":10\n        },\n        \"enable_dispatchsdk_httpdns\":1,\n        \"dispatch_sdk_httpdns\":{\n            \"httpdns_domain\":\"dig.bdurl.net\",\n            \"ttnet_http_dns_preload_batch_host\":[\n            ],\n            \"httpdns_hardcode_ips\":[\n                \"34.102.215.99\"\n            ],\n            \"localdns_cache_ttl\":60,\n            \"httpdns_prefer_time_ms\":2000,\n            \"httpdns_stale_cache_interval\":60,\n            \"enable_compare_localdns_httpdns\":1,\n            \"ttnet_http_dns_timeout\":5,\n            \"ttnet_local_dns_time_out\":5,\n            \"ttnet_http_dns_prefer\":1\n        }\n    },\n    \"message\":\"success\"\n}")) {
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("local config is");
        sb.append(string);
        StringBuilderCache.release(sb);
        LIZIZ(new JSONObject(string));
    }

    @Override // X.InterfaceC284410Aya
    public final void handleMsg(Message message) {
        if (message != null && (message.obj instanceof C445030HQk)) {
            try {
                int i = message.what;
                if (i != 1) {
                    if (i == 2) {
                        int i2 = this.LIZLLL + 1;
                        this.LIZLLL = i2;
                        if (i2 < ((ArrayList) this.LIZJ).size()) {
                            LJFF(message.arg1, (String) ((ArrayList) this.LIZJ).get(this.LIZLLL));
                            return;
                        }
                        this.LJFF.set(false);
                        return;
                    }
                    return;
                }
                this.LIZLLL = 0;
                LJFF(message.arg1, (String) ((ArrayList) this.LIZJ).get(0));
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    public final void LIZIZ(JSONObject jSONObject) throws ParseException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.dispatchersdk.httpdns.HttpDns");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("onServerConfigChanged", JSONObject.class), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getService", new Class[0]), null, new Object[0]), new Object[]{jSONObject});
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        URLDispatcher.inst().onServerConfigChanged(jSONObject);
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("dispatch_sdk_tnc_config");
        if (jSONObjectOptJSONObject2 != null) {
            int iOptInt = jSONObjectOptJSONObject2.optInt("tnc_update_interval");
            if (iOptInt > 0) {
                this.LIZ = iOptInt;
            }
            int iOptInt2 = jSONObjectOptJSONObject2.optInt("tnc_update_fail_interval");
            if (iOptInt2 > 0) {
                this.LIZIZ = iOptInt2;
            }
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("send_tnc_host_arrays");
            if (jSONArrayOptJSONArray != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(this.LIZJ);
                ((ArrayList) this.LIZJ).clear();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    ((ArrayList) this.LIZJ).add(jSONArrayOptJSONArray.optString(i));
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (!((ArrayList) this.LIZJ).contains(next)) {
                        ((ArrayList) this.LIZJ).add(next);
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0048, code lost:
    
        if (X.C445060HQn.LIZ > 3) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x004a, code lost:
    
        r2 = com.bytedance.memoryx.StringBuilderCache.get();
        r2.append("processName = ");
        r2.append(r3.processName);
        com.bytedance.memoryx.StringBuilderCache.release(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x005c, code lost:
    
        r0 = r3.processName;
        X.C0H7Q.LIZ = r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(int r11) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C445030HQk.LJ(int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0068 A[Catch: all -> 0x0081, TRY_LEAVE, TryCatch #0 {all -> 0x0081, blocks: (B:5:0x0034, B:8:0x003b, B:10:0x0041, B:12:0x0065, B:13:0x0068), top: B:31:0x0034 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0091 A[Catch: JSONException -> 0x00ef, TryCatch #2 {JSONException -> 0x00ef, blocks: (B:2:0x0000, B:16:0x008b, B:18:0x0091, B:20:0x0095, B:22:0x00a6, B:24:0x00af, B:26:0x00eb, B:15:0x0082), top: B:34:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0095 A[Catch: JSONException -> 0x00ef, TryCatch #2 {JSONException -> 0x00ef, blocks: (B:2:0x0000, B:16:0x008b, B:18:0x0091, B:20:0x0095, B:22:0x00a6, B:24:0x00af, B:26:0x00eb, B:15:0x0082), top: B:34:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(int r9, java.lang.String r10) throws java.lang.Throwable {
        /*
            r8 = this;
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch: org.json.JSONException -> Lef
            r6.<init>()     // Catch: org.json.JSONException -> Lef
            r4 = 0
            java.lang.String r0 = "com.dispatchersdk.httpdns.HttpDns"
            java.lang.Class r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.Throwable -> L82
            java.lang.String r1 = "getService"
            java.lang.Class[] r0 = new java.lang.Class[r4]     // Catch: java.lang.Throwable -> L82
            java.lang.reflect.Method r7 = r3.getMethod(r1, r0)     // Catch: java.lang.Throwable -> L82
            java.lang.String r2 = "getHttpDnsResultListBlock"
            r5 = 1
            java.lang.Class[] r1 = new java.lang.Class[r5]     // Catch: java.lang.Throwable -> L82
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            r1[r4] = r0     // Catch: java.lang.Throwable -> L82
            java.lang.reflect.Method r3 = r3.getMethod(r2, r1)     // Catch: java.lang.Throwable -> L82
            java.lang.Object[] r0 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L82
            r2 = 0
            java.lang.Object r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r7, r2, r0)     // Catch: java.lang.Throwable -> L82
            java.lang.Object[] r0 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> L82
            r0[r4] = r10     // Catch: java.lang.Throwable -> L82
            java.lang.Object r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r3, r1, r0)     // Catch: java.lang.Throwable -> L82
            java.util.List r5 = (java.util.List) r5     // Catch: java.lang.Throwable -> L82
            if (r5 == 0) goto L68
            int r0 = r5.size()     // Catch: java.lang.Throwable -> L81
            if (r0 <= 0) goto L68
            r3 = 0
        L3b:
            int r0 = r5.size()     // Catch: java.lang.Throwable -> L81
            if (r3 >= r0) goto L8b
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L81
            java.lang.String r0 = "get domain use httpdns ip : "
            r1.append(r0)     // Catch: java.lang.Throwable -> L81
            java.lang.Object r0 = r5.get(r3)     // Catch: java.lang.Throwable -> L81
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L81
            r1.append(r0)     // Catch: java.lang.Throwable -> L81
            com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L81
            android.util.Pair r1 = new android.util.Pair     // Catch: java.lang.Throwable -> L81
            java.lang.Object r0 = r5.get(r3)     // Catch: java.lang.Throwable -> L81
            r1.<init>(r0, r10)     // Catch: java.lang.Throwable -> L81
            java.lang.String r2 = LIZ(r9, r1, r5)     // Catch: java.lang.Throwable -> L81
            if (r2 != 0) goto L8b
            int r3 = r3 + 1
            goto L3b
        L68:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L81
            java.lang.String r0 = "httpdns resolve failed for host "
            r1.append(r0)     // Catch: java.lang.Throwable -> L81
            r1.append(r10)     // Catch: java.lang.Throwable -> L81
            com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L81
            android.util.Pair r0 = new android.util.Pair     // Catch: java.lang.Throwable -> L81
            r0.<init>(r10, r10)     // Catch: java.lang.Throwable -> L81
            java.lang.String r2 = LIZ(r9, r0, r5)     // Catch: java.lang.Throwable -> L81
            goto L8b
        L81:
            r6 = r5
        L82:
            android.util.Pair r0 = new android.util.Pair     // Catch: org.json.JSONException -> Lef
            r0.<init>(r10, r10)     // Catch: org.json.JSONException -> Lef
            java.lang.String r2 = LIZ(r9, r0, r6)     // Catch: org.json.JSONException -> Lef
        L8b:
            boolean r0 = android.text.TextUtils.isEmpty(r2)     // Catch: org.json.JSONException -> Lef
            if (r0 == 0) goto L95
            r8.LIZJ()     // Catch: org.json.JSONException -> Lef
            return
        L95:
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: org.json.JSONException -> Lef
            r5.<init>(r2)     // Catch: org.json.JSONException -> Lef
            java.lang.String r0 = "message"
            java.lang.String r1 = r5.optString(r0)     // Catch: org.json.JSONException -> Lef
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: org.json.JSONException -> Lef
            if (r0 != 0) goto Leb
            java.lang.String r0 = "success"
            boolean r0 = r0.equals(r1)     // Catch: org.json.JSONException -> Lef
            if (r0 == 0) goto Leb
            java.util.concurrent.atomic.AtomicLong r3 = r8.LJ     // Catch: org.json.JSONException -> Lef
            long r0 = java.lang.System.currentTimeMillis()     // Catch: org.json.JSONException -> Lef
            r3.set(r0)     // Catch: org.json.JSONException -> Lef
            java.util.concurrent.atomic.AtomicBoolean r0 = r8.LJFF     // Catch: org.json.JSONException -> Lef
            r0.set(r4)     // Catch: org.json.JSONException -> Lef
            r8.LIZIZ(r5)     // Catch: org.json.JSONException -> Lef
            com.dispatchersdk.dispatch.URLDispatcher r0 = com.dispatchersdk.dispatch.URLDispatcher.inst()     // Catch: org.json.JSONException -> Lef
            X.0HQo r0 = r0.getTNCDepend()     // Catch: org.json.JSONException -> Lef
            X.0HQm r0 = (X.C445050HQm) r0     // Catch: org.json.JSONException -> Lef
            X.1A3O r0 = r0.LIZ     // Catch: org.json.JSONException -> Lef
            X.0HQp r0 = r0.LIZ     // Catch: org.json.JSONException -> Lef
            r0.getClass()     // Catch: org.json.JSONException -> Lef
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE     // Catch: org.json.JSONException -> Lef
            android.content.Context r1 = r0.getApplicationContext()     // Catch: org.json.JSONException -> Lef
            java.lang.String r0 = "dispatchersdk_tnc_config"
            android.content.SharedPreferences r0 = com.ss.android.ugc.aweme.keva.KevaSpAopHook.getSharedPreferences(r1, r0, r4)     // Catch: org.json.JSONException -> Lef
            android.content.SharedPreferences$Editor r1 = r0.edit()     // Catch: org.json.JSONException -> Lef
            java.lang.String r0 = "tnc_config"
            r1.putString(r0, r2)     // Catch: org.json.JSONException -> Lef
            r1.apply()     // Catch: org.json.JSONException -> Lef
            return
        Leb:
            r8.LIZJ()     // Catch: org.json.JSONException -> Lef
            return
        Lef:
            r8.LIZJ()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C445030HQk.LJFF(int, java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x015d A[Catch: IOException -> 0x0161, TRY_LEAVE, TryCatch #10 {IOException -> 0x0161, blocks: (B:54:0x0158, B:56:0x015d), top: B:87:0x0158 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0172 A[Catch: IOException -> 0x0176, TRY_LEAVE, TryCatch #0 {IOException -> 0x0176, blocks: (B:64:0x016d, B:66:0x0172), top: B:81:0x016d }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01a5 A[Catch: JSONException -> 0x01f0, TryCatch #12 {JSONException -> 0x01f0, blocks: (B:70:0x017f, B:72:0x01a5, B:73:0x01a9, B:75:0x01af, B:76:0x01b7), top: B:89:0x017f }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x016d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0158 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(int r10, android.util.Pair r11, java.util.List r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 501
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C445030HQk.LIZ(int, android.util.Pair, java.util.List):java.lang.String");
    }
}
