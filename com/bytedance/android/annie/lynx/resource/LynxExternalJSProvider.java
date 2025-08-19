package com.bytedance.android.annie.lynx.resource;

import X.AbstractC1534390pvG;
import X.C1537540q0L;
import X.C1537930q0y;
import X.C1538010q16;
import X.InterfaceC1537800q0l;
import X.InterfaceC1537990q14;
import X.InterfaceC1538000q15;
import android.os.AsyncTask;
import android.webkit.WebResourceResponse;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.resource.AnnieResType;
import com.bytedance.android.annie.resource.ResourceLoaderHelper;
import com.bytedance.android.annie.service.resource.RequestConfig;
import com.lynx.tasm.provider.LynxResourceCallback;
import com.lynx.tasm.provider.LynxResourceProvider;
import com.lynx.tasm.provider.LynxResourceRequest;
import com.lynx.tasm.provider.LynxResourceResponse;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS254S0300000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LynxExternalJSProvider extends LynxResourceProvider<Object, byte[]> implements InterfaceC1538000q15 {
    public final C1538010q16 a;
    public volatile boolean b;
    public final ConcurrentHashMap<String, AbstractC1534390pvG> c;
    public InterfaceC1537990q14 d;

    @Override // X.InterfaceC1538000q15
    public final ConcurrentHashMap<String, AbstractC1534390pvG> LIZ() {
        return this.c;
    }

    public LynxExternalJSProvider(C1538010q16 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        this.c = new ConcurrentHashMap<>();
    }

    @Override // com.lynx.tasm.provider.LynxResourceProvider
    public final void request(final LynxResourceRequest<Object> request, final LynxResourceCallback<byte[]> callback) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.b) {
            return;
        }
        AsyncTaskHook.delegateExecutor(AsyncTask.THREAD_POOL_EXECUTOR).execute(new Runnable() { // from class: com.bytedance.android.annie.lynx.resource.LynxExternalJSProvider.request.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InputStream data;
                if (!LynxExternalJSProvider.this.a.LIZ) {
                    Boolean bool = C1537930q0y.LIZ;
                    C1537540q0L c1537540q0L = C1537540q0L.LIZ;
                    String url = request.getUrl();
                    Intrinsics.checkNotNullExpressionValue(url, "request.url");
                    WebResourceResponse webResourceResponseLoadResource = c1537540q0L.loadResource(url);
                    if (webResourceResponseLoadResource != null) {
                        data = webResourceResponseLoadResource.getData();
                    } else {
                        data = null;
                    }
                    byte[] bArrLIZ = C1537930q0y.LIZ(data);
                    if (bArrLIZ != null) {
                        callback.onResponse(LynxResourceResponse.success(bArrLIZ));
                        return;
                    }
                }
                LynxExternalJSProvider lynxExternalJSProvider = LynxExternalJSProvider.this;
                String url2 = request.getUrl();
                Intrinsics.checkNotNullExpressionValue(url2, "request.url");
                LynxExternalJSProvider lynxExternalJSProvider2 = LynxExternalJSProvider.this;
                boolean z = lynxExternalJSProvider2.a.LIZ;
                ALambdaS254S0300000_31 aLambdaS254S0300000_31 = new ALambdaS254S0300000_31(lynxExternalJSProvider2, (LynxExternalJSProvider) request, (LynxResourceRequest<Object>) callback, (LynxResourceCallback<byte[]>) 0);
                lynxExternalJSProvider.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                InterfaceC1537990q14 interfaceC1537990q14 = lynxExternalJSProvider.d;
                if (interfaceC1537990q14 != null) {
                    interfaceC1537990q14.LIZIZ(url2, AnnieResType.LYNX_CHILD_RESOURCE, IHybridComponent.HybridType.LYNX, linkedHashMap);
                }
                if (z) {
                    RequestConfig requestConfig = new RequestConfig(AnnieResType.LYNX_CHILD_RESOURCE);
                    requestConfig.LIZJ = ResourceLoaderHelper.LIZJ(IHybridComponent.HybridType.LYNX);
                    C1538010q16 c1538010q16 = lynxExternalJSProvider.a;
                    requestConfig.LJIIJJI = c1538010q16.LJ;
                    if (c1538010q16.LIZJ) {
                        requestConfig.LJII = c1538010q16.LIZLLL;
                    }
                    requestConfig.LIZ().putAll(linkedHashMap);
                    AbstractC1534390pvG abstractC1534390pvGLJI = ResourceLoaderHelper.LJI(url2, requestConfig, aLambdaS254S0300000_31);
                    if (abstractC1534390pvGLJI != null) {
                        lynxExternalJSProvider.c.put(url2, abstractC1534390pvGLJI);
                        return;
                    }
                    return;
                }
                AnnieResType resType = AnnieResType.LYNX_CHILD_RESOURCE;
                IHybridComponent.HybridType containerType = IHybridComponent.HybridType.LYNX;
                ResourceLoaderHelper resourceLoaderHelper = ResourceLoaderHelper.LIZ;
                Intrinsics.checkNotNullParameter(resType, "resType");
                Intrinsics.checkNotNullParameter(containerType, "containerType");
                InterfaceC1537800q0l interfaceC1537800q0l = (InterfaceC1537800q0l) Annie.LJIIIZ(InterfaceC1537800q0l.class, "host");
                RequestConfig requestConfig2 = new RequestConfig(resType);
                requestConfig2.LIZIZ = true;
                requestConfig2.LIZJ = ResourceLoaderHelper.LIZJ(containerType);
                requestConfig2.LIZ().putAll(linkedHashMap);
                AbstractC1534390pvG abstractC1534390pvGLJIJI = interfaceC1537800q0l.LJIJI(url2, requestConfig2, aLambdaS254S0300000_31);
                if (abstractC1534390pvGLJIJI == null) {
                    return;
                }
                lynxExternalJSProvider.c.put(url2, abstractC1534390pvGLJIJI);
            }
        });
    }
}
