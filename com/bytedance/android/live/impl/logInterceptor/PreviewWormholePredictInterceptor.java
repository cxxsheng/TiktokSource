package com.bytedance.android.live.impl.logInterceptor;

import X.C08EE;
import X.C1486130ofQ;
import X.C1606010rmm;
import X.C908550Zdq;
import X.InterfaceC595302Ds;
import X.InterfaceC912590ZkM;
import X.InterfaceC912780Zkf;
import com.bytedance.android.live.commonui.LIVE_AI_PREVIEW_WORMHOLE_CONFIG;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.impl.service.FeatureManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdkapi.api.IUtilsCommonService;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS198S1100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class PreviewWormholePredictInterceptor implements InterfaceC912780Zkf, InterfaceC595302Ds {
    public static final PreviewWormholePredictInterceptor a;
    public static final C908550Zdq b;
    public static volatile Long c;

    static {
        C1486130ofQ c1486130ofQ;
        IHostAction iHostActionAction;
        PreviewWormholePredictInterceptor previewWormholePredictInterceptor = new PreviewWormholePredictInterceptor();
        a = previewWormholePredictInterceptor;
        C908550Zdq value = LIVE_AI_PREVIEW_WORMHOLE_CONFIG.INSTANCE.getValue();
        b = value;
        FeatureManager.LIZ.LJIILLIIL(previewWormholePredictInterceptor, value.LJI);
        ArrayList<String> arrayList = value.LJI;
        if (arrayList != null && (c1486130ofQ = C1606010rmm.LIZIZ) != null && (iHostActionAction = c1486130ofQ.action()) != null) {
            HashSet hashSet = new HashSet();
            hashSet.addAll(arrayList);
            iHostActionAction.addAppLogLiveListener(previewWormholePredictInterceptor, hashSet);
        }
    }

    public static boolean LIZIZ(String str) {
        long jLongValue;
        C908550Zdq c908550Zdq = b;
        ArrayList<String> arrayList = c908550Zdq.LJI;
        if (arrayList != null && arrayList.contains(str) && ((Boolean) FeatureManager.LIZ.getFeature("live_enter_preview_pre_room", Boolean.FALSE)).booleanValue()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l = c;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            if (jCurrentTimeMillis - jLongValue >= c908550Zdq.LJIIJ()) {
                return true;
            }
            boolean z = C08EE.LIZ;
            C08EE.LIZ("LAI-WormholePreview", AFLambdaS320S0000000_22.get$arr$(332));
        }
        return false;
    }

    @Override // X.InterfaceC912780Zkf
    public final void LIZJ(Object obj, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (LIZIZ(name)) {
            LJ(obj, name);
        }
    }

    @Override // X.InterfaceC595302Ds
    public final void LIZ(String str, JSONObject jSONObject) {
        IUtilsCommonService iUtilsCommonService;
        if (str != null && (iUtilsCommonService = (IUtilsCommonService) ServiceManager.getService(IUtilsCommonService.class)) != null) {
            iUtilsCommonService.runOnUIThread(new ALambdaS198S1100000_22(str, jSONObject, 1));
        }
    }

    public final void LIZLLL(String str, Map map) {
        IUtilsCommonService iUtilsCommonService;
        if (str != null && LIZIZ(str) && (iUtilsCommonService = (IUtilsCommonService) ServiceManager.getService(IUtilsCommonService.class)) != null) {
            iUtilsCommonService.runOnUIThread(new ALambdaS198S1100000_22(str, (String) map, (Map<String, Object>) 2));
        }
    }

    public final synchronized void LJ(Object obj, String str) {
        InterfaceC912590ZkM featureManager;
        if (LIZIZ(str)) {
            c = Long.valueOf(System.currentTimeMillis());
            boolean z = C08EE.LIZ;
            C08EE.LIZ("LAI-WormholePreview", new ALambdaS105S1000000_7(str, 50));
            IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
            if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("event_name", str).putOpt("event_params", obj);
                featureManager.LJIILL("event_trigger_preview_wormhole_predict", jSONObject, FeatureType.DYNAMIC_MONITOR);
            }
        }
    }
}
