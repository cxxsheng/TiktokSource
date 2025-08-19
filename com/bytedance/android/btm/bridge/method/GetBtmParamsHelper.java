package com.bytedance.android.btm.bridge.method;

import android.view.View;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.btm.bridge.HybridContainerContextManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS504S0200000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes26.dex */
public final class GetBtmParamsHelper {
    public static final GetBtmParamsHelper INSTANCE = new GetBtmParamsHelper();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.String] */
    public final void handle(XCoreBridgeMethod xCoreBridgeMethod, XReadableMap xReadableMap, XBridgeMethod.Callback callback, XBridgePlatformType xBridgePlatformType) {
        View viewObtainView;
        ALogger.INSTANCE.btmApi("FE_getBtmEventParams", false, new ALambdaS862S0100000_31(xReadableMap, 55));
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        String lastPageBtm = btmSDK.getService().getLastPageBtm();
        String str = "";
        if (lastPageBtm == null) {
            lastPageBtm = "";
        }
        ?? OptString = XCollectionsKt.optString(xReadableMap, "btm", lastPageBtm);
        objectRef.element = OptString;
        if (OptString.length() == 0) {
            String lastPageBtm2 = btmSDK.getService().getLastPageBtm();
            T t2 = str;
            if (lastPageBtm2 != null) {
                t2 = lastPageBtm2;
            }
            objectRef.element = t2;
            IMonitor.DefaultImpls.monitor$default(btmSDK.getService().getMonitor(), 1019, null, null, null, false, new ALambdaS504S0200000_31(objectRef, xCoreBridgeMethod, 7), 30, null);
        }
        if (xCoreBridgeMethod.getContextProviderFactory() != null) {
            HybridContainerContextManager hybridContainerContextManager = HybridContainerContextManager.INSTANCE;
            XContextProviderFactory contextProviderFactory = xCoreBridgeMethod.getContextProviderFactory();
            if (contextProviderFactory == null) {
                Intrinsics.throwNpe();
            }
            viewObtainView = hybridContainerContextManager.obtainView(contextProviderFactory);
        } else {
            viewObtainView = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str2 = (String) objectRef.element;
        PageFinder pageFinderVia = PageFinder.via(viewObtainView);
        Intrinsics.checkExpressionValueIsNotNull(pageFinderVia, "PageFinder.via(view)");
        for (Map.Entry<String, Object> entry : btmSDK.createFullyReportParams(str2, pageFinderVia).entrySet()) {
            Object value = entry.getValue();
            if (value != null) {
                linkedHashMap.put(entry.getKey(), value);
            }
        }
        MethodCallback.INSTANCE.onSuccess(xCoreBridgeMethod, callback, linkedHashMap);
    }
}
