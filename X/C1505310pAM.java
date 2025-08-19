package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridge;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.account.idl_bridge.XGetUserInfoMethod;
import com.bytedance.ies.xbridge.network.idl.XRequestMethod;
import com.bytedance.ies.xbridge.route.idl_bridge.XOpenMethod;
import com.bytedance.ies.xbridge.secure.permission.idl_bridge.XRequestPermissionMethod;
import com.bytedance.ies.xbridge.system.idl_bridge.XCheckPermissionV2Method;
import com.bytedance.ies.xbridge.system.idl_bridge.XOpenPermissionSettingsMethod;
import com.bytedance.ies.xbridge.system.idl_bridge.XVibrateMethod;
import com.bytedance.ies.xbridge.ui.idl.XConfigureStatusBarMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.IChooseUgExploreBridgesService;
import com.ss.android.ugc.appdownload.api.service.IAppDownloadService;
import com.ss.android.ugc.aweme.bullet.XBridgeMethodFactory;
import com.ss.android.ugc.aweme.choosemusic.bullet.IChooseMusicBulletService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.service.IImJsbService;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.marketing.api.IMarketingXBridgeService;
import com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.profile.IFollowRelationService;
import com.ss.android.ugc.aweme.profile.IProfileService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.services.IMainService;
import com.ss.android.ugc.aweme.services.hybrid.IAVHybridExtService;
import com.ss.android.ugc.aweme.teen.api.ITeenXBridgeService;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0pAM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1505310pAM {
    @JvmStatic
    public static final void LIZ() {
        List<String> arrayList;
        List<Class<? extends IDLXBridgeMethod>> listRegisterImModuleXBridge;
        C5774026v c5774026v;
        int i = 0;
        ABManager.getInstance().getBooleanValue(true, "xbridge_idl_setting_use_idl_service", 31744, false);
        try {
            c5774026v = (C5774026v) SettingsManager.getInstance().getValueSafely("xbridge_idl_whitelist_base", C5774026v.class, null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.xb.ex.xbr14", "g", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (c5774026v == null || (arrayList = c5774026v.LIZ()) == null) {
            arrayList = new ArrayList<>();
        }
        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(C1499880p1b.class, C1494970otg.class, C1493810oro.class, C534560Kr5.class, C531290Klo.class, C531360Klv.class, XGetUserInfoMethod.class, C0KMF.class, C0KME.class, C21544719De.class, C1017250cTA.class, C1503040p6h.class, C531150Kla.class, C529000Ki7.class, XRequestMethod.class, XOpenMethod.class, C528350Kh4.class, C521250KPo.class, C525540KcX.class, C525520KcV.class, C525790Kcw.class, XCheckPermissionV2Method.class, XOpenPermissionSettingsMethod.class, C1498850ozw.class, C1502300p5V.class, C1502520p5r.class, C1494740otJ.class, C1494730otI.class, XVibrateMethod.class, XConfigureStatusBarMethod.class, C1493800orn.class, C1498440ozH.class, C1501340p3x.class, C1493820orp.class, C1503600p7b.class, C1500740p2z.class, C21303418Ij.class, C21303518Ik.class, C21303318Ii.class, C1505490pAe.class, C1504870p9e.class, C1493870oru.class, C1505030p9u.class, C1493930os0.class, C0KXP.class, C521490KQm.class, C522030KSo.class, C521540KQr.class, C0KRH.class, C1500120p1z.class, C0KMJ.class, C1506730pCe.class, C0KMD.class, C1495680oup.class, C440110H7m.class);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayListArrayListOf.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!arrayList.contains(C1507890pEW.LIZ((Class) next))) {
                arrayList2.add(next);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            XBridge.INSTANCE.registerIDLMethod((Class) it2.next(), XBridgePlatformType.ALL, "DEFAULT");
        }
        XBridge.INSTANCE.registerIDLMethod(XRequestPermissionMethod.class, XBridgePlatformType.ALL, "DEFAULT");
        String[] strArr = AnonymousClass0190.LIZ;
        try {
            String[] strArr2 = (String[]) SettingsManager.getInstance().getValue("search_disable_xbridge_blacklist", String[].class);
            if (strArr2 != null) {
                strArr = strArr2;
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.xb.ex.xbr9", "g", "java/lang/Throwable", ProfileManager.VERSION);
        }
        HashSet hashSet = ArraysKt___ArraysKt.toHashSet(strArr);
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        for (Class<? extends IDLXBridgeMethod> cls : ((ISearchService) ServiceManagerExt.getOrDowngrade(serviceManager, Reflection.getOrCreateKotlinClass(ISearchService.class))).I()) {
            if (!hashSet.contains(C1507890pEW.LIZ(cls))) {
                XBridge.INSTANCE.registerIDLMethod(cls, XBridgePlatformType.ALL, "DEFAULT");
            }
        }
        Set services = ServiceManager.get().getServices(XBridgeMethodFactory.class);
        Intrinsics.checkNotNullExpressionValue(services, "getServices(...)");
        Iterator it3 = services.iterator();
        while (it3.hasNext()) {
            Class<? extends IDLXBridgeMethod> clsCreate = ((XBridgeMethodFactory) it3.next()).create();
            if (clsCreate != null && !hashSet.contains(C1507890pEW.LIZ(clsCreate))) {
                XBridge.INSTANCE.registerIDLMethod(clsCreate, XBridgePlatformType.ALL, "DEFAULT");
            }
        }
        ServiceManager serviceManager2 = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager2, "get(...)");
        for (Class<? extends IDLXBridgeMethod> cls2 : ((IChooseMusicBulletService) ServiceManagerExt.getOrDowngrade(serviceManager2, Reflection.getOrCreateKotlinClass(IChooseMusicBulletService.class))).LIZIZ()) {
            if (!hashSet.contains(C1507890pEW.LIZ(cls2))) {
                XBridge.INSTANCE.registerIDLMethod(cls2, XBridgePlatformType.ALL, "DEFAULT");
            }
        }
        ServiceManager serviceManager3 = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager3, "get(...)");
        Iterator<T> it4 = ((IPoiService) ServiceManagerExt.getOrDowngrade(serviceManager3, Reflection.getOrCreateKotlinClass(IPoiService.class))).LJJJ().iterator();
        while (it4.hasNext()) {
            XBridge.INSTANCE.registerIDLMethod((Class) it4.next(), XBridgePlatformType.ALL, "DEFAULT");
        }
        Iterator<T> it5 = ComplianceServiceProvider.parentalService().teenagerProtectionToolsPoiModuleXBridgeList().iterator();
        while (it5.hasNext()) {
            XBridge.INSTANCE.registerIDLMethod((Class) it5.next(), XBridgePlatformType.ALL, "DEFAULT");
        }
        ServiceManager serviceManager4 = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager4, "get(...)");
        List<Class<? extends IDLXBridgeMethod>> listProvideIDLMethods = ((IAppDownloadService) ServiceManagerExt.getOrDowngrade(serviceManager4, Reflection.getOrCreateKotlinClass(IAppDownloadService.class))).provideIDLMethods();
        Intrinsics.checkNotNullExpressionValue(listProvideIDLMethods, "provideIDLMethods(...)");
        Iterator<T> it6 = listProvideIDLMethods.iterator();
        while (it6.hasNext()) {
            XBridge.INSTANCE.registerIDLMethod((Class) it6.next(), XBridgePlatformType.ALL, "DEFAULT");
        }
        ServiceManager serviceManager5 = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager5, "get(...)");
        List<Class<? extends IDLXBridgeMethod>> listProvideIDLMethods2 = ((IMainService) ServiceManagerExt.getOrDowngrade(serviceManager5, Reflection.getOrCreateKotlinClass(IMainService.class))).provideIDLMethods();
        Intrinsics.checkNotNullExpressionValue(listProvideIDLMethods2, "provideIDLMethods(...)");
        Iterator<T> it7 = listProvideIDLMethods2.iterator();
        while (it7.hasNext()) {
            XBridge.INSTANCE.registerIDLMethod((Class) it7.next(), XBridgePlatformType.ALL, "DEFAULT");
        }
        ServiceManager serviceManager6 = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager6, "get(...)");
        List<Class<? extends IDLXBridgeMethod>> listProvideLocalTestBridge = ((LocalTestApi) ServiceManagerExt.getOrDowngrade(serviceManager6, Reflection.getOrCreateKotlinClass(LocalTestApi.class))).provideLocalTestBridge();
        Intrinsics.checkNotNullExpressionValue(listProvideLocalTestBridge, "provideLocalTestBridge(...)");
        Iterator<T> it8 = listProvideLocalTestBridge.iterator();
        while (it8.hasNext()) {
            XBridge.INSTANCE.registerIDLMethod((Class) it8.next(), XBridgePlatformType.ALL, "DEFAULT");
        }
        ServiceManager serviceManager7 = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager7, "get(...)");
        for (Object obj : ((ITeenXBridgeService) ServiceManagerExt.getOrDowngrade(serviceManager7, Reflection.getOrCreateKotlinClass(ITeenXBridgeService.class))).LIZ()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Class<? extends IDLXBridgeMethod> cls3 = (Class) obj;
            if (!hashSet.contains(C1507890pEW.LIZ(cls3))) {
                XBridge.INSTANCE.registerIDLMethod(cls3, XBridgePlatformType.ALL, "DEFAULT");
            }
            i = i2;
        }
        ServiceManager serviceManager8 = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager8, "get(...)");
        Iterator<T> it9 = ((IOpenplatformService) ServiceManagerExt.getOrDowngrade(serviceManager8, Reflection.getOrCreateKotlinClass(IOpenplatformService.class))).LJIILL().iterator();
        while (it9.hasNext()) {
            XBridge.INSTANCE.registerIDLMethod((Class) it9.next(), XBridgePlatformType.ALL, "DEFAULT");
        }
        IImJsbService jsbService = IMProxy.get().getJsbService();
        if (jsbService != null && (listRegisterImModuleXBridge = jsbService.registerImModuleXBridge()) != null) {
            Iterator<T> it10 = listRegisterImModuleXBridge.iterator();
            while (it10.hasNext()) {
                XBridge.INSTANCE.registerIDLMethod((Class) it10.next(), XBridgePlatformType.ALL, "DEFAULT");
            }
        }
        ServiceManager serviceManager9 = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager9, "get(...)");
        Iterator<T> it11 = ((IProfileService) ServiceManagerExt.getOrDowngrade(serviceManager9, Reflection.getOrCreateKotlinClass(IProfileService.class))).registerProfileModuleXBridge().iterator();
        while (it11.hasNext()) {
            XBridge.INSTANCE.registerIDLMethod((Class) it11.next(), XBridgePlatformType.ALL, "DEFAULT");
        }
        ServiceManager serviceManager10 = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager10, "get(...)");
        Iterator<T> it12 = ((IChooseUgExploreBridgesService) ServiceManagerExt.getOrDowngrade(serviceManager10, Reflection.getOrCreateKotlinClass(IChooseUgExploreBridgesService.class))).LIZ().iterator();
        while (it12.hasNext()) {
            XBridge.INSTANCE.registerIDLMethod((Class) it12.next(), XBridgePlatformType.ALL, "DEFAULT");
        }
        ServiceManager serviceManager11 = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager11, "get(...)");
        Iterator<T> it13 = ((IMarketingXBridgeService) ServiceManagerExt.getOrDowngrade(serviceManager11, Reflection.getOrCreateKotlinClass(IMarketingXBridgeService.class))).LIZ().iterator();
        while (it13.hasNext()) {
            XBridge.INSTANCE.registerIDLMethod((Class) it13.next(), XBridgePlatformType.ALL, "DEFAULT");
        }
        ServiceManager serviceManager12 = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager12, "get(...)");
        Iterator<T> it14 = ((IFollowRelationService) ServiceManagerExt.getOrDowngrade(serviceManager12, Reflection.getOrCreateKotlinClass(IFollowRelationService.class))).LJIIJ().iterator();
        while (it14.hasNext()) {
            XBridge.INSTANCE.registerIDLMethod((Class) it14.next(), XBridgePlatformType.ALL, "DEFAULT");
        }
        ServiceManager serviceManager13 = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager13, "get(...)");
        Iterator<T> it15 = ((IAVHybridExtService) ServiceManagerExt.getOrDowngrade(serviceManager13, Reflection.getOrCreateKotlinClass(IAVHybridExtService.class))).registerToolsXBridge().iterator();
        while (it15.hasNext()) {
            XBridge.INSTANCE.registerIDLMethod((Class) it15.next(), XBridgePlatformType.ALL, "DEFAULT");
        }
    }
}
