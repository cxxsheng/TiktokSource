package X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.anniex.MultiLinkJsb2MethodFinder;
import com.bytedance.android.live.lynx.api.AbsJsb2MethodFinder;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.IDataConverter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.xml.transform.Transformer;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ogE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1486630ogE implements InterfaceC668390Q3m, InterfaceC21135817gf {
    public final AnnieXLynxView a;
    public final AnnieXLynxModel b;
    public InterfaceC1009640cGt c;
    public final AtomicBoolean d;
    public Disposable e;
    public Boolean f;
    public final MultiLinkJsb2MethodFinder g;
    public final IDataConverter h;
    public final boolean i;

    @Override // X.InterfaceC668390Q3m
    public final View GQ() {
        return this.a;
    }

    @Override // X.InterfaceC668390Q3m
    public final View getHybridView() {
        return this.a;
    }

    @Override // X.InterfaceC668390Q3m
    public final Boolean vM0() {
        return this.f;
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.d.get();
    }

    @Override // X.InterfaceC668390Q3m
    public final void FN() {
        ViewGroup viewGroup;
        ViewParent parent = this.a.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.a);
        }
    }

    @Override // X.InterfaceC668390Q3m
    public final void SX0() {
        if (C668520Q3z.LIZ.getValue().LIZIZ()) {
            this.c = null;
            this.a.setTag(R.id.ayd, null);
        }
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.e.dispose();
        if (this.d.getAndSet(true)) {
            return;
        }
        this.a.destroy();
    }

    @Override // X.InterfaceC668390Q3m
    public final void release() {
        if (C668520Q3z.LIZ.getValue().LIZIZ()) {
            SX0();
            FN();
        }
        dispose();
    }

    @Override // X.InterfaceC668390Q3m
    public final void Z90() {
        this.e.dispose();
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC654300Pej.class);
        if (objLJFF != null) {
            this.e = ((InterfaceC654300Pej) objLJFF).LIZ(this);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.live.kmp.aiolink.service.IAioLinkRegisterService");
    }

    @Override // X.InterfaceC668390Q3m
    public final void YN(long j) {
        this.a.markOpenTime(this.b, Long.valueOf(j));
    }

    @Override // X.InterfaceC668390Q3m
    public final void updateData(Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.a.updateData(TemplateData.fromMap(data));
    }

    @Override // X.InterfaceC668390Q3m
    public final void updateGlobalProps(Map<String, ? extends Object> map) {
        AnnieXLynxView annieXLynxView = this.a;
        TemplateData templateDataFromMap = TemplateData.fromMap(map);
        Intrinsics.checkNotNullExpressionValue(templateDataFromMap, "fromMap(...)");
        annieXLynxView.updateGlobalProps(templateDataFromMap);
    }

    @Override // X.InterfaceC21135817gf
    public final void LIZ(String eventName, final C21135317ga method) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(method, "method");
        AbsJsb2MethodFinder.registerMethod$default(this.g, eventName, new BaseStatefulMethod.Provider() { // from class: X.0Pn9
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return method;
            }
        }, (ContextProviderFactory) null, 4, (Object) null);
    }

    @Override // X.InterfaceC668390Q3m, X.InterfaceC21135817gf
    public final void sendJsEvent(String name, Object data) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            if (this.i && (data instanceof JsonObject)) {
                JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(data);
                Intrinsics.checkNotNull(jSONObjectAnyToJSONObject);
                LIZIZ(jSONObjectAnyToJSONObject, name);
                return;
            }
            LIZIZ(data, name);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.dyn.ann1.ann45", "senjse", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("AnnieXCardImpl_MultiLink", "sendJsEvent error", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.Object r9, java.lang.String r10) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof org.json.JSONObject
            if (r0 != 0) goto L73
            boolean r0 = r9 instanceof org.json.JSONArray
            if (r0 != 0) goto L73
            X.0ntm r0 = X.C1456590ntm.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/lang/Throwable"
            java.lang.String r5 = "realSendJsEvent"
            java.lang.String r4 = "c.b.a.l.liv1.pla4.dyn.ann1.ann45"
            if (r0 == 0) goto L3a
            org.json.JSONObject r3 = com.bytedance.fastgjson.FastJSONObject.anyToJSONObject(r9)     // Catch: java.lang.Throwable -> L26
            kotlin.Result.m1866constructorimpl(r3)     // Catch: java.lang.Throwable -> L26
            goto L31
        L26:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r3)
        L31:
            boolean r0 = kotlin.Result.m1873isSuccessimpl(r3)
            if (r0 == 0) goto L3a
            if (r3 != 0) goto L6c
            goto L3b
        L3a:
            r3 = 0
        L3b:
            com.bytedance.ies.web.jsbridge2.IDataConverter r0 = r8.h
            java.lang.String r2 = r0.toRawData(r9)
            java.lang.String r0 = "toRawData(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L4f
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L4f
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L4f
            goto L5a
        L4f:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r1)
        L5a:
            boolean r0 = kotlin.Result.m1873isSuccessimpl(r1)
            if (r0 == 0) goto L61
            r3 = r1
        L61:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r1)
            if (r0 == 0) goto L6c
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
        L6c:
            com.bytedance.android.anniex.ui.AnnieXLynxView r1 = r8.a
            r0 = 1
            r1.sendEvent(r10, r3, r0)
            return
        L73:
            com.bytedance.android.anniex.ui.AnnieXLynxView r1 = r8.a
            r0 = 1
            r1.sendEvent(r10, r9, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1486630ogE.LIZIZ(java.lang.Object, java.lang.String):void");
    }

    @Override // X.InterfaceC668390Q3m
    public final void registerMethod(String name, BaseStatefulMethod.Provider methodProvider) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(methodProvider, "methodProvider");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerMethod, name: ");
        sb.append(name);
        sb.append(", methodProvider: ");
        sb.append(methodProvider);
        sb.append(", contextProviderFactory: ");
        sb.append(this.a.LJIIL(ContextProviderFactory.class));
        ALogger.d("AnnieXCardImpl_MultiLink", StringBuilderCache.release(sb));
        this.g.registerMethod(name, methodProvider, (ContextProviderFactory) this.a.LJIIL(ContextProviderFactory.class));
    }

    @Override // X.InterfaceC668390Q3m
    public final void yp0(Map map, Map map2) {
        AnnieXLynxModel annieXLynxModelCopy$default;
        TemplateData templateDataFromMap;
        TemplateData templateDataFromMap2;
        if (map != null) {
            if (this.b.getTemplateData() != null) {
                TemplateData templateData = this.b.getTemplateData();
                if (templateData != null) {
                    templateData.updateData(map);
                }
                templateDataFromMap2 = this.b.getTemplateData();
            } else {
                templateDataFromMap2 = TemplateData.fromMap(map);
            }
            annieXLynxModelCopy$default = AnnieXLynxModel.copy$default(this.b, null, null, null, null, null, null, null, templateDataFromMap2, null, false, false, null, null, false, null, 32639, null);
        } else {
            annieXLynxModelCopy$default = this.b;
        }
        if (map2 != null) {
            if (this.b.getGlobalProps() != null) {
                TemplateData globalProps = this.b.getGlobalProps();
                if (globalProps != null) {
                    globalProps.updateData(map2);
                }
                templateDataFromMap = this.b.getGlobalProps();
            } else {
                templateDataFromMap = TemplateData.fromMap(map2);
            }
            annieXLynxModelCopy$default = AnnieXLynxModel.copy$default(annieXLynxModelCopy$default, null, null, null, templateDataFromMap, null, null, null, null, null, false, false, null, null, false, null, 32759, null);
        }
        this.a.load(annieXLynxModelCopy$default, null, new IAnnieXLifeCycle() { // from class: X.0cGs
            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onDataUpdated(AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onDataUpdated(this, annieXLynxView);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onFirstScreen(AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onFirstScreen(this, annieXLynxView);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onPageUpdate(AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onPageUpdate(this, annieXLynxView);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onScrollStart(LynxViewClient.ScrollInfo scrollInfo) {
                IAnnieXLifeCycle.DefaultImpls.onScrollStart(this, scrollInfo);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onScrollStop(LynxViewClient.ScrollInfo scrollInfo) {
                IAnnieXLifeCycle.DefaultImpls.onScrollStop(this, scrollInfo);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onTemplateBundleReady(TemplateBundle templateBundle) {
                IAnnieXLifeCycle.DefaultImpls.onTemplateBundleReady(this, templateBundle);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onTimingSetup(Map<String, Object> map3) {
                IAnnieXLifeCycle.DefaultImpls.onTimingSetup(this, map3);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final String shouldRedirectImageUrl(String str) {
                return IAnnieXLifeCycle.DefaultImpls.shouldRedirectImageUrl(this, str);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onRuntimeReady(AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onRuntimeReady(this, annieXLynxView);
                C1486630ogE c1486630ogE = this.a;
                c1486630ogE.f = Boolean.TRUE;
                InterfaceC1009640cGt interfaceC1009640cGt = c1486630ogE.c;
                if (interfaceC1009640cGt != null) {
                    interfaceC1009640cGt.onRuntimeReady(annieXLynxView);
                }
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
                IAnnieXLifeCycle.DefaultImpls.onFirstLoadPerfReady(this, annieXLynxView, jSONObject);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadFail(Uri uri, Throwable th) {
                IAnnieXLifeCycle.DefaultImpls.onLoadFail(this, uri, th);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onLoadUriSuccess(this, uri, annieXLynxView);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onPageStart(AnnieXLynxView annieXLynxView, String str) {
                IAnnieXLifeCycle.DefaultImpls.onPageStart(this, annieXLynxView, str);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onReceivedError(AnnieXLynxView annieXLynxView, String str) {
                IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, str);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onTemplateReady(String str, boolean z) {
                IAnnieXLifeCycle.DefaultImpls.onTemplateReady(this, str, z);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onUpdatePerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
                IAnnieXLifeCycle.DefaultImpls.onUpdatePerfReady(this, annieXLynxView, jSONObject);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onReceivedError(AnnieXLynxView annieXLynxView, LynxError lynxError) {
                IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, lynxError);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
                IAnnieXLifeCycle.DefaultImpls.onLoadFailed(this, annieXLynxView, str);
                C1486630ogE c1486630ogE = this.a;
                c1486630ogE.f = Boolean.FALSE;
                InterfaceC1009640cGt interfaceC1009640cGt = c1486630ogE.c;
                if (interfaceC1009640cGt != null) {
                    interfaceC1009640cGt.onLoadFailed(annieXLynxView, str);
                }
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadStart(Uri uri, AnnieXLynxView annieXLynxView) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                IAnnieXLifeCycle.DefaultImpls.onLoadStart(this, uri, annieXLynxView);
                InterfaceC1009640cGt interfaceC1009640cGt = this.a.c;
                if (interfaceC1009640cGt != null) {
                    interfaceC1009640cGt.onLoadStart(uri, annieXLynxView);
                }
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onModuleMethodInvoked(String str, String str2, int i) {
                IAnnieXLifeCycle.DefaultImpls.onModuleMethodInvoked(this, str, str2, i);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onTimingUpdate(Map<String, Object> map3, Map<String, Long> map4, String str) {
                IAnnieXLifeCycle.DefaultImpls.onTimingUpdate(this, map3, map4, str);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
                IAnnieXLifeCycle.DefaultImpls.loadImage(this, context, str, str2, f, f2, transformer, completionHandler);
            }
        });
    }

    public C1486630ogE(AnnieXLynxView annieXLynxView, AnnieXLynxModel lynxModel, C0QF0 c0qf0) {
        Intrinsics.checkNotNullParameter(annieXLynxView, "annieXLynxView");
        Intrinsics.checkNotNullParameter(lynxModel, "lynxModel");
        this.a = annieXLynxView;
        this.b = lynxModel;
        this.c = c0qf0;
        this.d = new AtomicBoolean(false);
        EmptyDisposable emptyDisposable = EmptyDisposable.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(emptyDisposable, "disposed(...)");
        this.e = emptyDisposable;
        this.f = Boolean.FALSE;
        MultiLinkJsb2MethodFinder multiLinkJsb2MethodFinder = new MultiLinkJsb2MethodFinder();
        this.g = multiLinkJsb2MethodFinder;
        this.h = ((InterfaceC1426770n7g) Annie.LJIIIZ(InterfaceC1426770n7g.class, "host")).LJJLIIIJJIZ();
        annieXLynxView.addCustomMethodFinder(multiLinkJsb2MethodFinder, 0);
        lynxModel.getSessionId();
        this.i = C668970Q5s.LJI().enableJsbTransferOpt();
    }
}
