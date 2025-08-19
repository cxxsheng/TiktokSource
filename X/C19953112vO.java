package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* renamed from: X.12vO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19953112vO {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(SmartOutputData smartOutputData, InterfaceC1095640eVb interfaceC1095640eVb) {
        if (smartOutputData == null) {
            interfaceC1095640eVb.LIZ(null);
        } else {
            interfaceC1095640eVb.LIZ(C01ZQ.LIZIZ(C199875132g.LJIIL(smartOutputData, null, null)));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void LIZIZ(C19948512ue params, final InterfaceC1095640eVb callback) {
        Map<? extends String, ? extends Object> map;
        long jLongValue;
        Number number;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strLJIIIZ = params.LJIIIZ("serviceName");
        String strLJIIIZ2 = params.LJIIIZ("method");
        Object objLIZIZ = params.LIZIZ("params");
        Object obj = null;
        if (objLIZIZ instanceof Map) {
            map = (Map) objLIZIZ;
        } else {
            map = null;
        }
        if (strLJIIIZ != null && strLJIIIZ2 != null) {
            SmartService service = SmartServiceManager.Companion.instance().getService(strLJIIIZ);
            if (service != null) {
                switch (strLJIIIZ2.hashCode()) {
                    case -1298848381:
                        if (strLJIIIZ2.equals("enable")) {
                            HashMap map2 = new HashMap();
                            map2.put("enable", Boolean.valueOf(service.enable()));
                            callback.LIZ(map2);
                            return;
                        }
                        break;
                    case 3237136:
                        if (strLJIIIZ2.equals("init")) {
                            Map<String, ? extends Object> map3 = new HashMap<>();
                            if (service instanceof C19968312xq) {
                                ((C19968312xq) service).LJIILLIIL();
                            } else {
                                service.enable();
                            }
                            callback.LIZ(map3);
                            return;
                        }
                        break;
                    case 788412081:
                        if (strLJIIIZ2.equals("runAsync")) {
                            SmartInputData smartInputData = new SmartInputData(0, 1, null);
                            if (map != null) {
                                obj = map.get("delay");
                            }
                            if ((obj instanceof Number) && (number = (Number) obj) != null) {
                                jLongValue = number.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            if (map != null) {
                                smartInputData.importantMap().putAll(map);
                            }
                            service.LJIIJJI(jLongValue, smartInputData, new SmartService.Callback() { // from class: X.12vP
                                @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                                public final void onSmartResult(SmartOutputData smartOutputData) {
                                    C19953112vO.LIZ(smartOutputData, callback);
                                }
                            });
                            return;
                        }
                        break;
                    case 1549994950:
                        if (strLJIIIZ2.equals("runSync")) {
                            SmartInputData smartInputData2 = new SmartInputData(0, 1, null);
                            if (map != null) {
                                smartInputData2.importantMap().putAll(map);
                            }
                            LIZ(service.runSync(smartInputData2), callback);
                            return;
                        }
                        break;
                    case 1897299539:
                        if (strLJIIIZ2.equals("lastResult")) {
                            LIZ(service.LJII(), callback);
                            return;
                        }
                        break;
                }
                callback.LIZ(null);
                return;
            }
            callback.LIZ(null);
            return;
        }
        callback.LIZ(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZJ(C19948512ue params, InterfaceC1095640eVb callback) {
        final List<String> list;
        final JSONObject jSONObject;
        Object objLJFF;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final String strLJIIIZ = params.LJIIIZ("group");
        final String strLJIIIZ2 = params.LJIIIZ("featureName");
        Object objLIZIZ = params.LIZIZ("featureList");
        T tLJFF = 0;
        if (objLIZIZ instanceof List) {
            list = (List) objLIZIZ;
        } else {
            list = null;
        }
        Object objWrap = JSONObject.wrap(params.LIZIZ("params"));
        if (objWrap instanceof JSONObject) {
            jSONObject = (JSONObject) objWrap;
        } else {
            jSONObject = null;
        }
        long jOptLong = 500;
        if (jSONObject != null) {
            jOptLong = jSONObject.optLong("timeoutMs", 500L);
        }
        if (strLJIIIZ != null) {
            if (list != null) {
                final HashMap map = new HashMap();
                if (jOptLong <= 0) {
                    for (String str : list) {
                        C19948612uf c19948612ufLJIIL = C595102Dq.LIZ().LJIIL(strLJIIIZ);
                        if (c19948612ufLJIIL != null && (objLJFF = c19948612ufLJIIL.LJFF(str, jSONObject)) != null) {
                            map.put(str, objLJFF);
                        }
                    }
                } else {
                    C20011913Bq.LIZJ(new Runnable() { // from class: X.02Ax
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Object objLJFF2;
                            for (String str2 : list) {
                                C19948612uf c19948612ufLJIIL2 = C595102Dq.LIZ().LJIIL(strLJIIIZ);
                                if (c19948612ufLJIIL2 != null && (objLJFF2 = c19948612ufLJIIL2.LJFF(str2, jSONObject)) != null) {
                                    map.put(str2, objLJFF2);
                                }
                            }
                        }
                    }, jOptLong);
                }
                callback.LIZ(map);
                return;
            }
            if (strLJIIIZ2 != null) {
                HashMap map2 = new HashMap();
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                if (jOptLong <= 0) {
                    C19948612uf c19948612ufLJIIL2 = C595102Dq.LIZ().LJIIL(strLJIIIZ);
                    if (c19948612ufLJIIL2 != null) {
                        tLJFF = c19948612ufLJIIL2.LJFF(strLJIIIZ2, jSONObject);
                    }
                    objectRef.element = tLJFF;
                } else {
                    C20011913Bq.LIZJ(new Runnable() { // from class: X.02Ay
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.lang.Runnable
                        public final void run() {
                            T tLJFF2;
                            Ref.ObjectRef<Object> objectRef2 = objectRef;
                            C19948612uf c19948612ufLJIIL3 = C595102Dq.LIZ().LJIIL(strLJIIIZ);
                            if (c19948612ufLJIIL3 != null) {
                                tLJFF2 = c19948612ufLJIIL3.LJFF(strLJIIIZ2, jSONObject);
                            } else {
                                tLJFF2 = 0;
                            }
                            objectRef2.element = tLJFF2;
                        }
                    }, jOptLong);
                }
                T t2 = objectRef.element;
                if (t2 != 0) {
                    map2.put("value", t2);
                }
                callback.LIZ(map2);
                return;
            }
        }
        callback.LIZ(null);
    }
}
