package X;

import X.C1562340qeL;
import X.C1562400qeR;
import X.C1562790qf4;
import X.C1562850qfA;
import X.C1563240qfn;
import X.C595820NIj;
import X.CallableC1563110qfa;
import X.CallableC1563120qfb;
import X.InterfaceC595830NIk;
import android.app.Application;
import android.net.Uri;
import android.os.FileObserver;
import android.os.SystemClock;
import android.util.LruCache;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.hybrid.param.HybridContext;
import com.bytedance.lynx.hybrid.resource.config.GeckoConfig;
import com.bytedance.lynx.hybrid.resource.config.IHybridResourceLoader;
import com.bytedance.lynx.hybrid.resource.config.TaskConfig;
import com.bytedance.lynx.hybrid.resource.intercept.GlobalResourceInterceptor;
import com.bytedance.lynx.hybrid.resource.model.LoaderPriority;
import com.bytedance.lynx.hybrid.resource.model.ResourceInfo;
import com.bytedance.lynx.hybrid.resource.pipeline.ResourceLoaderChain;
import com.bytedance.lynx.hybrid.service.IResourceService;
import com.bytedance.lynx.hybrid.utils.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qeS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562410qeS extends C1563450qg8 implements IResourceService {
    public C1562160qe3 LIZIZ;
    public final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public final Application LIZLLL;

    @Override // com.bytedance.lynx.hybrid.service.IResourceService
    public final void deleteResource(ResourceInfo resourceInfo) {
    }

    @Override // com.bytedance.lynx.hybrid.service.IResourceService
    public final C1562160qe3 getResourceConfig() {
        C1562160qe3 c1562160qe3 = this.LIZIZ;
        if (c1562160qe3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfigHybrid");
        }
        return c1562160qe3;
    }

    @Override // com.bytedance.lynx.hybrid.service.IResourceService
    public final Map<String, String> getPreloadConfigs() {
        Map<String, String> preloadConfigs;
        C1562160qe3 c1562160qe3 = this.LIZIZ;
        if (c1562160qe3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfigHybrid");
        }
        String accessKey = c1562160qe3.LIZJ.getAccessKey();
        GeckoConfig geckoConfigLIZJ = C1562170qe4.LIZJ(C1562300qeH.LIZ.LIZ(this), accessKey);
        InterfaceC1562910qfG geckoDepender = geckoConfigLIZJ.getGeckoDepender();
        if (geckoDepender != null) {
            preloadConfigs = geckoDepender.getPreloadConfigs(geckoConfigLIZJ.getOfflineDir(), accessKey);
            if (preloadConfigs == null) {
            }
            return preloadConfigs;
        }
        preloadConfigs = null;
        Intrinsics.throwNpe();
        return preloadConfigs;
    }

    @Override // X.C1563450qg8, X.InterfaceC1563890qgq
    public final void onUnRegister() {
        C1562300qeH.LIZ.LIZIZ.remove(this);
        Map<C1563540qgH, ResourceLoaderChain> map = C1562400qeR.LIZJ;
        ArrayList arrayList = new ArrayList(map.size());
        Iterator it = ((LinkedHashMap) map).entrySet().iterator();
        while (it.hasNext()) {
            ResourceLoaderChain resourceLoaderChain = (ResourceLoaderChain) ((Map.Entry) it.next()).getValue();
            resourceLoaderChain.LIZJ = true;
            IHybridResourceLoader iHybridResourceLoader = resourceLoaderChain.LIZLLL;
            if (iHybridResourceLoader != null) {
                iHybridResourceLoader.cancelLoad();
            }
            arrayList.add(Unit.INSTANCE);
        }
        ((LinkedHashMap) C1562400qeR.LIZJ).clear();
    }

    @Override // com.bytedance.lynx.hybrid.service.IResourceService
    public final void unRegisterConfig(String str) {
        C1562160qe3 c1562160qe3 = this.LIZIZ;
        if (c1562160qe3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfigHybrid");
        }
        c1562160qe3.LIZLLL.remove(str);
    }

    public C1562410qeS(Application application) {
        this.LIZLLL = application;
        C1562300qeH.LIZ.LIZJ = application;
    }

    @Override // com.bytedance.lynx.hybrid.service.IResourceService
    public final void cancel(C1563540qgH c1563540qgH) {
        Map<C1563540qgH, ResourceLoaderChain> map = C1562400qeR.LIZJ;
        ResourceLoaderChain resourceLoaderChain = (ResourceLoaderChain) ((LinkedHashMap) map).get(c1563540qgH);
        if (resourceLoaderChain != null) {
            resourceLoaderChain.LIZJ = true;
            IHybridResourceLoader iHybridResourceLoader = resourceLoaderChain.LIZLLL;
            if (iHybridResourceLoader != null) {
                iHybridResourceLoader.cancelLoad();
            }
        }
        map.remove(c1563540qgH);
    }

    @Override // com.bytedance.lynx.hybrid.service.IResourceService
    public final IResourceService copyAndModifyConfig(AbstractC1563550qgI abstractC1563550qgI) {
        C1562410qeS c1562410qeS = new C1562410qeS(this.LIZLLL);
        C1562160qe3 c1562160qe3 = this.LIZIZ;
        if (c1562160qe3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfigHybrid");
        }
        String str = c1562160qe3.LIZ;
        List<String> list = c1562160qe3.LIZIZ;
        new C1562160qe3(str, list, c1562160qe3.LIZJ, c1562160qe3.LIZLLL, c1562160qe3.LJ, c1562160qe3.LJFF, c1562160qe3.LJI, c1562160qe3.LJII, c1562160qe3.LJIIIIZZ, c1562160qe3.LJIIIZ, c1562160qe3.LJIIJ, c1562160qe3.LJIIJJI, c1562160qe3.LJIIL);
        CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        GeckoConfig.copy$default(c1562160qe3.LIZJ, null, null, false, false, 15, null);
        MapsKt__MapsKt.toMutableMap(c1562160qe3.LIZLLL);
        CollectionsKt___CollectionsKt.toMutableList((Collection) c1562160qe3.LJIIL);
        c1562410qeS.init(abstractC1563550qgI.LIZ());
        return c1562410qeS;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0qeP] */
    @Override // com.bytedance.lynx.hybrid.service.IResourceService
    public final void init(InterfaceC1562250qeC interfaceC1562250qeC) {
        if (!this.LIZJ.compareAndSet(false, true)) {
            C595820NIj.LIZIZ("init# service is already init", null, null, 6);
            return;
        }
        if ((interfaceC1562250qeC instanceof C1562160qe3) && interfaceC1562250qeC != null) {
            C1562160qe3 c1562160qe3 = (C1562160qe3) interfaceC1562250qeC;
            final C1562370qeO c1562370qeO = C1563460qg9.LIZ;
            int i = c1562160qe3.LJIIIIZZ;
            if (c1562370qeO.LIZ == null && i > 0) {
                c1562370qeO.LIZ = new LruCache<String, byte[]>(i) { // from class: X.0qeP
                    @Override // android.util.LruCache
                    public final int sizeOf(String str, byte[] bArr) {
                        byte[] bArr2 = bArr;
                        if (bArr2 != null) {
                            return bArr2.length;
                        }
                        return 0;
                    }

                    @Override // android.util.LruCache
                    public final void entryRemoved(boolean z, String str, byte[] bArr, byte[] bArr2) {
                        super.entryRemoved(z, str, bArr, bArr2);
                        if (bArr2 == null) {
                            FileObserver fileObserver = c1562370qeO.LIZJ.get(str);
                            if (fileObserver != null) {
                                fileObserver.stopWatching();
                            }
                            ConcurrentHashMap<String, FileObserver> concurrentHashMap = c1562370qeO.LIZJ;
                            if (concurrentHashMap != null) {
                                TypeIntrinsics.asMutableMap(concurrentHashMap).remove(str);
                                return;
                            }
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableMap<K, V>");
                        }
                    }
                };
            }
            C1562300qeH.LIZ.LIZIZ.put(this, c1562160qe3);
            this.LIZIZ = c1562160qe3;
            registerConfig(c1562160qe3.LIZJ.getAccessKey(), c1562160qe3.LIZJ);
            InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init globalConfig = ");
            sb.append(c1562160qe3);
            C595820NIj.LIZIZ(StringBuilderCache.release(sb), null, null, 6);
        }
    }

    @Override // com.bytedance.lynx.hybrid.service.IResourceService
    public final void unregisterCustomLoader(Class<? extends IHybridResourceLoader> cls, LoaderPriority loaderPriority) {
        int i = C1563090qfY.LIZIZ[loaderPriority.ordinal()];
        if (i != 1) {
            if (i == 2) {
                ((ArrayList) C1562400qeR.LIZIZ).remove(cls);
                return;
            }
            return;
        }
        ((ArrayList) C1562400qeR.LIZ).remove(cls);
    }

    @Override // com.bytedance.lynx.hybrid.service.IResourceService
    public final void registerCustomLoader(Class<? extends IHybridResourceLoader> cls, LoaderPriority loaderPriority) {
        int i = C1563090qfY.LIZ[loaderPriority.ordinal()];
        if (i != 1) {
            if (i == 2) {
                ArrayList arrayList = (ArrayList) C1562400qeR.LIZIZ;
                if (!arrayList.contains(cls)) {
                    arrayList.add(cls);
                    C1562880qfD.LIZ.put(cls, LoaderPriority.LOW);
                    return;
                }
                return;
            }
            return;
        }
        ArrayList arrayList2 = (ArrayList) C1562400qeR.LIZ;
        if (arrayList2.contains(cls)) {
            return;
        }
        arrayList2.add(cls);
        C1562880qfD.LIZ.put(cls, LoaderPriority.HIGH);
    }

    @Override // com.bytedance.lynx.hybrid.service.IResourceService
    public final void registerConfig(String str, GeckoConfig geckoConfig) {
        InterfaceC1562910qfG geckoDepender = geckoConfig.getGeckoDepender();
        if (geckoDepender == null) {
            Intrinsics.throwNpe();
        }
        geckoDepender.LIZ(this);
        C1562160qe3 c1562160qe3 = this.LIZIZ;
        if (c1562160qe3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfigHybrid");
        }
        c1562160qe3.LIZLLL.put(str, geckoConfig);
        if (geckoConfig.getNetworkImpl() == null) {
            if (geckoConfig.getLocalInfo().length() > 0) {
                C1562160qe3 c1562160qe32 = this.LIZIZ;
                if (c1562160qe32 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mConfigHybrid");
                }
                geckoConfig.setNetworkImpl(c1562160qe32.LJ);
                return;
            }
            C1562160qe3 c1562160qe33 = this.LIZIZ;
            if (c1562160qe33 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mConfigHybrid");
            }
            geckoConfig.setNetworkImpl(c1562160qe33.LJFF);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.lynx.hybrid.service.IResourceService
    public final ResourceInfo loadSync(final String str, final TaskConfig taskConfig) throws JSONException, IllegalAccessException, InstantiationException {
        InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadSync# url=");
        sb.append(str);
        sb.append(",taskConfig=");
        sb.append(taskConfig);
        C595820NIj.LIZIZ(StringBuilderCache.release(sb), null, null, 6);
        if (!this.LIZJ.get()) {
            C595820NIj.LIZIZ("call loadSync# but not init ", null, null, 6);
            return null;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        final JSONObject jSONObject = new JSONObject();
        final C1563330qfw c1563330qfw = new C1563330qfw();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("loadSync# url=");
        sb2.append(str);
        sb2.append(",taskConfig=");
        sb2.append(taskConfig);
        C595820NIj.LIZIZ(StringBuilderCache.release(sb2), null, null, 6);
        Uri srcUri = Uri.parse(str);
        Intrinsics.checkExpressionValueIsNotNull(srcUri, "srcUri");
        if (!srcUri.isHierarchical()) {
            return null;
        }
        String queryParameter = srcUri.getQueryParameter("disable_builtin");
        if (queryParameter != null) {
            taskConfig.setDisableAssetsLoader(Intrinsics.areEqual(queryParameter, ProfileManager.VERSION));
        }
        String queryParameter2 = srcUri.getQueryParameter("disable_offline");
        if (queryParameter2 != null) {
            taskConfig.setDisableOffline(Intrinsics.areEqual(queryParameter2, ProfileManager.VERSION));
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = null;
        C1562200qe7.LIZIZ.getClass();
        final C1563240qfn c1563240qfnLIZ = C1562200qe7.LIZ(false, jUptimeMillis, str, srcUri, taskConfig, this);
        c1563240qfnLIZ.LIZ.LJIILIIL = jSONObject;
        jSONObject.put("m_prepare", c1563330qfw.LIZ());
        GlobalResourceInterceptor.INSTANCE.getClass();
        GlobalResourceInterceptor.LIZIZ.onLoadStart(c1563240qfnLIZ.LIZ, c1563240qfnLIZ.LIZIZ);
        ResourceLoaderChain resourceLoaderChainLIZ = C1562510qec.LIZ(this, c1563240qfnLIZ);
        jSONObject.put("m_create_pipeline", c1563330qfw.LIZ());
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("loadSync# start load taskConfig=");
        sb3.append(taskConfig);
        sb3.append(",resInfo = ");
        sb3.append(c1563240qfnLIZ.LIZ);
        C595820NIj.LIZIZ(StringBuilderCache.release(sb3), null, null, 6);
        resourceLoaderChainLIZ.LIZ(c1563240qfnLIZ, new Function1<C1563240qfn, Unit>() { // from class: com.bytedance.lynx.hybrid.resource.ResourceLoader$loadSync$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v0, types: [T, com.bytedance.lynx.hybrid.resource.model.ResourceInfo] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C1563240qfn c1563240qfn) throws JSONException {
                String containerId;
                String str2;
                C1563240qfn c1563240qfn2 = c1563240qfn;
                Ref.ObjectRef objectRef2 = objectRef;
                ?? r1 = c1563240qfn2.LIZ;
                objectRef2.element = r1;
                if (r1 != 0) {
                    HybridContext hybridContext = taskConfig.getHybridContext();
                    if (hybridContext != null) {
                        str2 = hybridContext.LIZIZ;
                    } else {
                        str2 = null;
                    }
                    r1.LIZJ = str2;
                }
                ResourceInfo resourceInfo = (ResourceInfo) objectRef.element;
                if (resourceInfo != null) {
                    HybridContext hybridContext2 = taskConfig.getHybridContext();
                    if (hybridContext2 != null) {
                        containerId = hybridContext2.getContainerId();
                    } else {
                        containerId = null;
                    }
                    resourceInfo.LIZLLL = containerId;
                }
                jSONObject.put("m_resolve", c1563330qfw.LIZ());
                jSONObject.put("m_total", c1563330qfw.LIZIZ());
                Task.call(new CallableC1563120qfb(c1563240qfn2.LIZ, taskConfig), Task.BACKGROUND_EXECUTOR);
                C1562340qeL.LIZIZ(jSONObject, c1563240qfn2.LIZ, taskConfig, true);
                GlobalResourceInterceptor.INSTANCE.getClass();
                GlobalResourceInterceptor.LIZIZ.onLoadSuccess(c1563240qfn2.LIZ, c1563240qfnLIZ.LIZIZ);
                C1563240qfn c1563240qfn3 = c1563240qfnLIZ;
                ResourceInfo resourceInfo2 = c1563240qfn3.LIZ;
                if (resourceInfo2 != null) {
                    C1562400qeR.LIZ(c1563240qfn2, (C1562850qfA) resourceInfo2, c1563240qfn3.LIZIZ);
                    InterfaceC595830NIk interfaceC595830NIk2 = C595820NIj.LIZ;
                    String string = c1563240qfn2.LIZ.getPipelineStatus().toString();
                    Intrinsics.checkExpressionValueIsNotNull(string, "it.info.pipelineStatus.toString()");
                    C595820NIj.LIZIZ(string, null, null, 6);
                    return Unit.INSTANCE;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.lynx.hybrid.resource.RLResourceInfo");
            }
        }, new Function1<Throwable, Unit>() { // from class: com.bytedance.lynx.hybrid.resource.ResourceLoader$loadSync$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) throws JSONException {
                Throwable th2 = th;
                InterfaceC595830NIk interfaceC595830NIk2 = C595820NIj.LIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("loadSync: reject uri =");
                sb4.append(str);
                C595820NIj.LIZ(LogLevel.D, StringBuilderCache.release(sb4), "ResourceLoader");
                jSONObject.put("m_total", c1563330qfw.LIZIZ());
                ResourceInfo resourceInfo = c1563240qfnLIZ.LIZ;
                TaskConfig taskConfig2 = taskConfig;
                String message = th2.getMessage();
                if (message == null) {
                    message = "";
                }
                Task.call(new CallableC1563110qfa(resourceInfo, taskConfig2, message), Task.BACKGROUND_EXECUTOR);
                C1562340qeL.LIZIZ(jSONObject, c1563240qfnLIZ.LIZ, taskConfig, false);
                GlobalResourceInterceptor.INSTANCE.getClass();
                C1562790qf4 c1562790qf4 = GlobalResourceInterceptor.LIZIZ;
                C1563240qfn c1563240qfn = c1563240qfnLIZ;
                c1562790qf4.onLoadFailed(c1563240qfn.LIZ, c1563240qfn.LIZIZ, th2);
                String string = c1563240qfnLIZ.LIZ.getPipelineStatus().toString();
                Intrinsics.checkExpressionValueIsNotNull(string, "resourceLoadTask.info.pipelineStatus.toString()");
                C595820NIj.LIZIZ(string, null, null, 6);
                return Unit.INSTANCE;
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(c1563240qfnLIZ.LIZ.getPipelineStatus().toString(), "resourceLoadTask.info.pipelineStatus.toString()");
        String string = c1563240qfnLIZ.LIZ.getPipelineStatus().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "resourceLoadTask.info.pipelineStatus.toString()");
        C595820NIj.LIZIZ(string, null, null, 6);
        return (ResourceInfo) objectRef.element;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.0qgH, java.lang.Object] */
    @Override // com.bytedance.lynx.hybrid.service.IResourceService
    public final C1563540qgH loadAsync(String str, final TaskConfig taskConfig, final Function1<? super ResourceInfo, Unit> function1, final Function1<? super Throwable, Unit> function12) throws JSONException, IllegalAccessException, InstantiationException {
        Uri srcUri = Uri.parse(str);
        Intrinsics.checkExpressionValueIsNotNull(srcUri, "srcUri");
        final ?? r6 = new Object(srcUri) { // from class: X.0qgH
        };
        if (!this.LIZJ.get()) {
            C595820NIj.LIZIZ("call loadAsync# but not init ", null, null, 6);
            function12.invoke(new Throwable("resource loader service not init"));
            return r6;
        }
        C595820NIj.LIZIZ("loadAsync#begin", null, null, 6);
        long jUptimeMillis = SystemClock.uptimeMillis();
        final C1563330qfw c1563330qfw = new C1563330qfw();
        final JSONObject jSONObject = new JSONObject();
        if (!srcUri.isHierarchical()) {
            function12.invoke(new Throwable("is not hierarchical url"));
            return r6;
        }
        String queryParameter = srcUri.getQueryParameter("disable_builtin");
        if (queryParameter != null) {
            taskConfig.setDisableAssetsLoader(Intrinsics.areEqual(queryParameter, ProfileManager.VERSION));
        }
        String queryParameter2 = srcUri.getQueryParameter("disable_offline");
        if (queryParameter2 != null) {
            taskConfig.setDisableOffline(Intrinsics.areEqual(queryParameter2, ProfileManager.VERSION));
        }
        C1562200qe7.LIZIZ.getClass();
        final C1563240qfn c1563240qfnLIZ = C1562200qe7.LIZ(true, jUptimeMillis, str, srcUri, taskConfig, this);
        c1563240qfnLIZ.LIZ.LJIILIIL = jSONObject;
        jSONObject.put("m_prepare", c1563330qfw.LIZ());
        GlobalResourceInterceptor.INSTANCE.getClass();
        GlobalResourceInterceptor.LIZIZ.onLoadStart(c1563240qfnLIZ.LIZ, c1563240qfnLIZ.LIZIZ);
        ResourceLoaderChain resourceLoaderChainLIZ = C1562510qec.LIZ(this, c1563240qfnLIZ);
        jSONObject.put("m_create_pipeline", c1563330qfw.LIZ());
        resourceLoaderChainLIZ.LIZ(c1563240qfnLIZ, new Function1<C1563240qfn, Unit>() { // from class: com.bytedance.lynx.hybrid.resource.ResourceLoader$loadAsync$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C1563240qfn c1563240qfn) throws JSONException {
                String str2;
                String containerId;
                C1563240qfn c1563240qfn2 = c1563240qfn;
                C1562400qeR.LIZJ.remove(r6);
                jSONObject.put("m_resolve", c1563330qfw.LIZ());
                jSONObject.put("m_total", c1563330qfw.LIZIZ());
                TaskConfig taskConfig2 = taskConfig;
                Intrinsics.checkExpressionValueIsNotNull(c1563240qfnLIZ.LIZ.getPipelineStatus().toString(), "resourceLoadTask.info.pipelineStatus.toString()");
                taskConfig2.getClass();
                ResourceInfo resourceInfo = c1563240qfn2.LIZ;
                HybridContext hybridContext = taskConfig.getHybridContext();
                if (hybridContext != null) {
                    str2 = hybridContext.LIZIZ;
                } else {
                    str2 = null;
                }
                resourceInfo.LIZJ = str2;
                ResourceInfo resourceInfo2 = c1563240qfn2.LIZ;
                HybridContext hybridContext2 = taskConfig.getHybridContext();
                if (hybridContext2 != null) {
                    containerId = hybridContext2.getContainerId();
                } else {
                    containerId = null;
                }
                resourceInfo2.LIZLLL = containerId;
                function1.invoke(c1563240qfn2.LIZ);
                Task.call(new CallableC1563120qfb(c1563240qfn2.LIZ, taskConfig), Task.BACKGROUND_EXECUTOR);
                C1562340qeL.LIZIZ(jSONObject, c1563240qfn2.LIZ, taskConfig, true);
                GlobalResourceInterceptor.INSTANCE.getClass();
                GlobalResourceInterceptor.LIZIZ.onLoadSuccess(c1563240qfn2.LIZ, c1563240qfnLIZ.LIZIZ);
                C1563240qfn c1563240qfn3 = c1563240qfnLIZ;
                ResourceInfo resourceInfo3 = c1563240qfn3.LIZ;
                if (resourceInfo3 != null) {
                    C1562400qeR.LIZ(c1563240qfn2, (C1562850qfA) resourceInfo3, c1563240qfn3.LIZIZ);
                    InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
                    String string = c1563240qfn2.LIZ.getPipelineStatus().toString();
                    Intrinsics.checkExpressionValueIsNotNull(string, "it.info.pipelineStatus.toString()");
                    C595820NIj.LIZIZ(string, null, null, 6);
                    return Unit.INSTANCE;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.lynx.hybrid.resource.RLResourceInfo");
            }
        }, new Function1<Throwable, Unit>() { // from class: com.bytedance.lynx.hybrid.resource.ResourceLoader$loadAsync$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) throws JSONException {
                Throwable th2 = th;
                InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
                String string = c1563240qfnLIZ.LIZ.getPipelineStatus().toString();
                Intrinsics.checkExpressionValueIsNotNull(string, "resourceLoadTask.info.pipelineStatus.toString()");
                C595820NIj.LIZIZ(string, null, null, 6);
                jSONObject.put("m_total", c1563330qfw.LIZIZ());
                C1562400qeR.LIZJ.remove(r6);
                TaskConfig taskConfig2 = taskConfig;
                Intrinsics.checkExpressionValueIsNotNull(c1563240qfnLIZ.LIZ.getPipelineStatus().toString(), "resourceLoadTask.info.pipelineStatus.toString()");
                taskConfig2.getClass();
                function12.invoke(th2);
                ResourceInfo resourceInfo = c1563240qfnLIZ.LIZ;
                TaskConfig taskConfig3 = taskConfig;
                String message = th2.getMessage();
                if (message == null) {
                    message = "";
                }
                Task.call(new CallableC1563110qfa(resourceInfo, taskConfig3, message), Task.BACKGROUND_EXECUTOR);
                C1562340qeL.LIZIZ(jSONObject, c1563240qfnLIZ.LIZ, taskConfig, false);
                GlobalResourceInterceptor.INSTANCE.getClass();
                C1562790qf4 c1562790qf4 = GlobalResourceInterceptor.LIZIZ;
                C1563240qfn c1563240qfn = c1563240qfnLIZ;
                c1562790qf4.onLoadFailed(c1563240qfn.LIZ, c1563240qfn.LIZIZ, th2);
                return Unit.INSTANCE;
            }
        });
        C1562400qeR.LIZJ.put(r6, resourceLoaderChainLIZ);
        return r6;
    }
}
