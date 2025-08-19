package X;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.SensorEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.container.ContainerViewStrategy;
import com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate;
import com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.IStatefulBridgeMethodProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate;
import com.bytedance.ies.android.rifle.loader.IRifleContainerHandler;
import com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.ugc.aweme.commercialize.ad.hybridinteraction.AdHybridInteractionPreloadServiceImpl;
import com.bytedance.ies.ugc.aweme.commercialize.ad.hybridinteraction.api.IAdHybridInteractionPreloadService;
import com.bytedance.ies.ugc.aweme.commercialize.ad.hybridinteraction.rifle.GeckoInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ad.hybrid.api.AdHybridServiceProvider;
import com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxGeckoInfo;
import com.ss.android.ugc.aweme.commercialize.utils.FeedAdLynxOptScene;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0qcv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1561460qcv {
    public C1566240qkd LIZ;
    public View LIZIZ;
    public IRifleContainerViewHandler LIZJ;
    public IKitViewService LIZLLL;
    public Function1<? super Integer, Unit> LJ;
    public Function1<? super C1509290pGm, Unit> LJFF;
    public Function2<? super Integer, ? super Integer, Unit> LJI;
    public final C1561540qd3 LJII = new C1561540qd3();
    public int LJIIIIZZ = -1;

    public final void LIZ(C1566240qkd model, final View containerView, Function1<? super Integer, Unit> urlLoadListener, Function1<? super C1509290pGm, Unit> cardStatusListener, Function2<? super Integer, ? super Integer, Unit> interactionStateListener) {
        String templateUrl;
        String lynxRawData;
        ArrayList arrayList;
        IAdHybridInteractionPreloadService iAdHybridInteractionPreloadServiceLIZJ;
        List<C1561480qcx> arrayList2;
        JSONObject jSONObject;
        JSONArray jSONArray;
        Sensor defaultSensor;
        Sensor defaultSensor2;
        List<AdLynxGeckoInfo> geckoInfoList;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(urlLoadListener, "urlLoadListener");
        Intrinsics.checkNotNullParameter(cardStatusListener, "cardStatusListener");
        Intrinsics.checkNotNullParameter(interactionStateListener, "interactionStateListener");
        this.LIZ = model;
        containerView.setVisibility(4);
        this.LIZIZ = containerView;
        this.LJ = urlLoadListener;
        this.LJFF = cardStatusListener;
        this.LJI = interactionStateListener;
        AdLynxContainerModel adLynxContainerModel = model.e;
        if (adLynxContainerModel != null && (templateUrl = adLynxContainerModel.getTemplateUrl()) != null) {
            AdLynxContainerModel adLynxContainerModel2 = model.e;
            if (adLynxContainerModel2 != null) {
                lynxRawData = adLynxContainerModel2.getLynxRawData();
            } else {
                lynxRawData = null;
            }
            C1552850qP2 c1552850qP2 = new C1552850qP2(templateUrl, model.h, FeedAdLynxOptScene.AD_RIFLE_INTERACTION);
            c1552850qP2.LIZLLL();
            Bundle bundleLIZIZ = c1552850qP2.LIZIZ();
            AdLynxContainerModel adLynxContainerModel3 = model.e;
            if (adLynxContainerModel3 != null && (geckoInfoList = adLynxContainerModel3.getGeckoInfoList()) != null) {
                arrayList = new ArrayList();
                Iterator<T> it = geckoInfoList.iterator();
                while (it.hasNext()) {
                    String channel = ((AdLynxGeckoInfo) it.next()).getChannel();
                    if (channel != null) {
                        arrayList.add(channel);
                    }
                }
            } else {
                arrayList = null;
            }
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdHybridInteractionPreloadService.class, false);
            if (serviceFromMap != null) {
                iAdHybridInteractionPreloadServiceLIZJ = (IAdHybridInteractionPreloadService) serviceFromMap;
            } else {
                iAdHybridInteractionPreloadServiceLIZJ = AdHybridInteractionPreloadServiceImpl.LIZJ();
            }
            if (iAdHybridInteractionPreloadServiceLIZJ == null || (arrayList2 = iAdHybridInteractionPreloadServiceLIZJ.LIZ(arrayList)) == null) {
                arrayList2 = new ArrayList<>();
            }
            RifleLoaderBuilder rifleLoaderBuilderWith = Rifle.Companion.with(templateUrl, new ContainerViewStrategy() { // from class: X.0kaM
                @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                public final boolean needAutoReleaseWhenDetached() {
                    return false;
                }

                @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                public final ViewGroup.LayoutParams getLayoutParams() {
                    return new ViewGroup.LayoutParams(-1, -1);
                }

                @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                public final ViewGroup getContainerView() {
                    View view = containerView;
                    Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
                    return (ViewGroup) view;
                }
            });
            rifleLoaderBuilderWith.params(bundleLIZIZ);
            if (lynxRawData != null) {
                try {
                    jSONObject = new JSONObject(lynxRawData);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.com1.ad.hyb10.rif.adh2", "clyglpro7", "java/lang/Exception", ProfileManager.VERSION);
                    jSONObject = new JSONObject();
                }
            } else {
                jSONObject = new JSONObject();
            }
            try {
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                for (C1561480qcx c1561480qcx : arrayList2) {
                    arrayList3.add(new GeckoInfo(c1561480qcx.LIZ, c1561480qcx.LIZJ));
                }
                jSONArray = new JSONArray(GsonHolder.LIZIZ().getGson().toJson(arrayList3));
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.com1.ad.hyb10.rif.adh2", "clyglpro7", "java/lang/Exception", ProfileManager.VERSION);
                jSONArray = new JSONArray();
            }
            rifleLoaderBuilderWith.lynxGlobalPropsMap(MapsKt__MapsKt.mapOf(TuplesKt.to("lynx_raw_data", jSONObject), TuplesKt.to("gecko_info_list", jSONArray)));
            rifleLoaderBuilderWith.lynxClientDelegate(new BaseLynxClientDelegate() { // from class: X.0qZw
                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                public final void onLoadSuccess(IKitViewService iKitViewService) {
                    super.onLoadSuccess(iKitViewService);
                    this.a.LIZLLL = iKitViewService;
                }

                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                public final void onLoadFailed(IKitViewService iKitViewService, String str) {
                    super.onLoadFailed(iKitViewService, str);
                }
            });
            rifleLoaderBuilderWith.uriLoadDelegate(new BaseUriLoadDelegate() { // from class: X.0qZx
                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onLoadFail(Uri uri, Throwable e3) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    Intrinsics.checkNotNullParameter(e3, "e");
                    super.onLoadFail(uri, e3);
                    Function1<? super Integer, Unit> function1 = this.a.LJ;
                    if (function1 != null) {
                        function1.invoke(0);
                    }
                    C1566240qkd c1566240qkd = this.a.LIZ;
                    if (c1566240qkd == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("model");
                        c1566240qkd = null;
                    }
                    C1561470qcw.LIZ(c1566240qkd.g, false, 2922, e3.getMessage());
                }

                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    super.onLoadUriSuccess(uri, iKitViewService);
                    Function1<? super Integer, Unit> function1 = this.a.LJ;
                    if (function1 != null) {
                        function1.invoke(1);
                    }
                    C1566240qkd c1566240qkd = this.a.LIZ;
                    if (c1566240qkd == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("model");
                        c1566240qkd = null;
                    }
                    C1561470qcw.LIZ(c1566240qkd.g, true, null, null);
                }
            });
            rifleLoaderBuilderWith.resourceLoaderDepend(model.i);
            ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
            contextProviderFactory.registerHolder(InterfaceC1509270pGk.class, new InterfaceC1509270pGk() { // from class: X.0qcz
                @Override // X.InterfaceC1509270pGk
                public final void LIZ(C1509290pGm status) {
                    Intrinsics.checkNotNullParameter(status, "status");
                    Function1<? super C1509290pGm, Unit> function1 = this.LIZ.LJFF;
                    if (function1 != null) {
                        function1.invoke(status);
                    }
                }
            });
            contextProviderFactory.registerHolder(InterfaceC1559590qZu.class, new InterfaceC1559590qZu() { // from class: X.0qcy
                @Override // X.InterfaceC1559590qZu
                public final void LIZ(int i, int i2) {
                    Function2<? super Integer, ? super Integer, Unit> function2 = this.LIZ.LJI;
                    if (function2 != null) {
                        function2.invoke(Integer.valueOf(i), Integer.valueOf(i2));
                    }
                }
            });
            rifleLoaderBuilderWith.LJ = contextProviderFactory;
            rifleLoaderBuilderWith.LJJIIJZLJL = "interaction_lynx";
            IAdHybridService iAdHybridServiceLIZ = AdHybridServiceProvider.LIZ();
            if (iAdHybridServiceLIZ != null) {
                iAdHybridServiceLIZ.LIZ(rifleLoaderBuilderWith);
            }
            rifleLoaderBuilderWith.bridgeMethodProvider(new IBridgeMethodProvider() { // from class: X.0qZv
                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider
                public final List<IBridgeMethod> createBridges(ContextProviderFactory providerFactory) {
                    List<IBridgeMethod> arrayList4;
                    Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                    C1566240qkd c1566240qkd = this.LIZ.LIZ;
                    if (c1566240qkd == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("model");
                        c1566240qkd = null;
                    }
                    List<IBridgeMethod> listCreateBridges = c1566240qkd.j.createBridges(providerFactory);
                    IAdHybridService iAdHybridServiceLIZ2 = AdHybridServiceProvider.LIZ();
                    if (iAdHybridServiceLIZ2 != null) {
                        iAdHybridServiceLIZ2.LJFF();
                        arrayList4 = C1489880olT.LIZ.LIZ(providerFactory, CollectionsKt__CollectionsJVMKt.listOf("cardStatus"));
                    } else {
                        arrayList4 = new ArrayList<>();
                    }
                    return CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt___CollectionsKt.plus((Collection) listCreateBridges, (Iterable) arrayList4), (Iterable) CollectionsKt__CollectionsJVMKt.listOf(new C1559580qZt(providerFactory)));
                }
            });
            rifleLoaderBuilderWith.LJIIL = new IStatefulBridgeMethodProvider() { // from class: X.0qZs
                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IStatefulBridgeMethodProvider, com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider
                public final List<IBridgeMethod> createBridges(ContextProviderFactory providerFactory) {
                    List<IBridgeMethod> arrayList4;
                    Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                    IAdHybridService iAdHybridServiceLIZ2 = AdHybridServiceProvider.LIZ();
                    if (iAdHybridServiceLIZ2 != null) {
                        iAdHybridServiceLIZ2.LJFF();
                        arrayList4 = C1489880olT.LIZ.LIZ(providerFactory, CollectionsKt__CollectionsJVMKt.listOf("cardStatus"));
                    } else {
                        arrayList4 = new ArrayList<>();
                    }
                    return CollectionsKt___CollectionsKt.plus((Collection) arrayList4, (Iterable) CollectionsKt__CollectionsJVMKt.listOf(new C1559580qZt(providerFactory)));
                }
            };
            rifleLoaderBuilderWith.LJJIZ = C1550810qLk.LIZ(templateUrl, FeedAdLynxOptScene.AD_RIFLE_INTERACTION);
            C1572920qvP logModel = model.g;
            Intrinsics.checkNotNullParameter(logModel, "logModel");
            C1561470qcw.LIZ = System.currentTimeMillis();
            C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(C1572920qvP.LIZ(logModel, "preload_start"));
            c1570200qr1LIZ.LJIILIIL.LIZJ("lynx", "preload_type");
            c1570200qr1LIZ.LIZIZ();
            IRifleContainerHandler iRifleContainerHandlerLoad = rifleLoaderBuilderWith.load();
            Intrinsics.checkNotNull(iRifleContainerHandlerLoad, "null cannot be cast to non-null type com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler");
            this.LIZJ = (IRifleContainerViewHandler) iRifleContainerHandlerLoad;
            AdLynxContainerModel adLynxContainerModel4 = model.e;
            if (adLynxContainerModel4 != null && adLynxContainerModel4.getLynxType() == 16) {
                C1561540qd3 c1561540qd3 = this.LJII;
                Context context = containerView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                c1561540qd3.getClass();
                Object systemService = context.getSystemService("sensor");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
                c1561540qd3.c = (SensorManager) systemService;
                TokenCert tokenCertWith = TokenCert.Companion.with("bpea-hybridinteraction_util_CompassHelper");
                SensorManager sensorManager = c1561540qd3.c;
                if (sensorManager != null) {
                    defaultSensor = SensorEntry.Companion.getDefaultSensor(sensorManager, 1, tokenCertWith);
                } else {
                    defaultSensor = null;
                }
                c1561540qd3.d = defaultSensor;
                SensorManager sensorManager2 = c1561540qd3.c;
                if (sensorManager2 != null) {
                    defaultSensor2 = SensorEntry.Companion.getDefaultSensor(sensorManager2, 2, tokenCertWith);
                } else {
                    defaultSensor2 = null;
                }
                c1561540qd3.e = defaultSensor2;
            }
        }
    }
}
