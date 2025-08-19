package X;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ug.sdk.luckydog.base.business.ILuckyBusinessApi;
import com.bytedance.ug.sdk.luckydog.base.container.xbridge.LuckyGetEnvInfoMethod;
import com.bytedance.ug.sdk.luckydog.debug.api.ILuckyDogSDKDebugApi;
import com.bytedance.ug.sdk.luckydog.debug.api.manager.DependManager;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0gEZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1161960gEZ {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ() {
        List<Class<? extends XCoreBridgeMethod>> debugXBridges;
        List<Class<? extends XBridgeMethod>> xBridge;
        ArrayList arrayList = new ArrayList();
        arrayList.add(C1162130gEq.class);
        arrayList.add(C1161970gEa.class);
        arrayList.add(C1162000gEd.class);
        arrayList.add(C1162010gEe.class);
        arrayList.add(C1153390g0k.class);
        arrayList.add(C1162020gEf.class);
        arrayList.add(C1162040gEh.class);
        arrayList.add(LuckyGetEnvInfoMethod.class);
        ILuckyBusinessApi iLuckyBusinessApiLIZ = AnonymousClass1515.LIZ();
        if (iLuckyBusinessApiLIZ != null && (xBridge = iLuckyBusinessApiLIZ.getXBridge()) != null) {
            arrayList.addAll(xBridge);
        }
        ILuckyDogSDKDebugApi luckyDogDebugImpl = DependManager.getLuckyDogDebugImpl();
        if (luckyDogDebugImpl != null && (debugXBridges = luckyDogDebugImpl.getDebugXBridges()) != null) {
            arrayList.addAll(debugXBridges);
        }
        return arrayList;
    }
}
