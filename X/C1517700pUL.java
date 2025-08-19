package X;

import O.O;
import android.util.Log;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bridge.BridgeManager;
import com.bytedance.sdk.bridge.BridgeMethodInfo;
import com.bytedance.sdk.bridge.BridgeParamInfo;
import com.bytedance.sdk.bridge.Logger;
import com.bytedance.sdk.bridge.api.BridgeService;
import com.bytedance.sdk.bridge.js.spec.JsBridgeContext;
import com.bytedance.sdk.bridge.model.BridgeResult;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0pUL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1517700pUL {
    public static final ConcurrentHashMap<String, CopyOnWriteArrayList<C1517730pUO>> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, BridgeMethodInfo> LIZIZ = new ConcurrentHashMap<>();
    public static final CopyOnWriteArrayList<C1517740pUP> LIZJ = new CopyOnWriteArrayList<>();
    public static final BridgeService LIZLLL = (BridgeService) ServiceManager.getService(BridgeService.class);
    public static volatile boolean LJ = true;
    public static final HashMap<String, Class<?>> LJFF = new HashMap<>();

    public static void LIZLLL() {
        if (LJ) {
            LJ = false;
            BridgeService bridgeService = (BridgeService) ServiceManager.getService(BridgeService.class);
            if (bridgeService != null) {
                bridgeService.initBridgeSDK();
            }
        }
    }

    public static C1517730pUO LIZIZ(List list, Lifecycle lifecycle) {
        if (lifecycle == null && list != null && (!list.isEmpty())) {
            Boolean boolIsCompatiblePreLoadWebview = BridgeManager.INSTANCE.getBridgeConfig().isCompatiblePreLoadWebview();
            Intrinsics.checkExpressionValueIsNotNull(boolIsCompatiblePreLoadWebview, "BridgeManager.bridgeConf…sCompatiblePreLoadWebview");
            if (boolIsCompatiblePreLoadWebview.booleanValue()) {
                int size = list.size();
                do {
                    size--;
                    if (size >= 0) {
                    }
                } while (!((C1517730pUO) list.get(size)).LIZJ);
                return (C1517730pUO) list.get(size);
            }
            return (C1517730pUO) CollectionsKt___CollectionsKt.last(list);
        }
        C1517730pUO c1517730pUO = null;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C1517730pUO c1517730pUO2 = (C1517730pUO) it.next();
                if (Intrinsics.areEqual(c1517730pUO2.LIZLLL, lifecycle)) {
                    return c1517730pUO2;
                }
                if (c1517730pUO2.LIZLLL == null) {
                    c1517730pUO = c1517730pUO2;
                }
            }
        }
        return c1517730pUO;
    }

    public static BridgeResult LIZ(JSONObject jSONObject, BridgeParamInfo[] bridgeParamInfoArr) {
        boolean z;
        String[] strArr;
        ArrayList arrayList = new ArrayList();
        if (bridgeParamInfoArr.length == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Object[] array = arrayList.toArray(new String[0]);
            if (array != null) {
                strArr = (String[]) array;
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
            }
        } else {
            for (BridgeParamInfo bridgeParamInfo : bridgeParamInfoArr) {
                if (bridgeParamInfo.isRequired()) {
                    if (jSONObject == null) {
                        Intrinsics.throwNpe();
                    }
                    if (jSONObject.opt(bridgeParamInfo.getParamName()) == null) {
                        String paramName = bridgeParamInfo.getParamName();
                        Intrinsics.checkExpressionValueIsNotNull(paramName, "it.paramName");
                        arrayList.add(paramName);
                    }
                }
            }
            Object[] array2 = arrayList.toArray(new String[0]);
            if (array2 != null) {
                strArr = (String[]) array2;
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
            }
        }
        if (strArr.length == 0) {
            return null;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        for (String str : strArr) {
            jSONArray.put(str);
        }
        jSONObject2.put("params", jSONArray);
        Logger.INSTANCE.d("BridgeRegistry", "params is error");
        return BridgeResult.Companion.createParamsErrorResult("params error", jSONObject2);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x010b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1517730pUO LIZJ(androidx.lifecycle.Lifecycle r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 702
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1517700pUL.LIZJ(androidx.lifecycle.Lifecycle, java.lang.String):X.0pUO");
    }

    public static BridgeResult LJFF(C1517730pUO c1517730pUO, JSONObject jSONObject, JsBridgeContext jsBridgeContext) {
        try {
            Object[] objArrLJ = LJ(c1517730pUO.LIZIZ, jSONObject, jsBridgeContext);
            BridgeResult bridgeResult = (BridgeResult) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(c1517730pUO.LIZIZ.getMethod(), c1517730pUO.LIZ, Arrays.copyOf(objArrLJ, objArrLJ.length));
            Logger.INSTANCE.d("BridgeRegistry", O.C("Bridge method [", c1517730pUO.LIZIZ.getBridgeMethodName(), "] run successfully."));
            return bridgeResult;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.br.BridgeRegistry", "runBridgeMethod", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            String stackTraceString = Log.getStackTraceString(e);
            BridgeService bridgeService = LIZLLL;
            if (bridgeService != null) {
                bridgeService.reportErrorInfo("BridgeRegistry", O.C("runBridgeMethod = ", stackTraceString));
                return null;
            }
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object[] LJ(com.bytedance.sdk.bridge.BridgeMethodInfo r11, org.json.JSONObject r12, com.bytedance.sdk.bridge.js.spec.JsBridgeContext r13) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 443
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1517700pUL.LJ(com.bytedance.sdk.bridge.BridgeMethodInfo, org.json.JSONObject, com.bytedance.sdk.bridge.js.spec.JsBridgeContext):java.lang.Object[]");
    }
}
