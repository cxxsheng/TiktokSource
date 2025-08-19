package X;

import android.net.Uri;
import android.os.AsyncTask;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.resource.AnnieResType;
import com.bytedance.android.annie.resource.ResourceLoaderHelper;
import com.bytedance.android.annie.service.resource.RequestConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.component.DynamicComponentFetcher;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS113S1200000_31;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q0w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1537910q0w implements InterfaceC1538000q15, DynamicComponentFetcher {
    public final C1538010q16 a;
    public volatile boolean b;
    public final DynamicComponentFetcher c;
    public final ConcurrentHashMap<String, AbstractC1534390pvG> d;
    public InterfaceC1537990q14 e;
    public final Map<String, ? extends DynamicComponentFetcher> f;

    @Override // X.InterfaceC1538000q15
    public final ConcurrentHashMap<String, AbstractC1534390pvG> LIZ() {
        return this.d;
    }

    public C1537910q0w(C1538010q16 config) {
        DynamicComponentFetcher dynamicComponentFetcherProvide;
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        InterfaceC1483100oaX interfaceC1483100oaX = C1482840oa7.LIZ(config.LJFF).LJI;
        if (interfaceC1483100oaX != null) {
            dynamicComponentFetcherProvide = interfaceC1483100oaX.provide();
        } else {
            dynamicComponentFetcherProvide = null;
        }
        this.c = dynamicComponentFetcherProvide;
        this.d = new ConcurrentHashMap<>();
        InterfaceC2083307zA interfaceC2083307zA = C1486310ofi.LIZ().LJII;
        this.f = interfaceC2083307zA != null ? interfaceC2083307zA.provide() : null;
    }

    public final void LIZIZ(final String str, final DynamicComponentFetcher.LoadedHandler loadedHandler) {
        if (str != null) {
            if (this.a.LIZ) {
                AsyncTaskHook.delegateExecutor(AsyncTask.THREAD_POOL_EXECUTOR).execute(new Runnable() { // from class: X.0q0v
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1537910q0w c1537910q0w = this.a;
                        String str2 = str;
                        DynamicComponentFetcher.LoadedHandler loadedHandler2 = loadedHandler;
                        c1537910q0w.getClass();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        InterfaceC1537990q14 interfaceC1537990q14 = c1537910q0w.e;
                        if (interfaceC1537990q14 != null) {
                            interfaceC1537990q14.LIZIZ(str2, AnnieResType.COMPONENT, IHybridComponent.HybridType.LYNX, linkedHashMap);
                        }
                        RequestConfig requestConfig = new RequestConfig(AnnieResType.LYNX_CHILD_RESOURCE);
                        requestConfig.LIZJ = ResourceLoaderHelper.LIZJ(IHybridComponent.HybridType.LYNX);
                        C1538010q16 c1538010q16 = c1537910q0w.a;
                        requestConfig.LJIIJJI = c1538010q16.LJ;
                        if (c1538010q16.LIZJ) {
                            requestConfig.LJII = c1538010q16.LIZLLL;
                        }
                        requestConfig.LIZ().putAll(linkedHashMap);
                        AbstractC1534390pvG abstractC1534390pvGLJI = ResourceLoaderHelper.LJI(str2, requestConfig, new ALambdaS113S1200000_31(c1537910q0w, str2, loadedHandler2, 0));
                        if (abstractC1534390pvGLJI != null) {
                            c1537910q0w.d.put(str2, abstractC1534390pvGLJI);
                        } else {
                            if (loadedHandler2 == null) {
                                return;
                            }
                            loadedHandler2.onComponentLoaded(null, new Throwable("gecko loader is null"));
                        }
                    }
                });
                return;
            }
            DynamicComponentFetcher dynamicComponentFetcher = this.c;
            if (dynamicComponentFetcher != null) {
                dynamicComponentFetcher.loadDynamicComponent(str, loadedHandler);
                return;
            } else {
                if (loadedHandler == null) {
                    return;
                }
                loadedHandler.onComponentLoaded(null, new Throwable("provider is null"));
                return;
            }
        }
        if (loadedHandler == null) {
            return;
        }
        loadedHandler.onComponentLoaded(null, new Throwable("url is null"));
    }

    @Override // com.lynx.tasm.component.DynamicComponentFetcher
    public final void loadDynamicComponent(final String str, final DynamicComponentFetcher.LoadedHandler loadedHandler) {
        Map<String, ? extends DynamicComponentFetcher> map;
        Unit unit;
        if (this.b) {
            return;
        }
        if (str != null && str.length() != 0 && (map = this.f) != null && !map.isEmpty()) {
            try {
                String queryParameter = Uri.parse(str).getQueryParameter("res_biz_name");
                if (queryParameter != null && queryParameter.length() != 0) {
                    Map<String, ? extends DynamicComponentFetcher> map2 = this.f;
                    if (map2 != null) {
                        for (Map.Entry<String, ? extends DynamicComponentFetcher> entry : map2.entrySet()) {
                            if (Intrinsics.areEqual(entry.getKey(), queryParameter)) {
                                entry.getValue().loadDynamicComponent(str, new DynamicComponentFetcher.LoadedHandler() { // from class: X.0q17
                                    @Override // com.lynx.tasm.component.DynamicComponentFetcher.LoadedHandler
                                    public final void onComponentLoaded(byte[] bArr, Throwable th) {
                                        if (th == null && bArr != null && bArr.length != 0) {
                                            DynamicComponentFetcher.LoadedHandler loadedHandler2 = loadedHandler;
                                            if (loadedHandler2 != null) {
                                                loadedHandler2.onComponentLoaded(bArr, th);
                                                return;
                                            }
                                            return;
                                        }
                                        this.LIZ.LIZIZ(str, loadedHandler);
                                    }
                                });
                                return;
                            }
                        }
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    Result.m1866constructorimpl(unit);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ann.ly.res2.lyn133", "prbbizint16", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        LIZIZ(str, loadedHandler);
    }
}
