package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.AbstractBridge;
import com.bytedance.ies.web.jsbridge2.BaseMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.ies.web.jsbridge2.Environment;
import com.bytedance.ies.web.jsbridge2.IMethodInvocationListener;
import com.bytedance.ies.web.jsbridge2.Js2JavaCall;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.bytedance.ies.web.jsbridge2.JsBridgeException;
import com.bytedance.ies.web.jsbridge2.PermissionConfig;
import com.bytedance.ies.web.jsbridge2.PermissionGroup;
import com.bytedance.ies.web.jsbridge2.TimeLineEvent;
import com.bytedance.ies.web.jsbridge2.TimeLineEventSummary;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.lang.ref.SoftReference;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pYM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1520190pYM implements InterfaceC1520480pYp {
    public final C1429430nBy LIZ;
    public final C1520200pYN LIZIZ;
    public final Map<String, BaseMethod> LIZJ = new ConcurrentHashMap();
    public final Map<String, BaseStatefulMethod.Provider> LIZLLL = new ConcurrentHashMap();
    public final List<Js2JavaCall> LJ = new ArrayList();
    public final Set<BaseStatefulMethod> LJFF = Collections.newSetFromMap(new ConcurrentHashMap());
    public final Set<IMethodInvocationListener> LJI;
    public final boolean LJII;
    public final AbstractBridge LJIIIIZZ;
    public final Environment LJIIIZ;
    public InterfaceC1520500pYr LJIIJ;

    public final void LJII() {
        Iterator<BaseStatefulMethod> it = this.LJFF.iterator();
        while (it.hasNext()) {
            it.next().terminateActual();
        }
        this.LJFF.clear();
        ((ConcurrentHashMap) this.LIZJ).clear();
        ((ConcurrentHashMap) this.LIZLLL).clear();
        C1520250pYS c1520250pYS = this.LIZIZ.LIZJ;
        if (c1520250pYS != null) {
            ((ConcurrentHashMap) c1520250pYS.LIZLLL).remove(Integer.valueOf(hashCode()));
        }
    }

    @Override // X.InterfaceC1520480pYp
    public final void LIZ() {
        ArrayList arrayList = new ArrayList();
        LinkedList linkedList = new LinkedList(this.LJ);
        ((ArrayList) this.LJ).clear();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            Js2JavaCall js2JavaCall = (Js2JavaCall) it.next();
            this.LJIIIIZZ.LJII(js2JavaCall);
            arrayList.add(js2JavaCall.toString());
        }
        C1519850pXo c1519850pXo = new C1519850pXo();
        c1519850pXo.LIZJ(arrayList, "list");
        c1519850pXo.LIZ("label_pending_call_list", JsBridge2.LJIIIZ);
    }

    public final String LJI() {
        boolean z;
        if (!((ConcurrentHashMap) this.LIZJ).isEmpty() && !((ConcurrentHashMap) this.LIZLLL).isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            AbstractBridge abstractBridge = this.LJIIIIZZ;
            if (abstractBridge != null && abstractBridge.released) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("not_registered_2");
                sb.append("_release_empty");
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("not_registered_2");
            sb2.append("empty");
            return StringBuilderCache.release(sb2);
        }
        AbstractBridge abstractBridge2 = this.LJIIIIZZ;
        if (abstractBridge2 != null && abstractBridge2.released) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("not_registered_2");
            sb3.append("_release");
            return StringBuilderCache.release(sb3);
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("not_registered_2");
        sb4.append("_re");
        return StringBuilderCache.release(sb4);
    }

    public final void LIZJ(Js2JavaCall js2JavaCall) {
        Iterator<IMethodInvocationListener> it = this.LJI.iterator();
        while (it.hasNext()) {
            try {
                it.next().onRejected(js2JavaCall, 1, (Object) null);
            } catch (AbstractMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.web.jsb2.CallHandler", "callbackRejected", "java/lang/AbstractMethodError", ProfileManager.VERSION);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.web.jsb2.CallHandler", "callbackRejected", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public final Object LJ(String str, BaseMethod baseMethod) {
        C1429430nBy c1429430nBy = this.LIZ;
        Type genericSuperclass = baseMethod.getClass().getGenericSuperclass();
        if (genericSuperclass != null) {
            Type type = ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0];
            c1429430nBy.getClass();
            C1429430nBy.LIZ(str);
            if (type.equals(JSONObject.class) || ((type instanceof Class) && JSONObject.class.isAssignableFrom((Class) type))) {
                return new JSONObject(str);
            }
            return c1429430nBy.LIZ.fromRawData(str, type);
        }
        throw new IllegalStateException("Method is not parameterized?!");
    }

    public final C1520020pY5 LJFF(final Js2JavaCall js2JavaCall, CallContext callContext) throws JsBridgeException {
        String str;
        String str2;
        InterfaceC1520500pYr interfaceC1520500pYr = this.LJIIJ;
        if (interfaceC1520500pYr != null) {
            interfaceC1520500pYr.LIZ();
            this.LJIIJ = null;
        }
        BaseMethod baseMethod = (BaseMethod) ((ConcurrentHashMap) this.LIZJ).get(js2JavaCall.methodName);
        try {
            String str3 = callContext.url;
            if (TextUtils.isEmpty(str3) || "about:blank".equals(str3)) {
                String strLJI = this.LJIIIIZZ.LJI();
                if (!TextUtils.isEmpty(strLJI)) {
                    callContext.url = strLJI;
                    C1519850pXo c1519850pXo = new C1519850pXo();
                    c1519850pXo.LIZJ(strLJI, "url");
                    c1519850pXo.LIZ("label_call_new_url", js2JavaCall.LIZLLL);
                }
            }
            if (baseMethod != null) {
                PermissionGroup permissionGroupLIZLLL = LIZLLL(callContext, baseMethod, js2JavaCall.LIZLLL);
                callContext.permissionGroup = permissionGroupLIZLLL;
                if (permissionGroupLIZLLL == null) {
                    if (!TextUtils.isEmpty(callContext.url) && !"about:blank".equals(callContext.url)) {
                        str2 = "permission_empty_1";
                    } else {
                        str2 = "about_blank_1";
                    }
                    C1519850pXo c1519850pXo2 = new C1519850pXo();
                    c1519850pXo2.LIZJ("permission_empty_1", MiPushCommandMessage.KEY_REASON);
                    c1519850pXo2.LIZ("label_call_handler_reject", js2JavaCall.LIZLLL);
                    LIZIZ(1, callContext.url, js2JavaCall.methodName, str2, js2JavaCall.LIZLLL);
                    LIZJ(js2JavaCall);
                    throw new JsBridgeException(-1, "Permission denied");
                }
                new C1519850pXo().LIZ(TimeLineEvent.Constants.LABEL_PRE_HANDLE_ORIGIN_URL, js2JavaCall.LIZLLL);
                if (baseMethod instanceof BaseStatelessMethod) {
                    C1520300pYX c1520300pYX = JsBridge2.LJI;
                    if (c1520300pYX.LIZ() != null) {
                        c1520300pYX.LIZ().LIZJ(js2JavaCall, callContext);
                    }
                    BaseStatelessMethod baseStatelessMethod = (BaseStatelessMethod) baseMethod;
                    Object objInvoke = baseStatelessMethod.invoke(LJ(js2JavaCall.params, baseStatelessMethod), callContext);
                    JSONObject jSONObjectLIZJ = C1429420nBx.LIZJ(objInvoke);
                    if (jSONObjectLIZJ != null) {
                        return new C1520020pY5(jSONObjectLIZJ);
                    }
                    return new C1520020pY5(true, C1429420nBx.LIZIZ(this.LIZ, objInvoke));
                }
                if (baseMethod instanceof AbstractC1520010pY4) {
                    C1520300pYX c1520300pYX2 = JsBridge2.LJI;
                    if (c1520300pYX2.LIZ() != null) {
                        c1520300pYX2.LIZ().LIZIZ(js2JavaCall, (AbstractC1520010pY4) baseMethod, callContext);
                    }
                    ((AbstractC1520010pY4) baseMethod).LJIIIIZZ(js2JavaCall, new C1520000pY3(js2JavaCall.methodName, permissionGroupLIZLLL, new C1520040pY7(this, js2JavaCall)));
                    return new C1520020pY5(false, "");
                }
            }
            BaseStatefulMethod.Provider provider = (BaseStatefulMethod.Provider) ((ConcurrentHashMap) this.LIZLLL).get(js2JavaCall.methodName);
            if (provider != null) {
                final BaseStatefulMethod baseStatefulMethodProvideMethod = provider.provideMethod();
                baseStatefulMethodProvideMethod.setName(js2JavaCall.methodName);
                PermissionGroup permissionGroupLIZLLL2 = LIZLLL(callContext, baseStatefulMethodProvideMethod, js2JavaCall.LIZLLL);
                callContext.permissionGroup = permissionGroupLIZLLL2;
                if (permissionGroupLIZLLL2 == null) {
                    if (!TextUtils.isEmpty(callContext.url) && !"about:blank".equals(callContext.url)) {
                        str = "permission_empty_2";
                    } else {
                        str = "about_blank_2";
                    }
                    C1519850pXo c1519850pXo3 = new C1519850pXo();
                    c1519850pXo3.LIZJ("permission_empty_2", MiPushCommandMessage.KEY_REASON);
                    c1519850pXo3.LIZ("label_call_handler_reject", js2JavaCall.LIZLLL);
                    LIZIZ(1, callContext.url, js2JavaCall.methodName, str, js2JavaCall.LIZLLL);
                    LIZJ(js2JavaCall);
                    baseStatefulMethodProvideMethod.onDestroy();
                    throw new JsBridgeException(-1, "Permission denied");
                }
                new C1519850pXo().LIZ(TimeLineEvent.Constants.LABEL_PRE_HANDLE_ORIGIN_URL, js2JavaCall.LIZLLL);
                C1520300pYX c1520300pYX3 = JsBridge2.LJI;
                if (c1520300pYX3.LIZ() != null) {
                    c1520300pYX3.LIZ().LIZ(js2JavaCall, callContext);
                }
                this.LJFF.add(baseStatefulMethodProvideMethod);
                baseStatefulMethodProvideMethod.invokeActual(LJ(js2JavaCall.params, baseStatefulMethodProvideMethod), callContext, new BaseStatefulMethod.Callback() { // from class: X.0pY2
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Callback
                    public final void onFailed(Throwable th) {
                        AbstractBridge abstractBridge = this.LIZJ.LJIIIIZZ;
                        if (abstractBridge == null) {
                            return;
                        }
                        abstractBridge.LIZLLL(C1429420nBx.LIZ(th), js2JavaCall);
                        this.LIZJ.LJFF.remove(baseStatefulMethodProvideMethod);
                    }

                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Callback
                    public final void onRawResult(JSONObject jSONObject) throws JSONException {
                        AbstractBridge abstractBridge = this.LIZJ.LJIIIIZZ;
                        if (abstractBridge == null) {
                            return;
                        }
                        abstractBridge.LJ(jSONObject, js2JavaCall);
                        this.LIZJ.LJFF.remove(baseStatefulMethodProvideMethod);
                    }

                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Callback
                    public final void onSucceed(Object obj) throws JSONException {
                        if (this.LIZJ.LJIIIIZZ == null) {
                            return;
                        }
                        JSONObject jSONObjectLIZJ2 = C1429420nBx.LIZJ(obj);
                        if (jSONObjectLIZJ2 != null) {
                            this.LIZJ.LJIIIIZZ.LJ(jSONObjectLIZJ2, js2JavaCall);
                        } else {
                            C1520190pYM c1520190pYM = this.LIZJ;
                            c1520190pYM.LJIIIIZZ.LIZLLL(C1429420nBx.LIZIZ(c1520190pYM.LIZ, obj), js2JavaCall);
                        }
                        this.LIZJ.LJFF.remove(baseStatefulMethodProvideMethod);
                    }
                });
                return new C1520020pY5(false, "");
            }
            C1519850pXo c1519850pXo4 = new C1519850pXo();
            c1519850pXo4.LIZJ(LJI(), MiPushCommandMessage.KEY_REASON);
            c1519850pXo4.LIZ("label_call_handler_reject", js2JavaCall.LIZLLL);
            LIZIZ(2, callContext.url, js2JavaCall.methodName, LJI(), js2JavaCall.LIZLLL);
            return null;
        } catch (PermissionConfig.IllegalRemoteConfigException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.jsb2.CallHandler", "handleJsCallJava", "com/bytedance/ies/web/jsbridge2/PermissionConfig$IllegalRemoteConfigException", ProfileManager.VERSION);
            C1519850pXo c1519850pXo5 = new C1519850pXo();
            c1519850pXo5.LIZJ(e.getClass().getSimpleName(), "exception_name");
            c1519850pXo5.LIZJ(e.getMessage(), "exception_message");
            c1519850pXo5.LIZ("label_call_pending", js2JavaCall.LIZLLL);
            ((ArrayList) this.LJ).add(js2JavaCall);
            return new C1520020pY5(false, "");
        }
    }

    public C1520190pYM(Environment environment, AbstractBridge abstractBridge, PermissionConfig permissionConfig) {
        boolean z;
        this.LJIIIIZZ = abstractBridge;
        this.LJIIIZ = environment;
        this.LIZ = environment.LJ;
        C1520200pYN c1520200pYN = new C1520200pYN(permissionConfig, environment.LJIIL, environment.LJIILIIL, environment.LJJ);
        this.LIZIZ = c1520200pYN;
        C1520250pYS c1520250pYS = c1520200pYN.LIZJ;
        if (c1520250pYS != null) {
            ((ConcurrentHashMap) c1520250pYS.LIZLLL).put(Integer.valueOf(hashCode()), new SoftReference(this));
        }
        c1520200pYN.LJFF = environment.LJIILLIIL;
        c1520200pYN.LJI = environment.LJIIZILJ;
        this.LJI = environment.LJIIIZ;
        this.LJII = environment.LJIIIIZZ;
        this.LJIIJ = environment.LJIJJLI;
        C1519850pXo c1519850pXo = new C1519850pXo();
        if (permissionConfig != null) {
            z = true;
        } else {
            z = false;
        }
        c1519850pXo.LIZJ(Boolean.valueOf(z), "config");
        c1519850pXo.LIZ("label_create_call_handler", environment.LJIJ);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x022f A[Catch: all -> 0x025c, TryCatch #3 {, blocks: (B:10:0x001a, B:12:0x0056, B:14:0x005a, B:17:0x0065, B:29:0x0086, B:28:0x0083, B:26:0x007f, B:27:0x0082, B:30:0x0095, B:32:0x0099, B:33:0x00a0, B:35:0x00a8, B:37:0x00b4, B:41:0x00c2, B:43:0x00d9, B:44:0x00df, B:47:0x00f4, B:49:0x0107, B:50:0x0109, B:52:0x010d, B:55:0x0118, B:57:0x0121, B:58:0x0127, B:60:0x012d, B:62:0x013d, B:64:0x0153, B:66:0x0157, B:67:0x0160, B:70:0x0183, B:71:0x01a0, B:73:0x01a4, B:75:0x01aa, B:78:0x01bf, B:81:0x01da, B:83:0x01de, B:84:0x01e7, B:79:0x01d1, B:88:0x01ed, B:91:0x01f5, B:93:0x01f9, B:100:0x022f, B:101:0x0231, B:105:0x0238, B:106:0x0241, B:109:0x024c, B:110:0x0255, B:95:0x0214, B:97:0x0223, B:98:0x022c, B:15:0x005f, B:21:0x006e), top: B:123:0x001a, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0099 A[Catch: all -> 0x025c, TryCatch #3 {, blocks: (B:10:0x001a, B:12:0x0056, B:14:0x005a, B:17:0x0065, B:29:0x0086, B:28:0x0083, B:26:0x007f, B:27:0x0082, B:30:0x0095, B:32:0x0099, B:33:0x00a0, B:35:0x00a8, B:37:0x00b4, B:41:0x00c2, B:43:0x00d9, B:44:0x00df, B:47:0x00f4, B:49:0x0107, B:50:0x0109, B:52:0x010d, B:55:0x0118, B:57:0x0121, B:58:0x0127, B:60:0x012d, B:62:0x013d, B:64:0x0153, B:66:0x0157, B:67:0x0160, B:70:0x0183, B:71:0x01a0, B:73:0x01a4, B:75:0x01aa, B:78:0x01bf, B:81:0x01da, B:83:0x01de, B:84:0x01e7, B:79:0x01d1, B:88:0x01ed, B:91:0x01f5, B:93:0x01f9, B:100:0x022f, B:101:0x0231, B:105:0x0238, B:106:0x0241, B:109:0x024c, B:110:0x0255, B:95:0x0214, B:97:0x0223, B:98:0x022c, B:15:0x005f, B:21:0x006e), top: B:123:0x001a, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d9 A[Catch: all -> 0x025c, TryCatch #3 {, blocks: (B:10:0x001a, B:12:0x0056, B:14:0x005a, B:17:0x0065, B:29:0x0086, B:28:0x0083, B:26:0x007f, B:27:0x0082, B:30:0x0095, B:32:0x0099, B:33:0x00a0, B:35:0x00a8, B:37:0x00b4, B:41:0x00c2, B:43:0x00d9, B:44:0x00df, B:47:0x00f4, B:49:0x0107, B:50:0x0109, B:52:0x010d, B:55:0x0118, B:57:0x0121, B:58:0x0127, B:60:0x012d, B:62:0x013d, B:64:0x0153, B:66:0x0157, B:67:0x0160, B:70:0x0183, B:71:0x01a0, B:73:0x01a4, B:75:0x01aa, B:78:0x01bf, B:81:0x01da, B:83:0x01de, B:84:0x01e7, B:79:0x01d1, B:88:0x01ed, B:91:0x01f5, B:93:0x01f9, B:100:0x022f, B:101:0x0231, B:105:0x0238, B:106:0x0241, B:109:0x024c, B:110:0x0255, B:95:0x0214, B:97:0x0223, B:98:0x022c, B:15:0x005f, B:21:0x006e), top: B:123:0x001a, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f4 A[Catch: all -> 0x025c, TryCatch #3 {, blocks: (B:10:0x001a, B:12:0x0056, B:14:0x005a, B:17:0x0065, B:29:0x0086, B:28:0x0083, B:26:0x007f, B:27:0x0082, B:30:0x0095, B:32:0x0099, B:33:0x00a0, B:35:0x00a8, B:37:0x00b4, B:41:0x00c2, B:43:0x00d9, B:44:0x00df, B:47:0x00f4, B:49:0x0107, B:50:0x0109, B:52:0x010d, B:55:0x0118, B:57:0x0121, B:58:0x0127, B:60:0x012d, B:62:0x013d, B:64:0x0153, B:66:0x0157, B:67:0x0160, B:70:0x0183, B:71:0x01a0, B:73:0x01a4, B:75:0x01aa, B:78:0x01bf, B:81:0x01da, B:83:0x01de, B:84:0x01e7, B:79:0x01d1, B:88:0x01ed, B:91:0x01f5, B:93:0x01f9, B:100:0x022f, B:101:0x0231, B:105:0x0238, B:106:0x0241, B:109:0x024c, B:110:0x0255, B:95:0x0214, B:97:0x0223, B:98:0x022c, B:15:0x005f, B:21:0x006e), top: B:123:0x001a, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0118 A[Catch: all -> 0x025c, TRY_ENTER, TryCatch #3 {, blocks: (B:10:0x001a, B:12:0x0056, B:14:0x005a, B:17:0x0065, B:29:0x0086, B:28:0x0083, B:26:0x007f, B:27:0x0082, B:30:0x0095, B:32:0x0099, B:33:0x00a0, B:35:0x00a8, B:37:0x00b4, B:41:0x00c2, B:43:0x00d9, B:44:0x00df, B:47:0x00f4, B:49:0x0107, B:50:0x0109, B:52:0x010d, B:55:0x0118, B:57:0x0121, B:58:0x0127, B:60:0x012d, B:62:0x013d, B:64:0x0153, B:66:0x0157, B:67:0x0160, B:70:0x0183, B:71:0x01a0, B:73:0x01a4, B:75:0x01aa, B:78:0x01bf, B:81:0x01da, B:83:0x01de, B:84:0x01e7, B:79:0x01d1, B:88:0x01ed, B:91:0x01f5, B:93:0x01f9, B:100:0x022f, B:101:0x0231, B:105:0x0238, B:106:0x0241, B:109:0x024c, B:110:0x0255, B:95:0x0214, B:97:0x0223, B:98:0x022c, B:15:0x005f, B:21:0x006e), top: B:123:0x001a, inners: #1, #2 }] */
    /* JADX WARN: Type inference failed for: r0v66, types: [X.02Gh] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.ies.web.jsbridge2.PermissionGroup LIZLLL(com.bytedance.ies.web.jsbridge2.CallContext r16, com.bytedance.ies.web.jsbridge2.BaseMethod r17, java.util.List<com.bytedance.ies.web.jsbridge2.TimeLineEvent> r18) {
        /*
            Method dump skipped, instructions count: 674
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1520190pYM.LIZLLL(com.bytedance.ies.web.jsbridge2.CallContext, com.bytedance.ies.web.jsbridge2.BaseMethod, java.util.List):com.bytedance.ies.web.jsbridge2.PermissionGroup");
    }

    public final void LIZIZ(int i, String str, String str2, String str3, List list) {
        Iterator<IMethodInvocationListener> it = this.LJI.iterator();
        while (it.hasNext()) {
            it.next().onRejected(str, str2, i, str3, new TimeLineEventSummary(JsBridge2.LJIIIZ, this.LJIIIIZZ.LJIIJ, list));
        }
    }
}
