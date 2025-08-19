package X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.android.live.lynx.api.AbsJsb2MethodFinder;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.revenue.service.hybrid.RevenueJsb2MethodFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.IDataConverter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.behavior.ImageInterceptor;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.xml.transform.Transformer;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0ogF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1486640ogF implements InterfaceC21093017Zl {
    public final AnnieXLynxView a;
    public final AnnieXLynxModel b;
    public final InterfaceC1009450cGa c;
    public final AtomicBoolean d;
    public final RevenueJsb2MethodFinder e;
    public final IDataConverter f;
    public final AnnieXLynxView g;
    public final String h;

    @Override // X.InterfaceC21093017Zl
    public final View Md() {
        return this.g;
    }

    @Override // X.InterfaceC21093017Zl
    public final String getContainerId() {
        return this.h;
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.d.get();
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        if (this.d.getAndSet(true)) {
            return;
        }
        this.a.destroy();
    }

    @Override // X.InterfaceC21093017Zl
    public final void updateData(Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.a.updateData(TemplateData.fromMap(data));
    }

    @Override // X.InterfaceC21093017Zl
    public final void updateGlobalProps(Map<String, ? extends Object> map) {
        AnnieXLynxView annieXLynxView = this.a;
        TemplateData templateDataFromMap = TemplateData.fromMap(map);
        Intrinsics.checkNotNullExpressionValue(templateDataFromMap, "fromMap(...)");
        annieXLynxView.updateGlobalProps(templateDataFromMap);
    }

    @Override // X.InterfaceC21093017Zl
    public final void updateScreenMetrics(int i, int i2) {
        this.a.updateScreenMetrics(i, i2);
    }

    @Override // X.InterfaceC21093017Zl
    public final void registerMethod(String name, BaseStatelessMethod<?, ?> method) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        AbsJsb2MethodFinder.registerMethod$default(this.e, name, method, (ContextProviderFactory) null, 4, (Object) null);
    }

    @Override // X.InterfaceC21093017Zl
    public final void registerMethod(String name, BaseStatefulMethod.Provider methodProvider) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(methodProvider, "methodProvider");
        if (new SSettingKey<Boolean>() { // from class: X.0OlS
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            this.e.registerMethod(name, methodProvider, (ContextProviderFactory) this.a.LJIIL(ContextProviderFactory.class));
        } else {
            AbsJsb2MethodFinder.registerMethod$default(this.e, name, methodProvider, (ContextProviderFactory) null, 4, (Object) null);
        }
    }

    @Override // X.InterfaceC21093017Zl
    public final void load(String str, Map<String, ? extends Object> map) {
        AnnieXLynxModel annieXLynxModelCopy$default;
        TemplateData templateDataFromMap;
        if (map != null) {
            if (this.b.getTemplateData() != null) {
                TemplateData templateData = this.b.getTemplateData();
                if (templateData != null) {
                    templateData.updateData(map);
                }
                templateDataFromMap = this.b.getTemplateData();
            } else {
                templateDataFromMap = TemplateData.fromMap(map);
            }
            annieXLynxModelCopy$default = AnnieXLynxModel.copy$default(this.b, null, null, null, null, null, null, null, templateDataFromMap, null, false, false, null, null, false, null, 32639, null);
        } else {
            annieXLynxModelCopy$default = this.b;
        }
        this.a.load(annieXLynxModelCopy$default, null, new IAnnieXLifeCycle() { // from class: X.0cGZ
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
            public final void onTimingSetup(Map<String, Object> map2) {
                IAnnieXLifeCycle.DefaultImpls.onTimingSetup(this, map2);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final String shouldRedirectImageUrl(String str2) {
                return IAnnieXLifeCycle.DefaultImpls.shouldRedirectImageUrl(this, str2);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onRuntimeReady(AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onRuntimeReady(this, annieXLynxView);
                this.a.c.onRuntimeReady();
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
            public final void onPageStart(AnnieXLynxView annieXLynxView, String str2) {
                IAnnieXLifeCycle.DefaultImpls.onPageStart(this, annieXLynxView, str2);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onReceivedError(AnnieXLynxView annieXLynxView, String str2) {
                IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, str2);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onTemplateReady(String str2, boolean z) {
                IAnnieXLifeCycle.DefaultImpls.onTemplateReady(this, str2, z);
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
            public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str2) {
                IAnnieXLifeCycle.DefaultImpls.onLoadFailed(this, annieXLynxView, str2);
                this.a.c.onLoadFailed(annieXLynxView, str2);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadStart(Uri uri, AnnieXLynxView annieXLynxView) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                IAnnieXLifeCycle.DefaultImpls.onLoadStart(this, uri, annieXLynxView);
                this.a.c.onLoadStart(uri, annieXLynxView);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onModuleMethodInvoked(String str2, String str3, int i) {
                IAnnieXLifeCycle.DefaultImpls.onModuleMethodInvoked(this, str2, str3, i);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onTimingUpdate(Map<String, Object> map2, Map<String, Long> map3, String str2) {
                IAnnieXLifeCycle.DefaultImpls.onTimingUpdate(this, map2, map3, str2);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void loadImage(Context context, String str2, String str3, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
                IAnnieXLifeCycle.DefaultImpls.loadImage(this, context, str2, str3, f, f2, transformer, completionHandler);
            }
        });
    }

    @Override // X.InterfaceC21093017Zl
    public final void sendJsEvent(String name, Object data) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(data, "data");
        if (!(data instanceof JSONObject) && !(data instanceof JSONArray)) {
            if (C1456590ntm.LIZ.getValue().booleanValue()) {
                JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(data);
                if (jSONObjectAnyToJSONObject == null) {
                    jSONObjectAnyToJSONObject = new JSONObject();
                }
                this.a.sendEvent(name, jSONObjectAnyToJSONObject, true);
                return;
            }
            String rawData = this.f.toRawData(data);
            Intrinsics.checkNotNullExpressionValue(rawData, "toRawData(...)");
            AnnieXLynxView annieXLynxView = this.a;
            try {
                objCreateFailure = new JSONObject(rawData);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.rev1.se.hy.ann45", "senjse", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure) || objCreateFailure == null) {
                objCreateFailure = new JSONObject();
            }
            annieXLynxView.sendEvent(name, objCreateFailure, true);
            return;
        }
        this.a.sendEvent(name, data, true);
    }

    public C1486640ogF(AnnieXLynxView annieXLynxView, AnnieXLynxModel lynxModel, C1486560og7 annieXLifeCycle) {
        Intrinsics.checkNotNullParameter(annieXLynxView, "annieXLynxView");
        Intrinsics.checkNotNullParameter(lynxModel, "lynxModel");
        Intrinsics.checkNotNullParameter(annieXLifeCycle, "annieXLifeCycle");
        this.a = annieXLynxView;
        this.b = lynxModel;
        this.c = annieXLifeCycle;
        this.d = new AtomicBoolean(false);
        RevenueJsb2MethodFinder revenueJsb2MethodFinder = new RevenueJsb2MethodFinder();
        this.e = revenueJsb2MethodFinder;
        this.f = ((InterfaceC1426770n7g) Annie.LJIIIZ(InterfaceC1426770n7g.class, "host")).LJJLIIIJJIZ();
        annieXLynxView.addCustomMethodFinder(revenueJsb2MethodFinder, 0);
        this.g = annieXLynxView;
        this.h = lynxModel.getSessionId();
    }
}
