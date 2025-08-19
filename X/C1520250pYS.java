package X;

import O.O;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.web.jsbridge2.IBridgePermissionConfigurator;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.bytedance.ies.web.jsbridge2.PermissionConfig;
import com.bytedance.ies.web.jsbridge2.SwitchConfigEnum;
import com.bytedance.ies.web.jsbridge2.TimeLineEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.crossplatform.CrossPlatformServiceImpl;
import com.ss.android.ugc.aweme.launcher.config.jsbridge2.JsBridge2PermissionConfigurator;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.SoftReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pYS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1520250pYS {
    public final Collection<String> LIZ;
    public final IBridgePermissionConfigurator LIZJ;
    public final String LJ;
    public final Executor LJFF;
    public final TransmitHandler LJI;
    public volatile boolean LJII;
    public final AtomicBoolean LJIIIIZZ;
    public final Map<String, PermissionConfig> LIZIZ = new ConcurrentHashMap();
    public final Map<Integer, SoftReference<InterfaceC1520480pYp>> LIZLLL = new ConcurrentHashMap();

    public C1520250pYS(IBridgePermissionConfigurator iBridgePermissionConfigurator) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PermissionConfigRepository_<init>_mainThreadHandler");
        this.LJI = transmitHandler;
        this.LJII = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.LJIIIIZZ = atomicBoolean;
        this.LIZJ = iBridgePermissionConfigurator;
        if (TextUtils.isEmpty(null)) {
            this.LJ = IBridgePermissionConfigurator.RegionConfig.CN.url;
        } else {
            this.LJ = null;
        }
        ExecutorService defaultExecutor = ThreadPoolHelper.getDefaultExecutor();
        this.LJFF = defaultExecutor;
        LinkedList linkedList = new LinkedList();
        linkedList.add("webcast");
        this.LIZ = new LinkedList(linkedList);
        if (JsBridge2.LJIIJ.LIZ().LIZ(SwitchConfigEnum.PERMISSION_CONFIG_INTERNAL_INIT)) {
            if (!atomicBoolean.compareAndSet(false, true)) {
                C1519850pXo c1519850pXo = new C1519850pXo();
                c1519850pXo.LIZJ(Boolean.FALSE, "fetch_permission_config");
                c1519850pXo.LIZ("label_enable_permission_check", JsBridge2.LJIIIZ);
                JsBridge2PermissionConfigurator jsBridge2PermissionConfigurator = (JsBridge2PermissionConfigurator) iBridgePermissionConfigurator;
                String string = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("jsbridge2-permission", 1).getString("com.bytedance.ies.web.jsbridge2.PermissionConfigRepository.permission_config_response", "");
                if (TextUtils.isEmpty(string)) {
                    string = jsBridge2PermissionConfigurator.LIZIZ();
                    LJ(string, "from_injection", null);
                } else {
                    LJ(string, "from_storage", null);
                }
                LIZLLL(true, string, null);
            }
            defaultExecutor.execute(new Runnable() { // from class: X.0pYe
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZIZ(null);
                }
            });
        }
    }

    public final void LIZIZ(InterfaceC1520470pYo interfaceC1520470pYo) {
        C1519850pXo c1519850pXo = new C1519850pXo();
        c1519850pXo.LIZJ(Boolean.TRUE, "fetch_permission_config");
        c1519850pXo.LIZ("label_enable_permission_check", JsBridge2.LJIIIZ);
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            jSONObject2.put("aid", appContextManager.getAppId());
            jSONObject2.put(Constants.EXTRA_KEY_APP_VERSION, appContextManager.getBussinessVersionName());
            jSONObject2.put("os", 0);
            jSONObject2.put("device_id", AppLog.getServerDeviceId());
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("channel", "_jsb_auth");
            jSONObject3.put("local_version", 0);
            jSONArray.put(jSONObject3);
            for (String str : this.LIZ) {
                JSONObject jSONObject4 = new JSONObject();
                new StringBuilder();
                jSONObject4.put("channel", O.C("_jsb_auth.", str));
                jSONObject4.put("local_version", 0);
                jSONArray.put(jSONObject4);
            }
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put(CrossPlatformServiceImpl.LIZIZ().getGeckoAccessKey(), jSONArray);
            jSONObject.put("common", jSONObject2);
            jSONObject.put("deployment", jSONObject5);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.jsb2.PermissionConfigRepository", "cfetpbo", "org/json/JSONException", ProfileManager.VERSION);
            C1519850pXo c1519850pXo2 = new C1519850pXo();
            c1519850pXo2.LIZJ(e.getClass().getSimpleName(), "exception_name");
            c1519850pXo2.LIZJ(e.getMessage(), "exception_message");
            c1519850pXo2.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "param");
            c1519850pXo2.LIZ("label_create_fetch_param_exception", JsBridge2.LJIIIZ);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        ((JsBridge2PermissionConfigurator) this.LIZJ).LIZ(this.LJ, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(), new C1520410pYi(this, interfaceC1520470pYo, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
    }

    public final PermissionConfig LIZJ(String str, List<TimeLineEvent> list) {
        if (!((LinkedList) this.LIZ).contains(str) && !TextUtils.equals(str, "host")) {
            C1519850pXo c1519850pXo = new C1519850pXo();
            c1519850pXo.LIZJ(str, "namespace");
            c1519850pXo.LIZJ(str, "list");
            c1519850pXo.LIZ("label_illegal_namespace", list);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Namespace: ");
            sb.append(str);
            sb.append(" not registered.");
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        return LIZ(str, list, null);
    }

    public final PermissionConfig LIZ(String str, List list, JSONObject jSONObject) {
        PermissionConfig permissionConfig = (PermissionConfig) ((ConcurrentHashMap) this.LIZIZ).get(str);
        C1519850pXo c1519850pXo = new C1519850pXo();
        c1519850pXo.LIZJ(str, "namespace");
        if (permissionConfig == null) {
            this.LIZJ.getClass();
            this.LIZJ.getClass();
            C1520280pYV c1520280pYV = new C1520280pYV();
            this.LIZJ.getClass();
            PermissionConfig permissionConfig2 = new PermissionConfig(str, c1520280pYV, ThreadPoolHelper.getDefaultExecutor(), jSONObject, list);
            ((ConcurrentHashMap) this.LIZIZ).put(str, permissionConfig2);
            c1519850pXo.LIZ("label_repository_create_config", list);
            return permissionConfig2;
        }
        if (jSONObject == null) {
            return permissionConfig;
        }
        permissionConfig.LJ(list, jSONObject);
        InterfaceC1520390pYg interfaceC1520390pYg = permissionConfig.LIZJ;
        String str2 = permissionConfig.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("com.bytedance.ies.web.jsbridge2.PermissionConfig.");
        sb.append(str2);
        interfaceC1520390pYg.write(StringBuilderCache.release(sb), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        c1519850pXo.LIZ("label_repository_update_config", list);
        return permissionConfig;
    }

    public static void LJ(String str, String str2, String str3) {
        C1519850pXo c1519850pXo = new C1519850pXo();
        c1519850pXo.LIZLLL();
        c1519850pXo.LIZJ(str2, "from");
        c1519850pXo.LIZ = "label_parse_package_version";
        if (!TextUtils.isEmpty(str3)) {
            c1519850pXo.LIZJ(str3, "url");
        }
        if (TextUtils.isEmpty(str)) {
            c1519850pXo.LIZJ("null", "response");
            ((CopyOnWriteArrayList) JsBridge2.LJIIIZ).add(c1519850pXo.LIZIZ());
            return;
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                c1519850pXo.LIZJ(str, "response");
                ((CopyOnWriteArrayList) JsBridge2.LJIIIZ).add(c1519850pXo.LIZIZ());
                return;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("packages");
            if (jSONObjectOptJSONObject2 == null) {
                c1519850pXo.LIZJ(str, "response");
                ((CopyOnWriteArrayList) JsBridge2.LJIIIZ).add(c1519850pXo.LIZIZ());
                return;
            }
            Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObjectOptJSONObject2, next);
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = (JSONObject) jSONArray.get(i);
                    String string = JSONObjectProtectorUtils.getString(jSONObject, "channel");
                    Long lValueOf = Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "package_version"));
                    new StringBuilder();
                    c1519850pXo.LIZJ(lValueOf, O.C(next, "_", string));
                }
            }
            ((CopyOnWriteArrayList) JsBridge2.LJIIIZ).add(c1519850pXo.LIZIZ());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.jsb2.PermissionConfigRepository", "parsePackageVersion", "org/json/JSONException", ProfileManager.VERSION);
            c1519850pXo.LIZJ(str, "response");
            c1519850pXo.LIZJ(e.getClass().getSimpleName(), "exception_name");
            c1519850pXo.LIZJ(e.getMessage(), "exception_message");
            ((CopyOnWriteArrayList) JsBridge2.LJIIIZ).add(c1519850pXo.LIZIZ());
        }
    }

    public final void LIZLLL(boolean z, final String str, final InterfaceC1520470pYo interfaceC1520470pYo) {
        if (!TextUtils.isEmpty(str)) {
            if (!z) {
                this.LIZJ.getClass();
                new C1520280pYV().LIZ("com.bytedance.ies.web.jsbridge2.PermissionConfigRepository.permission_config_response", new InterfaceC1520460pYn() { // from class: X.0pYR
                    @Override // X.InterfaceC1520460pYn
                    public final void LIZ(String str2) throws JSONException {
                        JSONObject jSONObjectOptJSONObject;
                        JSONObject jSONObjectOptJSONObject2;
                        C1520250pYS c1520250pYS = this.LIZ;
                        String str3 = str;
                        c1520250pYS.getClass();
                        try {
                            JSONObject jSONObject = new JSONObject(str3);
                            if (jSONObject.optInt("status") == 0) {
                                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("data");
                                if (jSONObjectOptJSONObject3 == null) {
                                    jSONObjectOptJSONObject = null;
                                } else {
                                    jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("packages");
                                }
                                if (jSONObjectOptJSONObject != null && !TextUtils.isEmpty(str2)) {
                                    JSONObject jSONObject2 = new JSONObject(str2);
                                    JSONObject jSONObjectOptJSONObject4 = jSONObject2.optJSONObject("data");
                                    if (jSONObjectOptJSONObject4 != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject4.optJSONObject("packages")) != null) {
                                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                                        while (itKeys.hasNext()) {
                                            String next = itKeys.next();
                                            jSONObjectOptJSONObject2.put(next, JSONObjectProtectorUtils.getJSONArray(jSONObjectOptJSONObject, next));
                                        }
                                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                                        c1520250pYS.LIZJ.getClass();
                                        new C1520280pYV().write("com.bytedance.ies.web.jsbridge2.PermissionConfigRepository.permission_config_response", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                        C1520250pYS.LJ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "from_merge", null);
                                        return;
                                    }
                                    c1520250pYS.LIZJ.getClass();
                                    new C1520280pYV().write("com.bytedance.ies.web.jsbridge2.PermissionConfigRepository.permission_config_response", str3);
                                    return;
                                }
                                c1520250pYS.LIZJ.getClass();
                                new C1520280pYV().write("com.bytedance.ies.web.jsbridge2.PermissionConfigRepository.permission_config_response", str3);
                            }
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ie.web.jsb2.PermissionConfigRepository", "lambda$handleResponse$3", "org/json/JSONException", ProfileManager.VERSION);
                            C1519850pXo c1519850pXo = new C1519850pXo();
                            c1519850pXo.LIZJ(e.getClass().getSimpleName(), "exception_name");
                            c1519850pXo.LIZJ(e.getMessage(), "exception_message");
                            c1519850pXo.LIZJ(str3, "response");
                            c1519850pXo.LIZJ(str2, "value");
                            c1519850pXo.LIZ("label_repository_merge_config_exception", JsBridge2.LJIIIZ);
                        }
                    }
                });
            }
            try {
                JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(JSONObjectProtectorUtils.getJSONObject(new JSONObject(str), "data"), "packages");
                this.LIZJ.getClass();
                JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, CrossPlatformServiceImpl.LIZIZ().getGeckoAccessKey());
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                    String strOptString = jSONObject2.optString("channel");
                    if (TextUtils.equals(strOptString, "_jsb_auth")) {
                        LIZ("host", JsBridge2.LJIIIZ, jSONObject2);
                    } else if (strOptString.startsWith("_jsb_auth.")) {
                        LIZ(strOptString.replace("_jsb_auth.", ""), JsBridge2.LJIIIZ, jSONObject2);
                    }
                }
                C1519850pXo c1519850pXo = new C1519850pXo();
                this.LIZJ.getClass();
                c1519850pXo.LIZJ(CrossPlatformServiceImpl.LIZIZ().getGeckoAccessKey(), "key");
                c1519850pXo.LIZ("label_repository_parse_config", JsBridge2.LJIIIZ);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.web.jsb2.PermissionConfigRepository", "parseConfigurations", "org/json/JSONException", ProfileManager.VERSION);
                C1519850pXo c1519850pXo2 = new C1519850pXo();
                c1519850pXo2.LIZJ(e.getClass().getSimpleName(), "exception_name");
                c1519850pXo2.LIZJ(e.getMessage(), "exception_message");
                if (TextUtils.isEmpty(str)) {
                    str = "null";
                }
                c1519850pXo2.LIZJ(str, "response");
                c1519850pXo2.LIZ("label_repository_parse_config_exception", JsBridge2.LJIIIZ);
            }
            this.LJII = true;
            C1519850pXo c1519850pXo3 = new C1519850pXo();
            c1519850pXo3.LIZJ("true", "config_repository_fetched");
            c1519850pXo3.LIZ("label_permission_checker_fetch", JsBridge2.LJIIIZ);
            this.LJI.post(new Runnable() { // from class: X.0pYT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1520470pYo interfaceC1520470pYo2 = interfaceC1520470pYo;
                    if (interfaceC1520470pYo2 != null) {
                        interfaceC1520470pYo2.LIZ();
                    }
                    try {
                        Iterator it = ((ConcurrentHashMap) this.b.LIZLLL).entrySet().iterator();
                        while (it.hasNext()) {
                            SoftReference softReference = (SoftReference) ((Map.Entry) it.next()).getValue();
                            if (softReference != null && softReference.get() != null) {
                                ((InterfaceC1520480pYp) softReference.get()).LIZ();
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.web.jsb2.PermissionConfigRepository$3", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            });
        }
    }
}
