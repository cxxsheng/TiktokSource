package X;

import X.C1562450qeW;
import X.InterfaceC1508420pFN;
import android.webkit.WebResourceResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.RequestOperation;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import com.bytedance.lynx.hybrid.param.HybridSchemaParam;
import com.bytedance.lynx.hybrid.resource.config.TaskConfig;
import com.bytedance.lynx.hybrid.resource.model.ResourceInfo;
import com.bytedance.lynx.hybrid.resource.model.ResourceType;
import com.bytedance.lynx.hybrid.service.IResourceService;
import com.bytedance.lynx.hybrid.webkit.WebKitInitParams;
import com.bytedance.pia.core.api.resource.LoadFrom;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0qeW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562450qeW implements C1G1A {
    public final InterfaceC1563890qgq a;
    public final C0W9I b;

    public static TaskConfig LIZJ(LoadFrom loadFrom) {
        TaskConfig taskConfig = new TaskConfig(0);
        int i = C1537860q0r.LIZ[loadFrom.ordinal()];
        if (i != 1) {
            if (i == 2) {
                taskConfig.LJ = true;
            }
        } else {
            taskConfig.setDisableOffline(true);
            taskConfig.setDisableAssetsLoader(true);
        }
        taskConfig.LJIILIIL = "web";
        return taskConfig;
    }

    public static C0WA2 LIZLLL(Response response) {
        LoadFrom loadFrom;
        if (response.isSucceed()) {
            if (response.getFrom() == ResourceFrom.CDN) {
                loadFrom = LoadFrom.Online;
            } else {
                loadFrom = LoadFrom.Offline;
            }
            WebResourceResponse webResourceResponseProvideWebResourceResponse = response.provideWebResourceResponse();
            if (webResourceResponseProvideWebResourceResponse != null) {
                return new C0WA2(webResourceResponseProvideWebResourceResponse, loadFrom);
            }
            return null;
        }
        return null;
    }

    public static C0WA2 LJ(ResourceInfo resourceInfo) {
        WebResourceResponse webResourceResponse;
        LoadFrom loadFrom;
        if (resourceInfo.getWebResourceResponse() == null && resourceInfo.LJI == ResourceType.DISK) {
            webResourceResponse = C1531550pqg.LIZIZ(resourceInfo.getFilePath());
        } else {
            webResourceResponse = resourceInfo.getWebResourceResponse();
        }
        if (webResourceResponse != null) {
            if (resourceInfo.getFrom() == com.bytedance.lynx.hybrid.resource.model.ResourceFrom.CDN) {
                loadFrom = LoadFrom.Online;
            } else {
                loadFrom = LoadFrom.Offline;
            }
            return new C0WA2(webResourceResponse, loadFrom);
        }
        return null;
    }

    public C1562450qeW(InterfaceC1563890qgq interfaceC1563890qgq, C0W9I c0w9i) {
        this.a = interfaceC1563890qgq;
        this.b = c0w9i;
    }

    @Override // X.C1G1A
    public final C0WAR LIZ(InterfaceC1526160phz interfaceC1526160phz, LoadFrom loadFrom) {
        Response responseExecute;
        InterfaceC1563890qgq interfaceC1563890qgq = this.a;
        if (interfaceC1563890qgq instanceof IResourceService) {
            String string = interfaceC1526160phz.getUrl().toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "request.url.toString()");
            ResourceInfo resourceInfoLoadSync = ((IResourceService) interfaceC1563890qgq).loadSync(string, LIZJ(loadFrom));
            if (resourceInfoLoadSync != null) {
                return LJ(resourceInfoLoadSync);
            }
            return null;
        }
        if (interfaceC1563890qgq instanceof C1562180qe5) {
            Pair<String, RequestParams> pairLJFF = LJFF(interfaceC1526160phz, loadFrom);
            C1562180qe5 c1562180qe5 = (C1562180qe5) this.a;
            String first = pairLJFF.getFirst();
            RequestParams second = pairLJFF.getSecond();
            second.LJIILLIIL = c1562180qe5.LIZJ;
            RequestOperation requestOperationCreateSyncRequest = c1562180qe5.LIZ.createSyncRequest(first, second);
            if (requestOperationCreateSyncRequest != null && (responseExecute = requestOperationCreateSyncRequest.execute()) != null) {
                return LIZLLL(responseExecute);
            }
            return null;
        }
        return null;
    }

    public final Pair<String, RequestParams> LJFF(InterfaceC1526160phz interfaceC1526160phz, LoadFrom loadFrom) {
        HybridSchemaParam hybridSchemaParam;
        String strLIZLLL;
        String string = interfaceC1526160phz.getUrl().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "url.toString()");
        WebKitInitParams webKitInitParams = this.b.LIZIZ;
        if (webKitInitParams != null) {
            hybridSchemaParam = webKitInitParams.LJFF;
        } else {
            hybridSchemaParam = null;
        }
        RequestParams requestParams = new RequestParams(Scene.WEB_CHILD_RESOURCE);
        int i = C1537860q0r.LIZIZ[loadFrom.ordinal()];
        if (i != 1) {
            if (i == 2) {
                requestParams.setDisableOffline(true);
            }
        } else {
            requestParams.setDisableCdn(true);
        }
        if (hybridSchemaParam != null && (!StringsKt__StringsKt.isBlank(hybridSchemaParam.getChannel())) && (!StringsKt__StringsKt.isBlank(hybridSchemaParam.getBundle())) && StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) hybridSchemaParam.getChannel(), false, 2, (Object) null) && StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) hybridSchemaParam.getBundle(), false, 2, (Object) null)) {
            C1562430qeU.LJII(requestParams, hybridSchemaParam);
            strLIZLLL = C1562430qeU.LIZJ(hybridSchemaParam, string, false);
        } else {
            strLIZLLL = C1562430qeU.LIZLLL(string, requestParams);
        }
        if (!Intrinsics.areEqual(strLIZLLL, string)) {
            requestParams.LIZIZ().put("resource_url", string);
        }
        return new Pair<>(strLIZLLL, requestParams);
    }

    @Override // X.C1G1A
    public final C1FSC LIZIZ(final InterfaceC1508420pFN interfaceC1508420pFN, final InterfaceC1508420pFN interfaceC1508420pFN2, final InterfaceC1526160phz interfaceC1526160phz, final LoadFrom loadFrom) {
        Object objCreateFailure;
        Object obj = null;
        try {
            InterfaceC1563890qgq interfaceC1563890qgq = this.a;
            if (interfaceC1563890qgq instanceof IResourceService) {
                String string = interfaceC1526160phz.getUrl().toString();
                Intrinsics.checkExpressionValueIsNotNull(string, "request.url.toString()");
                final C1563540qgH c1563540qgHLoadAsync = ((IResourceService) interfaceC1563890qgq).loadAsync(string, LIZJ(loadFrom), new Function1<ResourceInfo, Unit>() { // from class: com.bytedance.lynx.hybrid.webkit.pia.PiaResourceLoader$loadAsync$$inlined$runCatching$lambda$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ResourceInfo resourceInfo) {
                        InterfaceC1508420pFN interfaceC1508420pFN3 = interfaceC1508420pFN;
                        this.this$0.getClass();
                        interfaceC1508420pFN3.accept(C1562450qeW.LJ(resourceInfo));
                        return Unit.INSTANCE;
                    }
                }, new Function1<Throwable, Unit>() { // from class: com.bytedance.lynx.hybrid.webkit.pia.PiaResourceLoader$loadAsync$$inlined$runCatching$lambda$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        interfaceC1508420pFN2.accept(th);
                        return Unit.INSTANCE;
                    }
                });
                objCreateFailure = new C1FSC(this, interfaceC1526160phz, interfaceC1508420pFN, interfaceC1508420pFN2) { // from class: X.0qfT
                    public final /* synthetic */ C1562450qeW LIZJ;
                    public final /* synthetic */ InterfaceC1508420pFN LIZLLL;
                    public final /* synthetic */ InterfaceC1508420pFN LJ;

                    {
                        this.LIZLLL = interfaceC1508420pFN;
                        this.LJ = interfaceC1508420pFN2;
                    }

                    @Override // X.C1FSC
                    public final void release() {
                        ((IResourceService) this.LIZJ.a).cancel(this.LIZIZ);
                    }
                };
            } else if (interfaceC1563890qgq instanceof C1562180qe5) {
                Pair<String, RequestParams> pairLJFF = LJFF(interfaceC1526160phz, loadFrom);
                final RequestOperation requestOperationLIZIZ = ((C1562180qe5) this.a).LIZIZ(pairLJFF.getFirst(), pairLJFF.getSecond(), new Function1<Response, Unit>() { // from class: com.bytedance.lynx.hybrid.webkit.pia.PiaResourceLoader$loadAsync$$inlined$runCatching$lambda$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Response response) {
                        InterfaceC1508420pFN interfaceC1508420pFN3 = interfaceC1508420pFN;
                        this.this$0.getClass();
                        interfaceC1508420pFN3.accept(C1562450qeW.LIZLLL(response));
                        return Unit.INSTANCE;
                    }
                });
                objCreateFailure = new C1FSC() { // from class: X.0qg4
                    @Override // X.C1FSC
                    public final void release() {
                        RequestOperation requestOperation = requestOperationLIZIZ;
                        if (requestOperation != null) {
                            requestOperation.LIZ();
                        }
                    }
                };
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.hy.webkit.pi.PiaResourceLoader", "loas", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            interfaceC1508420pFN2.accept(thM1869exceptionOrNullimpl);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (C1FSC) obj;
    }
}
