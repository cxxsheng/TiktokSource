package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.platform.lynx.LynxBDXBridge;
import com.bytedance.sdk.xbridge.cn.platform.lynx.LynxConvertUtils;
import com.bytedance.sdk.xbridge.cn.protocol.BridgeResultCallback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.tasm.LynxView;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pW5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1518780pW5 {
    public final LynxView LIZ;
    public final LynxBDXBridge LIZIZ;

    public C1518780pW5(LynxView lynxView, LynxBDXBridge lynxBDXBridge) {
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        Intrinsics.checkNotNullParameter(lynxBDXBridge, "lynxBDXBridge");
        this.LIZ = lynxView;
        this.LIZIZ = lynxBDXBridge;
    }

    public final void LIZ(Map<String, ? extends Object> map, C781480UeN highExec, C1518800pW7 airSolutionContext) {
        List<C0CYS> listLIZ;
        Boolean bool;
        List<C0CYS> listLIZ2;
        Intrinsics.checkNotNullParameter(highExec, "highExec");
        Intrinsics.checkNotNullParameter(airSolutionContext, "airSolutionContext");
        C1518810pW8 c1518810pW8 = airSolutionContext.LJ;
        c1518810pW8.getClass();
        Intrinsics.checkNotNullParameter(this, "actionDispatcher");
        List<C0CYS> listLIZIZ = highExec.LIZIZ();
        if (listLIZIZ != null) {
            Iterator<T> it = listLIZIZ.iterator();
            while (it.hasNext()) {
                c1518810pW8.LIZ.LJFF.LIZ(this, (C0CYS) it.next(), map);
            }
        }
        C781450UeK c781450UeKLIZJ = highExec.LIZJ();
        if (c781450UeKLIZJ != null) {
            C1518790pW6 c1518790pW6 = c1518810pW8.LIZ.LJFF;
            List<C0CYS> listLIZ3 = c781450UeKLIZJ.LIZ();
            c1518790pW6.getClass();
            if (listLIZ3 != null) {
                C0CYS c0cys = listLIZ3.get(0);
                if (Intrinsics.areEqual("op", c0cys.LIZ())) {
                    C1252620ian c1252620ian = c1518790pW6.LIZ.LIZLLL;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    String strLIZ = c0cys.LIZ();
                    if (strLIZ != null) {
                        linkedHashMap.put("$t", strLIZ);
                    }
                    String strLIZIZ = c0cys.LIZIZ();
                    if (strLIZIZ != null) {
                        linkedHashMap.put("n", strLIZIZ);
                    }
                    Object objLIZJ = c0cys.LIZJ();
                    if (objLIZJ != null) {
                        linkedHashMap.put("p", objLIZJ);
                    }
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(linkedHashMap));
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject(resMap).toString()");
                    Object objLIZIZ = c1252620ian.LIZIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, map);
                    if ((objLIZIZ instanceof Boolean) && (bool = (Boolean) objLIZIZ) != null && bool.booleanValue()) {
                        C781450UeK c781450UeKLIZLLL = highExec.LIZLLL();
                        if (c781450UeKLIZLLL != null && (listLIZ2 = c781450UeKLIZLLL.LIZ()) != null) {
                            Iterator<T> it2 = listLIZ2.iterator();
                            while (it2.hasNext()) {
                                c1518810pW8.LIZ.LJFF.LIZ(this, (C0CYS) it2.next(), map);
                            }
                            return;
                        }
                        return;
                    }
                }
            }
            C781450UeK c781450UeKLIZ = highExec.LIZ();
            if (c781450UeKLIZ != null && (listLIZ = c781450UeKLIZ.LIZ()) != null) {
                Iterator<T> it3 = listLIZ.iterator();
                while (it3.hasNext()) {
                    c1518810pW8.LIZ.LJFF.LIZ(this, (C0CYS) it3.next(), map);
                }
            }
        }
    }

    public final void LIZIZ(String actionName, Map<String, ? extends Object> realArguments, C1518800pW7 airSolutionContext) {
        C781480UeN c781480UeN;
        C781490UeO c781490UeO;
        JavaOnlyMap javaOnlyMapLJI;
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(realArguments, "realArguments");
        Intrinsics.checkNotNullParameter(airSolutionContext, "airSolutionContext");
        if (actionName.length() == 0) {
            HybridLogger.INSTANCE.e("AirSolution_ActionDispatcher", "jsb action failed, reason: action name is empty", null, null);
            return;
        }
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleLifecycle: annieXLynxView: ");
        sb.append(this.LIZ);
        sb.append(", actionName: ");
        sb.append(actionName);
        sb.append(", realArguments: ");
        sb.append(realArguments);
        hybridLogger.i("AirSolution_ActionDispatcher", StringBuilderCache.release(sb), null, null);
        Map<String, C781490UeO> map = airSolutionContext.LIZ;
        if (map != null && map.containsKey(actionName)) {
            Map<String, C781490UeO> map2 = airSolutionContext.LIZ;
            if (map2 != null && (c781490UeO = map2.get(actionName)) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("handleJSBAction, actionName:");
                sb2.append(actionName);
                sb2.append(", jsb:");
                sb2.append(c781490UeO);
                hybridLogger.i("AirSolution_ActionDispatcher", StringBuilderCache.release(sb2), null, null);
                String strLIZIZ = c781490UeO.LIZIZ();
                if (strLIZIZ != null) {
                    C1252620ian c1252620ian = airSolutionContext.LIZLLL;
                    c1252620ian.getClass();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Map<String, ? extends Object> mapLIZJ = c781490UeO.LIZJ();
                    if (mapLIZJ != null) {
                        javaOnlyMapLJI = c1252620ian.LIZJ(mapLIZJ, realArguments);
                    } else {
                        javaOnlyMapLJI = LynxConvertUtils.LJI(0, linkedHashMap);
                    }
                    LIZJ(actionName, strLIZIZ, javaOnlyMapLJI, realArguments, c781490UeO.LIZ(), airSolutionContext);
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("invalid jsb: ");
                sb3.append(c781490UeO);
                hybridLogger.e("AirSolution_ActionDispatcher", StringBuilderCache.release(sb3), null, null);
                return;
            }
            return;
        }
        Map<String, C781480UeN> map3 = airSolutionContext.LIZIZ;
        if (map3 != null && map3.containsKey(actionName)) {
            Map<String, C781480UeN> map4 = airSolutionContext.LIZIZ;
            if (map4 == null || (c781480UeN = map4.get(actionName)) == null) {
                return;
            }
            LIZ(realArguments, c781480UeN, airSolutionContext);
            return;
        }
        JavaOnlyMap javaOnlyMapFrom = JavaOnlyMap.from(realArguments);
        Intrinsics.checkNotNullExpressionValue(javaOnlyMapFrom, "from(realArguments)");
        LIZJ(actionName, actionName, javaOnlyMapFrom, realArguments, null, airSolutionContext);
    }

    public final void LIZJ(String str, String str2, JavaOnlyMap javaOnlyMap, Map<String, ? extends Object> map, C781480UeN c781480UeN, C1518800pW7 c1518800pW7) {
        String templateUrl;
        LynxView lynxView = this.LIZIZ.LIZJ().getLynxView();
        if (lynxView == null || (templateUrl = lynxView.getTemplateUrl()) == null) {
            templateUrl = "";
        }
        final C1508310pFC c1508310pFC = new C1508310pFC(str2, javaOnlyMap, templateUrl);
        final C1518760pW3 c1518760pW3 = new C1518760pW3(c1518800pW7, c781480UeN, str, this, map, str2);
        this.LIZIZ.handleCallV2(c1508310pFC, new BridgeResultCallback<Object>(c1518760pW3, this) { // from class: X.0pW1
            public final /* synthetic */ C1518760pW3 LIZLLL;
            public final /* synthetic */ C1518780pW5 LJ;

            @Override // com.bytedance.sdk.xbridge.cn.protocol.BridgeResultCallback
            public final JSONObject convertDataToJSONObject() {
                return super.convertDataToJSONObject();
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0031  */
            @Override // com.bytedance.sdk.xbridge.cn.protocol.BridgeResultCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void dispatchPlatformInvoke(java.lang.Object r11) {
                /*
                    Method dump skipped, instructions count: 285
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1518740pW1.dispatchPlatformInvoke(java.lang.Object):void");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this.LIZJ);
                this.LIZLLL = c1518760pW3;
                this.LJ = this;
                Intrinsics.checkNotNull(this.LIZJ, "null cannot be cast to non-null type com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall<kotlin.Any>");
            }
        });
    }
}
