package X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.container.ILoadContainerStrategy;
import com.bytedance.ies.android.rifle.container.RifleContainerView;
import com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate;
import com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend;
import com.bytedance.ies.android.rifle.initializer.depend.global.IResourceLoadStrategy;
import com.bytedance.ies.android.rifle.loader.IRifleContainerHandler;
import com.bytedance.ies.android.rifle.loader.IRiflePreRenderHandler;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.android.rifle.resourceloaderx.GeckoXResourceLoadStrategy;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.IPreRenderCallback;
import com.bytedance.ies.bullet.service.base.PoolResult;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bullet.BulletHostProxy;
import com.ss.android.ugc.aweme.bullet.api.IBulletHostProxy;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.enterprise.rifle.EnterpriseRifleStage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* renamed from: X.0qRs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1554610qRs implements InterfaceC1554760qS7, ByteXGenericLifecycleObserver {
    public static final List<String> o = CollectionsKt__CollectionsJVMKt.listOf("close");
    public RifleLoaderBuilder d;
    public IRiflePreRenderHandler e;
    public IRifleContainerHandler f;
    public long h;
    public long i;
    public long j;
    public long k;
    public RifleContainerView l;
    public CoroutineScope n;
    public String a = "";
    public String b = "";
    public String c = "";
    public EnterpriseRifleStage g = EnterpriseRifleStage.Empty;

    /* renamed from: m, reason: collision with root package name */
    public final MutableStateFlow<AbstractC1554700qS1> f3425m = StateFlowKt.MutableStateFlow(new AbstractC1554700qS1() { // from class: X.0qS2
    });

    public void LIZIZ() {
    }

    public abstract ILoadContainerStrategy LIZLLL(Context context, C1554630qRu c1554630qRu);

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.InterfaceC1554760qS7
    public final boolean LIZ() {
        if (this.g == EnterpriseRifleStage.Show) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1554760qS7
    public void release() {
        IRiflePreRenderHandler iRiflePreRenderHandler = this.e;
        if (iRiflePreRenderHandler != null) {
            iRiflePreRenderHandler.remove();
        }
        this.e = null;
        this.f = null;
        this.d = null;
        this.h = 0L;
        this.i = 0L;
        this.j = 0L;
        this.k = 0L;
        this.l = null;
        CoroutineScope coroutineScope = this.n;
        if (coroutineScope != null) {
            CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
        }
        this.g = EnterpriseRifleStage.Empty;
    }

    @Override // X.InterfaceC1554760qS7
    public final void preRender() {
        this.g = EnterpriseRifleStage.PreRender;
        if (this.e == null) {
            RifleLoaderBuilder rifleLoaderBuilder = this.d;
            IRiflePreRenderHandler iRiflePreRenderHandlerPreRender$rifle_api_release = null;
            if (rifleLoaderBuilder != null) {
                IPreRenderCallback iPreRenderCallback = new IPreRenderCallback() { // from class: X.0qHx
                    @Override // com.bytedance.ies.bullet.service.base.IPreRenderCallback
                    public final void onFailed(PoolResult result, String str) {
                        Intrinsics.checkNotNullParameter(result, "result");
                    }

                    @Override // com.bytedance.ies.bullet.service.base.IPreRenderCallback
                    public final void onSuccess(String sessionId) {
                        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                    }
                };
                KProperty[] kPropertyArr = RifleLoaderBuilder.LJJJIL;
                iRiflePreRenderHandlerPreRender$rifle_api_release = Rifle.Companion.getInstance().preRender$rifle_api_release(rifleLoaderBuilder, iPreRenderCallback, null);
            }
            this.e = iRiflePreRenderHandlerPreRender$rifle_api_release;
            this.h = System.currentTimeMillis();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("url", this.a);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("slider_profile_esc_pre_render", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.rifle.AbsEnterpriseRifleContainer", "com.ss.android.ugc.aweme.enterprise.rifle.AbsEnterpriseRifleContainer", "preRender", "()V", "0");
        }
    }

    @Override // X.InterfaceC1554760qS7
    public void show() {
        this.g = EnterpriseRifleStage.Show;
        IRifleContainerHandler iRifleContainerHandlerLoad = null;
        if (this.e != null) {
            this.i = System.currentTimeMillis();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("url", this.a);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("slider_profile_esc_pre_render_used", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.rifle.AbsEnterpriseRifleContainer", "com.ss.android.ugc.aweme.enterprise.rifle.AbsEnterpriseRifleContainer", "show", "()V", "0");
            IRiflePreRenderHandler iRiflePreRenderHandler = this.e;
            if (iRiflePreRenderHandler != null) {
                iRifleContainerHandlerLoad = iRiflePreRenderHandler.show();
            }
        } else {
            RifleLoaderBuilder rifleLoaderBuilder = this.d;
            if (rifleLoaderBuilder != null) {
                iRifleContainerHandlerLoad = rifleLoaderBuilder.load();
            }
        }
        this.f = iRifleContainerHandlerLoad;
        LIZIZ();
    }

    public final void LIZJ(Context context, String url, C1554630qRu config, EnterpriseRifleStage stage) {
        IBridgeMethodProvider iBridgeMethodProvider;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(stage, "stage");
        this.c = config.LIZ;
        this.a = url;
        if (stage == EnterpriseRifleStage.PreRender) {
            Uri uri = Uri.parse(url);
            String string = Uri.parse(uri.getQueryParameter("url")).buildUpon().appendQueryParameter("is_prerender", ProfileManager.VERSION).build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Intrinsics.checkNotNull(uri);
            Uri.Builder builderAppendQueryParameter = SchemaUtilsKt.removeQueryParameterSafely(uri, "url").buildUpon().appendQueryParameter("url", string);
            if (config.LIZIZ instanceof C1554650qRw) {
                builderAppendQueryParameter.appendQueryParameter("status_bar_color", "00000000");
            }
            url = builderAppendQueryParameter.build().toString();
            Intrinsics.checkNotNull(url);
        }
        this.b = url;
        this.n = C23618097d.LIZ(false);
        if (this.d == null) {
            RifleLoaderBuilder rifleLoaderBuilderWith = Rifle.Companion.with(this.b, LIZLLL(context, config));
            final IBulletHostProxy iBulletHostProxyLIZ = BulletHostProxy.LIZ();
            IResourceLoadDepend iResourceLoadDepend = null;
            if (iBulletHostProxyLIZ == null) {
                iBridgeMethodProvider = null;
            } else {
                iBridgeMethodProvider = new IBridgeMethodProvider() { // from class: X.0pHt
                    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider
                    public final List<IBridgeMethod> createBridges(ContextProviderFactory providerFactory) {
                        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                        List<IBridgeMethod> listCreateBridges = iBulletHostProxyLIZ.createBridges(providerFactory);
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : listCreateBridges) {
                            if (!AbstractC1554610qRs.o.contains(((IGenericBridgeMethod) obj).getName())) {
                                arrayList.add(obj);
                            }
                        }
                        return arrayList;
                    }
                };
            }
            rifleLoaderBuilderWith.bridgeMethodProvider(iBridgeMethodProvider);
            if (C0UIJ.LIZ[config.LIZJ.ordinal()] == 1) {
                iResourceLoadDepend = new IResourceLoadDepend() { // from class: X.0q8O
                    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
                    public final String getGeckoLocalInfo() {
                        return "live_gecko";
                    }

                    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
                    public final IResourceLoadStrategy getResourceLoadStrategy() {
                        return new GeckoXResourceLoadStrategy();
                    }

                    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
                    public final String getGeckoAccessKey() {
                        String strLIZ = C1532150pre.LJ.LIZ();
                        Intrinsics.checkNotNullExpressionValue(strLIZ, "getGeckoAccessKey(...)");
                        return strLIZ;
                    }

                    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
                    public final String getGeckoHost() {
                        C1532150pre.LJ.getClass();
                        String str = C1532120prb.LIZ;
                        return "gecko.zijieapi.com";
                    }

                    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
                    public final String getOfflineRootDir() {
                        String strLJFF = C1532150pre.LJ.LJFF();
                        Intrinsics.checkNotNullExpressionValue(strLJFF, "offlineRootDirWithoutAccessKey(...)");
                        return strLJFF;
                    }

                    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
                    public final List<String> getOfflineHostPrefix() {
                        C1532150pre.LJ.getClass();
                        List listLIZJ = C1532150pre.LIZJ();
                        Intrinsics.checkNotNullExpressionValue(listLIZJ, "offlineHostPrefix(...)");
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZJ, 10));
                        Iterator it = listLIZJ.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((Pattern) it.next()).toString());
                        }
                        return arrayList;
                    }
                };
            }
            rifleLoaderBuilderWith.resourceLoaderDepend(iResourceLoadDepend);
            rifleLoaderBuilderWith.uriLoadDelegate(new BaseUriLoadDelegate() { // from class: X.0qRz
                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onLoadFail(Uri uri2, Throwable e) {
                    Intrinsics.checkNotNullParameter(uri2, "uri");
                    Intrinsics.checkNotNullParameter(e, "e");
                    this.a.k = System.currentTimeMillis();
                    AbstractC1554610qRs abstractC1554610qRs = this.a;
                    C2319408w9.LIZIZ(abstractC1554610qRs.f3425m, abstractC1554610qRs.n, C1554720qS3.LIZ);
                }

                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onLoadUriSuccess(Uri uri2, IKitViewService iKitViewService) {
                    Intrinsics.checkNotNullParameter(uri2, "uri");
                    this.a.k = System.currentTimeMillis();
                    AbstractC1554610qRs abstractC1554610qRs = this.a;
                    C2319408w9.LIZIZ(abstractC1554610qRs.f3425m, abstractC1554610qRs.n, C1554740qS5.LIZ);
                }

                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onKitViewCreate(Uri uri2, IKitViewService iKitViewService) {
                    Intrinsics.checkNotNullParameter(uri2, "uri");
                    AbstractC1554610qRs abstractC1554610qRs = this.a;
                    View viewRealView = null;
                    if (iKitViewService != null) {
                        viewRealView = iKitViewService.realView();
                    }
                    abstractC1554610qRs.getClass();
                    if (viewRealView != null) {
                        while (viewRealView.getParent() != null) {
                            Object parent = viewRealView.getParent();
                            if ((parent instanceof View) && (viewRealView = (View) parent) != null) {
                                if (viewRealView instanceof RifleContainerView) {
                                    abstractC1554610qRs.l = (RifleContainerView) viewRealView;
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                    }
                }

                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onLoadStart(Uri uri2, IBulletContainer iBulletContainer) {
                    Intrinsics.checkNotNullParameter(uri2, "uri");
                    this.a.j = System.currentTimeMillis();
                    AbstractC1554610qRs abstractC1554610qRs = this.a;
                    C2319408w9.LIZIZ(abstractC1554610qRs.f3425m, abstractC1554610qRs.n, C1554730qS4.LIZ);
                    C807910Vfu c807910Vfu = C807920Vfv.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("enterprisePreRenderHybridRealShow_");
                    sb.append(this.a.c);
                    c807910Vfu.LIZIZ(StringBuilderCache.release(sb), "0");
                }
            });
            rifleLoaderBuilderWith.LJJIJL = true;
            this.d = rifleLoaderBuilderWith;
        }
    }
}
