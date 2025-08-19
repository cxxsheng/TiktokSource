package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.ies.xbridge.XBridge;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.event.bridge.XPublishEventMethod;
import com.bytedance.ies.xbridge.event.bridge.XSubscribeEventMethod;
import com.bytedance.ies.xbridge.event.bridge.XUnsubscribeEventMethod;
import com.bytedance.ies.xbridge.framework.bridge.XBatchEventsEventMethod;
import com.bytedance.ies.xbridge.network.bridge.XRequestMethod;
import com.bytedance.ies.xbridge.pay.base.IXPayBaseMethod;
import com.bytedance.ies.xbridge.route.bridge.XOpenMethod;
import com.bytedance.ies.xbridge.system.bridge.XCheckPermissionMethod;
import com.bytedance.ies.xbridge.system.bridge.XStartGyroscopeMethod;
import com.bytedance.ies.xbridge.system.bridge.XStopGyroscopeMethod;
import com.bytedance.ies.xbridge.system.bridge.XVibrateMethod;
import com.bytedance.ies.xbridge.ui.bridge.XConfigureStatusBarMethod;
import com.bytedance.ies.xbridge.ui.bridge.XShowToastMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.teen.api.ITeenXBridgeService;
import com.ss.android.ugc.awemepushapi.IPushApi;
import com.ss.ugc.aweme.large_font_mode_api.service.IElderModeService;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0pAG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1505250pAG {
    @JvmStatic
    public static final void LIZ() {
        List<Class<? extends XBridgeMethod>> listRegisterXBridge;
        List<Class<? extends XBridgeMethod>> listRegisterXBridge2;
        XBridge xBridge = XBridge.INSTANCE;
        xBridge.registerMethod(C1505280pAJ.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(C524240KaR.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(C1505290pAK.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(C525870Kd4.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(C1495370ouK.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(XPublishEventMethod.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(C1505300pAL.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(C523670KYw.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(C523750KZe.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(XSubscribeEventMethod.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(XUnsubscribeEventMethod.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(C1505100pA1.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(C1502790p6I.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(C21545219Dj.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(C1017330cTI.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(C0KZB.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(C1495770ouy.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(C524080KaB.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(C1502980p6b.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(C523230KXe.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(C521940KSf.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(C521900KSb.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(C521630KRa.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(C1503430p7K.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(XRequestMethod.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(C1495840ov5.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(XOpenMethod.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(C528490KhI.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(C1498990p0A.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(XCheckPermissionMethod.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(C1502290p5U.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(C1502510p5q.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(C21307418Jx.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(C1503140p6r.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(XVibrateMethod.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(XConfigureStatusBarMethod.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(C1502730p6C.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(C1502700p69.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(XShowToastMethod.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(C1503710p7m.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(C1501560p4J.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(C1503210p6y.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(C1506860pCr.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(C1503280p75.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(XBatchEventsEventMethod.class, XBridgePlatformType.ALL, "DEFAULT");
        try {
            IXPayBaseMethod.Companion.registerAllMethods();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.xb.bri.xbr12", "reg", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        XBridge xBridge2 = XBridge.INSTANCE;
        xBridge2.registerMethod(C21302618Ib.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge2.registerMethod(C18IW.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge2.registerMethod(C21303718Im.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge2.registerMethod(C1500240p2B.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge2.registerMethod(C1499800p1T.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge2.registerMethod(XStartGyroscopeMethod.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge2.registerMethod(XStopGyroscopeMethod.class, XBridgePlatformType.ALL, "DEFAULT");
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        int i = 0;
        for (Object obj : ((ITeenXBridgeService) ServiceManagerExt.getOrDowngrade(serviceManager, Reflection.getOrCreateKotlinClass(ITeenXBridgeService.class))).getXBridgeMethods()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            XBridge.INSTANCE.registerMethod((Class) obj, XBridgePlatformType.ALL, "DEFAULT");
            i = i2;
        }
        ServiceManager serviceManager2 = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager2, "get(...)");
        IElderModeService iElderModeService = (IElderModeService) ServiceManagerExt.getOrDowngrade(serviceManager2, Reflection.getOrCreateKotlinClass(IElderModeService.class));
        if (iElderModeService != null && (listRegisterXBridge2 = iElderModeService.registerXBridge()) != null) {
            XBridge xBridge3 = XBridge.INSTANCE;
            Iterator<T> it = listRegisterXBridge2.iterator();
            while (it.hasNext()) {
                xBridge3.registerMethod((Class) it.next(), XBridgePlatformType.ALL, "DEFAULT");
            }
        }
        C0FVR c0fvr = C0FVR.LIZIZ;
        if (c0fvr != null && (listRegisterXBridge = c0fvr.registerXBridge()) != null) {
            XBridge xBridge4 = XBridge.INSTANCE;
            Iterator<T> it2 = listRegisterXBridge.iterator();
            while (it2.hasNext()) {
                xBridge4.registerMethod((Class) it2.next(), XBridgePlatformType.ALL, "DEFAULT");
            }
        }
        ServiceManager serviceManager3 = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager3, "get(...)");
        List<Class<? extends XCoreBridgeMethod>> listRegisterUgPushXBridge = ((IPushApi) ServiceManagerExt.getOrDowngrade(serviceManager3, Reflection.getOrCreateKotlinClass(IPushApi.class))).registerUgPushXBridge();
        Intrinsics.checkNotNullExpressionValue(listRegisterUgPushXBridge, "registerUgPushXBridge(...)");
        Iterator<T> it3 = listRegisterUgPushXBridge.iterator();
        while (it3.hasNext()) {
            XBridge.INSTANCE.registerMethod((Class) it3.next(), XBridgePlatformType.ALL, "DEFAULT");
        }
        List<Class<? extends XBridgeMethod>> listRegisterXBridge3 = C2399211IpI.LIZIZ.registerXBridge();
        XBridge xBridge5 = XBridge.INSTANCE;
        Iterator<T> it4 = listRegisterXBridge3.iterator();
        while (it4.hasNext()) {
            xBridge5.registerMethod((Class) it4.next(), XBridgePlatformType.ALL, "DEFAULT");
        }
        RelationService.INSTANCE.registerJsb("XBridgeStarter");
    }
}
