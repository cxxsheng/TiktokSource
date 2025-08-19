package com.bytedance.android.ecom.bcm.track.bridge.method;

import android.view.View;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.btm.bridge.HybridContainerContextManager;
import com.bytedance.android.btm.bridge.method.MethodCallback;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class GetBcmChainAndCartTrack extends XCoreBridgeMethod implements StatefulMethod {
    public final String a = "getBcmChainAndCartTrack";
    public final XBridgeMethod.Access b = XBridgeMethod.Access.PROTECT;

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
    public final XBridgeMethod.Access getAccess() {
        return this.b;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v4, types: [org.json.JSONObject] */
    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap xReadableMap, XBridgeMethod.Callback callback, XBridgePlatformType xBridgePlatformType) {
        View viewObtainView;
        JSONObject jSONObject;
        Object obj;
        ALogger aLogger = ALogger.INSTANCE;
        Map<String, ? extends Object> objectMap = null;
        aLogger.btmApi("FE_getBcmChainAndCartTrack", false, new ALambdaS862S0100000_31(xReadableMap, 60));
        ?? string = xReadableMap.getString("cart_track");
        String string2 = xReadableMap.getString("btm");
        XReadableMap map = xReadableMap.getMap("bcm");
        if (map != null) {
            objectMap = XCollectionsKt.toObjectMap(map);
        }
        XContextProviderFactory contextProviderFactory = getContextProviderFactory();
        if (contextProviderFactory != null && (viewObtainView = HybridContainerContextManager.INSTANCE.obtainView(contextProviderFactory)) != null) {
            BtmModel btmModel = new BtmModel();
            btmModel.setBtm(string2);
            btmModel.setBcm(BcmParams.Companion.fromMap(objectMap));
            PageFinder pageFinderVia = PageFinder.via(viewObtainView);
            Intrinsics.checkExpressionValueIsNotNull(pageFinderVia, "PageFinder.via(view)");
            btmModel.setPageFinder(pageFinderVia);
            try {
                try {
                    jSONObject = new JSONObject((String) string);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.eco.bc.tr.br.met.get13", "h", "java/lang/Exception", ProfileManager.VERSION);
                    jSONObject = new JSONObject();
                }
                string = EcomBcmTracker.appendEntranceInfoWhenCartAdd(btmModel, jSONObject);
                obj = string;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.eco.bc.tr.br.met.get13", "h", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.INSTANCE.btmApi("FE_getBcmChainAndCartTrack", false, new ALambdaS850S0100000_19(e2, 17));
                obj = string;
            }
            String bcmChainWhenCartAdd = EcomBcmTracker.getBcmChainWhenCartAdd(btmModel);
            MethodCallback methodCallback = MethodCallback.INSTANCE;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("cart_track", String.valueOf(obj));
            if (bcmChainWhenCartAdd == null) {
                bcmChainWhenCartAdd = "";
            }
            linkedHashMap.put("bcm_chain", bcmChainWhenCartAdd);
            methodCallback.onSuccess(this, callback, linkedHashMap);
            return;
        }
        aLogger.btmApi("FE_getBcmChainAndCartTrack", false, AFLambdaS329S0000000_31.get$arr$(65));
        MethodCallback methodCallback2 = MethodCallback.INSTANCE;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("cart_track", string);
        methodCallback2.onSuccess(this, callback, linkedHashMap2);
    }
}
