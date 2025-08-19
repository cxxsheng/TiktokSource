package com.bytedance.android.annie.lynx.resource;

import X.AbstractC1534390pvG;
import X.C1482800oa3;
import X.C1482840oa7;
import X.C1532030prS;
import X.C1534400pvH;
import X.C1538010q16;
import X.InterfaceC1483110oaY;
import X.InterfaceC1537990q14;
import X.InterfaceC1538000q15;
import X.InterfaceC1538200q1P;
import android.net.Uri;
import android.os.AsyncTask;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.resource.AnnieResType;
import com.bytedance.android.annie.resource.ResourceLoaderHelper;
import com.bytedance.android.annie.service.preload.PreLoadUtils;
import com.bytedance.android.annie.service.resource.RequestConfig;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.provider.AbsTemplateProvider;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS113S1200000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class LynxTemplateProvider extends AbsTemplateProvider implements InterfaceC1538000q15 {
    public final C1538010q16 a;
    public volatile boolean b;
    public final ConcurrentHashMap<String, AbstractC1534390pvG> c;
    public final AbsTemplateProvider d;
    public InterfaceC1538200q1P e;
    public InterfaceC1537990q14 f;
    public String g;

    @Override // X.InterfaceC1538000q15
    public final ConcurrentHashMap<String, AbstractC1534390pvG> LIZ() {
        return this.c;
    }

    public LynxTemplateProvider(C1538010q16 config) {
        AbsTemplateProvider templateProvider;
        InterfaceC1483110oaY interfaceC1483110oaY;
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        this.c = new ConcurrentHashMap<>();
        if (!C1482800oa3.LIZIZ().LIZJ.LIZJ || (interfaceC1483110oaY = C1482840oa7.LIZ(config.LJFF).LJFF) == null || (templateProvider = interfaceC1483110oaY.provide()) == null) {
            templateProvider = LynxEnv.inst().getTemplateProvider();
            Intrinsics.checkNotNullExpressionValue(templateProvider, "inst().templateProvider");
        }
        this.d = templateProvider;
    }

    @Override // com.lynx.tasm.provider.AbsTemplateProvider
    public final void loadTemplate(String str, final AbsTemplateProvider.Callback callback) {
        Object objCreateFailure;
        String path;
        String url = str;
        Intrinsics.checkNotNullParameter(url, "url");
        InterfaceC1538200q1P interfaceC1538200q1P = this.e;
        if (interfaceC1538200q1P != null) {
            try {
                objCreateFailure = Uri.parse(url);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ann.ly.res2.lyn63", "gpat", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Uri uri = (Uri) objCreateFailure;
            if (uri == null || (path = uri.getPath()) == null) {
                path = "";
            }
            interfaceC1538200q1P.LIZ(url, path);
        }
        if (this.b) {
            InterfaceC1538200q1P interfaceC1538200q1P2 = this.e;
            if (interfaceC1538200q1P2 != null) {
                interfaceC1538200q1P2.LIZIZ(new C1532030prS(false, "cdn", 0L, false));
                return;
            }
            return;
        }
        if (!this.a.LIZ && AnnieConfigSettingKeys.OFFLINE_SWITCH.LIZ().booleanValue()) {
            this.d.loadTemplate(url, new AbsTemplateProvider.Callback() { // from class: X.0q12
                @Override // com.lynx.tasm.provider.AbsTemplateProvider.Callback
                public final void onFailed(String str2) {
                    AbsTemplateProvider.Callback callback2 = callback;
                    if (callback2 != null) {
                        callback2.onFailed(str2);
                    }
                }

                @Override // com.lynx.tasm.provider.AbsTemplateProvider.Callback
                public final void onSuccess(byte[] bArr) {
                    InterfaceC1538200q1P interfaceC1538200q1P3 = this.LIZ.e;
                    if (interfaceC1538200q1P3 != null) {
                        interfaceC1538200q1P3.LIZIZ(new C1532030prS(false, "unknown", 0L, false));
                    }
                    AbsTemplateProvider.Callback callback2 = callback;
                    if (callback2 != null) {
                        callback2.onSuccess(bArr);
                    }
                }
            });
            return;
        }
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC1537990q14 interfaceC1537990q14 = this.f;
        if (interfaceC1537990q14 != null) {
            interfaceC1537990q14.LIZIZ(url, AnnieResType.LYNX_TEMPLATE, IHybridComponent.HybridType.LYNX, linkedHashMap);
        }
        PreLoadUtils preLoadUtils = PreLoadUtils.LIZ;
        String str2 = this.g;
        preLoadUtils.getClass();
        final boolean zContains = CollectionsKt___CollectionsKt.contains(((C1534400pvH) PreLoadUtils.LIZIZ.getValue()).LIZIZ, str2);
        String str3 = this.g;
        if (str3 != null && !StringsKt__StringsKt.isBlank(str3) && zContains) {
            url = this.g;
            Intrinsics.checkNotNull(url);
        }
        Boolean boolLIZ = AnnieConfigSettingKeys.FOREST_LOAD_RESOURCE_IN_MAIN.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "FOREST_LOAD_RESOURCE_IN_MAIN.value");
        if (boolLIZ.booleanValue()) {
            LIZIZ(url, callback, true, linkedHashMap, zContains);
        } else {
            final String str4 = url;
            AsyncTaskHook.delegateExecutor(AsyncTask.THREAD_POOL_EXECUTOR).execute(new Runnable() { // from class: X.0q13
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZIZ(str4, callback, false, linkedHashMap, zContains);
                }
            });
        }
    }

    public final void LIZIZ(String str, AbsTemplateProvider.Callback callback, boolean z, Map<String, Object> map, boolean z2) {
        RequestConfig requestConfig = new RequestConfig(AnnieResType.LYNX_TEMPLATE);
        requestConfig.LIZJ = ResourceLoaderHelper.LIZJ(IHybridComponent.HybridType.LYNX);
        requestConfig.LJFF = z;
        requestConfig.LJI = z2;
        C1538010q16 c1538010q16 = this.a;
        requestConfig.LJIIJJI = c1538010q16.LJ;
        if (c1538010q16.LIZJ) {
            requestConfig.LJII = c1538010q16.LIZLLL;
        }
        requestConfig.LIZ().putAll(map);
        AbstractC1534390pvG abstractC1534390pvGLJI = ResourceLoaderHelper.LJI(str, requestConfig, new ALambdaS113S1200000_31(this, str, callback, 1));
        if (abstractC1534390pvGLJI != null) {
            this.c.put(str, abstractC1534390pvGLJI);
        }
    }
}
