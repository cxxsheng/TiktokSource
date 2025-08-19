package X;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.IExternalFunctionInjector;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.room.service.ExternalFunctionInjectorService;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import java.util.Iterator;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.06q7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1772406q7 {
    @JvmStatic
    public static boolean LIZIZ() {
        Set<ILiveRoomControllerProvider> exposedProviders;
        ExternalFunctionInjectorService externalFunctionInjectorService;
        IService service = ServiceManager.getService(IExternalFunctionInjector.class);
        if ((service instanceof ExternalFunctionInjectorService) && (externalFunctionInjectorService = (ExternalFunctionInjectorService) service) != null) {
            exposedProviders = externalFunctionInjectorService.getExposedProviders();
        } else {
            exposedProviders = null;
        }
        if (exposedProviders == null) {
            return false;
        }
        Iterator<T> it = exposedProviders.iterator();
        while (it.hasNext()) {
            String name = it.next().getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (StringsKt__StringsJVMKt.startsWith$default(name, "com.bytedance.android.ec", false, 2, null)) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static void LIZLLL(boolean z) {
        boolean z2;
        ExternalFunctionInjectorService externalFunctionInjectorService;
        ExternalFunctionInjectorService externalFunctionInjectorService2;
        boolean z3 = true;
        if (z && Intrinsics.areEqual(C1772506q8.LIZ.getValue(), Boolean.FALSE)) {
            z2 = true;
        } else {
            z2 = false;
        }
        IService service = ServiceManager.getService(IExternalFunctionInjector.class);
        if ((service instanceof ExternalFunctionInjectorService) && (externalFunctionInjectorService2 = (ExternalFunctionInjectorService) service) != null) {
            externalFunctionInjectorService2.setFilterCommerceProvider(z2);
        }
        if (!z || !LiveFlavorUtils.isDouyin) {
            z3 = false;
        }
        IService service2 = ServiceManager.getService(IExternalFunctionInjector.class);
        if ((service2 instanceof ExternalFunctionInjectorService) && (externalFunctionInjectorService = (ExternalFunctionInjectorService) service2) != null) {
            externalFunctionInjectorService.setFilterLiveAdProvider(z3);
        }
    }

    @JvmStatic
    public static void LIZ(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (ServiceManager.getService(IHostCommerceServiceLive.class) != null) {
            boolean zLIZIZ = LIZIZ();
            if (!zLIZIZ) {
                LIZJ(tag, false);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ECLiveMonitor_");
            sb.append(tag);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("CommerceService not null; injectSuccess:");
            sb2.append(zLIZIZ);
            ALogger.w(strRelease, StringBuilderCache.release(sb2));
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("ECLiveMonitor_");
        sb3.append(tag);
        ALogger.w(StringBuilderCache.release(sb3), "CommerceService is null");
        LIZJ(tag, true);
    }

    public static void LIZJ(String str, boolean z) {
        String str2;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI");
        pairArr[1] = TuplesKt.to(Scene.SCENE_SERVICE, str);
        if (z) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        pairArr[2] = TuplesKt.to("error_code", str2);
        iLiveLoggerLIZLLL.sendLog("livesdk_commerce_service_error", MapsKt__MapsKt.mutableMapOf(pairArr), new Object[0]);
    }
}
