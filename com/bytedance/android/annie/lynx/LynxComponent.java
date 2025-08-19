package com.bytedance.android.annie.lynx;

import X.C0XNK;
import X.C1077710e2g;
import X.C1439530nSG;
import X.C1482800oa3;
import X.C1483490obA;
import X.C1486240ofb;
import X.C1486310ofi;
import X.C1519970pY0;
import X.C1521380paH;
import X.C1530490poy;
import X.C1531470pqY;
import X.C1532030prS;
import X.C1537540q0L;
import X.C1537910q0w;
import X.C1537920q0x;
import X.C1537930q0y;
import X.C1537960q11;
import X.C1538010q16;
import X.C1538050q1A;
import X.C1538100q1F;
import X.C1538380q1h;
import X.C1538420q1l;
import X.C1538550q1y;
import X.C1539540q3Z;
import X.C2399231IpK;
import X.C592060N3x;
import X.InterfaceC1423030n1e;
import X.InterfaceC1482610oZk;
import X.InterfaceC1483180oaf;
import X.InterfaceC1483570obI;
import X.InterfaceC1483590obK;
import X.InterfaceC1483720obX;
import X.InterfaceC1483760obb;
import X.InterfaceC1527470pk6;
import X.InterfaceC1527570pkG;
import X.InterfaceC1536790pz8;
import X.InterfaceC1537800q0l;
import X.InterfaceC1538090q1E;
import X.InterfaceC1538200q1P;
import X.InterfaceC1538210q1Q;
import X.InterfaceC1538220q1R;
import X.InterfaceC712802jb;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Trace;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.WebResourceResponse;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.resource.AnnieResType;
import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.android.annie.card.base.BaseHybridComponent;
import com.bytedance.android.annie.lynx.LynxComponent;
import com.bytedance.android.annie.lynx.bridge.AnnieLynxBridgeModule;
import com.bytedance.android.annie.lynx.resource.LynxExternalJSProvider;
import com.bytedance.android.annie.lynx.resource.LynxTemplateProvider;
import com.bytedance.android.annie.lynx.resource.VerifyTemplateType;
import com.bytedance.android.annie.resource.ResourceLoaderHelper;
import com.bytedance.android.annie.scheme.vo.refactor.CardParamVoNew;
import com.bytedance.android.annie.scheme.vo.refactor.PageType;
import com.bytedance.android.annie.service.AnnieNGServiceCenter;
import com.bytedance.android.annie.service.latch.ILatchService;
import com.bytedance.android.annie.service.resource.RequestConfig;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.crash.Npth;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.bytedance.ies.xelement.api.IXSyncResourceLoader;
import com.bytedance.ies.xelement.api.XResourceLoadInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.coremedia.iso.boxes.PerformerBox;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxPerfMetric;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewBuilder;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.lynx.tasm.provider.LynxResourceCallback;
import com.lynx.tasm.provider.LynxResourceProvider;
import com.lynx.tasm.provider.LynxResourceRequest;
import com.lynx.tasm.provider.LynxResourceResponse;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import javax.xml.transform.Transformer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class LynxComponent extends BaseHybridComponent implements ViewTreeObserver.OnPreDrawListener {
    public static final C1486240ofb Companion = new C1486240ofb();
    public final C1537910q0w dynamicComponentProvider;
    public final LynxExternalJSProvider externalJsProvider;
    public final HashMap<String, C1531470pqY> imageCache;
    public final C1538100q1F intercept;
    public final C1538010q16 loaderConfig;
    public final C1538380q1h mAnnieContext;
    public C1521380paH mBridgeImpl;
    public CardParamVoNew mCardParamVoNew;
    public final Context mContext;
    public volatile C2399231IpK mGlobalPropsParams;
    public final InterfaceC1538090q1E mInitializeLifecycle;
    public boolean mIsOffline;
    public final JSBridgeManager mJSBridgeManager;
    public final ConcurrentLinkedQueue<C1538050q1A> mLifecycleCallbacks;
    public final C1519970pY0 mLynxJsBridgeListenerProxy;
    public final LynxView mLynxView;
    public int mPresetWidth;
    public final InterfaceC1483590obK monitorProvider;
    public final LynxTemplateProvider templateProvider;
    public final Lazy tryFixViewSizeOnPreDraw$delegate;
    public final Lazy useForestLoadImg$delegate;
    public final C1537920q0x xResourceLoader;

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent, com.bytedance.android.annie.api.card.IHybridComponent
    public /* bridge */ /* synthetic */ boolean canGoBack() {
        return false;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void close() {
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent, com.bytedance.android.annie.api.card.IHybridComponent
    public /* bridge */ /* synthetic */ Map getExtraPerfInfo() {
        return null;
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent, com.bytedance.android.annie.api.card.IHybridComponent
    public /* bridge */ /* synthetic */ void goBack() {
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent
    public boolean isAnnieXComponent() {
        return false;
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent
    public void onPause() {
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        return com_bytedance_android_annie_lynx_LynxComponent_com_ss_android_ugc_aweme_lancet_OnPreDrawLancet_onPreDraw(this);
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent
    public void onResume() {
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent, com.bytedance.android.annie.api.card.IHybridComponent
    public void setOnScrollChangeListener(IHybridComponent.IOnScrollChangeListener l) {
        Intrinsics.checkNotNullParameter(l, "l");
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent, X.InterfaceC1486820ogX
    public /* bridge */ /* synthetic */ void setRadius(float f) {
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent, X.InterfaceC1486820ogX
    public /* bridge */ /* synthetic */ void setRadius(float f, float f2, float f3, float f4) {
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent
    public JSBridgeManager getJSBridgeManger() {
        return this.mJSBridgeManager;
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent
    public View getView() {
        return this.mLynxView;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public IHybridComponent.HybridType hybridType() {
        return IHybridComponent.HybridType.LYNX;
    }

    private final Pair<Integer, Integer> getViewPort() {
        return getRealPair();
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent, com.bytedance.android.annie.api.card.IHybridComponent
    public void addOnPreDrawListener() {
        realAddOnPreDrawListener(this.mLynxView);
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public String getBizKey() {
        return this.mAnnieContext.getBizKey();
    }

    public final class AnnieLynxViewClient extends LynxViewClient {
        @Override // com.lynx.tasm.LynxViewClient
        public void onLynxViewAndJSRuntimeDestroy() {
            super.onLynxViewAndJSRuntimeDestroy();
            LynxComponent.this.mJSBridgeManager.release();
        }

        @Override // com.lynx.tasm.LynxViewClient
        public void onPageUpdate() {
            super.onPageUpdate();
            LynxComponent lynxComponent = LynxComponent.this;
            Iterator<C1538050q1A> it = lynxComponent.mLifecycleCallbacks.iterator();
            while (it.hasNext()) {
                C1538050q1A next = it.next();
                LynxView lynxView = lynxComponent.mLynxView;
                next.getClass();
                Intrinsics.checkNotNullParameter(lynxView, "lynxView");
            }
        }

        @Override // com.lynx.tasm.LynxViewClient
        public void onUpdateDataWithoutChange() {
            super.onUpdateDataWithoutChange();
            LynxComponent lynxComponent = LynxComponent.this;
            Iterator<C1538050q1A> it = lynxComponent.mLifecycleCallbacks.iterator();
            while (it.hasNext()) {
                C1538050q1A next = it.next();
                LynxView lynxView = lynxComponent.mLynxView;
                next.getClass();
                Intrinsics.checkNotNullParameter(lynxView, "lynxView");
            }
        }

        @Override // com.lynx.tasm.LynxViewClient
        public void onFirstScreen() {
            super.onFirstScreen();
            LynxComponent lynxComponent = LynxComponent.this;
            Iterator<C1538050q1A> it = lynxComponent.mLifecycleCallbacks.iterator();
            while (it.hasNext()) {
                it.next().LJIIIIZZ(lynxComponent.mLynxView);
            }
            C1538420q1l c1538420q1l = LynxComponent.this.mAnnieContext.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("===onFirstScreen: ");
            String url = LynxComponent.this.getUrl();
            if (url == null) {
                url = "empty";
            }
            sb.append(url);
            sb.append("===");
            c1538420q1l.LJFF("LynxComponent", "on_first_screen", StringBuilderCache.release(sb));
        }

        @Override // com.lynx.tasm.LynxViewClient
        public void onLoadSuccess() {
            super.onLoadSuccess();
            LynxComponent lynxComponent = LynxComponent.this;
            Iterator<C1538050q1A> it = lynxComponent.mLifecycleCallbacks.iterator();
            while (it.hasNext()) {
                it.next().LJIIJ(lynxComponent.mLynxView);
            }
            C1538420q1l c1538420q1l = LynxComponent.this.mAnnieContext.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("===onLoadSuccess: ");
            String url = LynxComponent.this.getUrl();
            if (url == null) {
                url = "empty";
            }
            sb.append(url);
            sb.append("===");
            c1538420q1l.LJFF("LynxComponent", "on_load_success", StringBuilderCache.release(sb));
        }

        @Override // com.lynx.tasm.LynxViewClient
        public void onRuntimeReady() {
            super.onRuntimeReady();
            LynxComponent lynxComponent = LynxComponent.this;
            Iterator<C1538050q1A> it = lynxComponent.mLifecycleCallbacks.iterator();
            while (it.hasNext()) {
                it.next().onPageFinished(lynxComponent.mLynxView, lynxComponent.getUrl());
            }
            C1538420q1l c1538420q1l = LynxComponent.this.mAnnieContext.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("===onRuntimeReady: ");
            String url = LynxComponent.this.getUrl();
            if (url == null) {
                url = "empty";
            }
            sb.append(url);
            sb.append("===");
            c1538420q1l.LJFF("LynxComponent", "on_runtime_ready", StringBuilderCache.release(sb));
        }

        public AnnieLynxViewClient() {
        }

        @Override // com.lynx.tasm.LynxViewClient
        public void onScrollStart(LynxViewClient.ScrollInfo scrollInfo) {
            super.onScrollStart(scrollInfo);
            LynxComponent lynxComponent = LynxComponent.this;
            Iterator<C1538050q1A> it = lynxComponent.mLifecycleCallbacks.iterator();
            while (it.hasNext()) {
                it.next().LJIILIIL(lynxComponent.mLynxView, scrollInfo);
            }
        }

        @Override // com.lynx.tasm.LynxViewClient
        public void onScrollStop(LynxViewClient.ScrollInfo scrollInfo) {
            super.onScrollStop(scrollInfo);
            LynxComponent lynxComponent = LynxComponent.this;
            Iterator<C1538050q1A> it = lynxComponent.mLifecycleCallbacks.iterator();
            while (it.hasNext()) {
                it.next().LJIILJJIL(lynxComponent.mLynxView, scrollInfo);
            }
        }

        @Override // com.lynx.tasm.LynxViewClient
        public void onLoadFailed(String str) {
            super.onLoadFailed(str);
            LynxComponent lynxComponent = LynxComponent.this;
            Iterator<C1538050q1A> it = lynxComponent.mLifecycleCallbacks.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ(lynxComponent.mLynxView, null, str);
            }
            C1538420q1l c1538420q1l = LynxComponent.this.mAnnieContext.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("===onLoadFailed: ");
            String url = LynxComponent.this.getUrl();
            if (url == null) {
                url = "empty";
            }
            sb.append(url);
            sb.append("  error: ");
            sb.append(str);
            sb.append("===");
            c1538420q1l.LJFF("LynxComponent", "on_load_failed", StringBuilderCache.release(sb));
        }

        @Override // com.lynx.tasm.LynxViewClient
        public void onPageStart(String str) {
            super.onPageStart(str);
            LynxComponent lynxComponent = LynxComponent.this;
            Iterator<C1538050q1A> it = lynxComponent.mLifecycleCallbacks.iterator();
            while (it.hasNext()) {
                it.next().LJ(lynxComponent.mLynxView, str, null, lynxComponent.mIsOffline);
            }
            C1538420q1l c1538420q1l = LynxComponent.this.mAnnieContext.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("===onPageStart: ");
            sb.append(str);
            sb.append("===");
            c1538420q1l.LJFF("LynxComponent", "on_page_start", StringBuilderCache.release(sb));
        }

        @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.LynxBackgroundRuntimeClient
        public void onReceivedError(LynxError lynxError) {
            Object objValueOf;
            String msg;
            super.onReceivedError(lynxError);
            LynxComponent lynxComponent = LynxComponent.this;
            Iterator<C1538050q1A> it = lynxComponent.mLifecycleCallbacks.iterator();
            while (it.hasNext()) {
                it.next().LJIIL(lynxComponent.mLynxView, lynxError);
            }
            C1538420q1l c1538420q1l = LynxComponent.this.mAnnieContext.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onReceivedError, errorCode: ");
            String str = "";
            if (lynxError == null) {
                objValueOf = "";
            } else {
                objValueOf = Integer.valueOf(lynxError.getErrorCode());
            }
            sb.append(objValueOf);
            sb.append(", msg: ");
            if (lynxError != null && (msg = lynxError.getMsg()) != null) {
                str = msg;
            }
            sb.append(str);
            c1538420q1l.LJFF("LynxComponent", "on_received_error", StringBuilderCache.release(sb));
        }

        @Override // com.lynx.tasm.LynxViewClient
        public void onTimingSetup(Map<String, Object> map) {
            Long lValueOf;
            super.onTimingSetup(map);
            if (C1482800oa3.LIZIZ().LIZ.LIZ && map != null) {
                LynxComponent lynxComponent = LynxComponent.this;
                HashMap map2 = (HashMap) map.get("setup_timing");
                Object obj = null;
                if (map2 != null) {
                    obj = map2.get("draw_end");
                }
                Long l = (Long) obj;
                Bundle bundle = lynxComponent.mAnnieContext.getBundle();
                if (bundle != null && (lValueOf = Long.valueOf(bundle.getLong("open_time"))) != null && l != null) {
                    C1538420q1l c1538420q1l = lynxComponent.mAnnieContext.LIZLLL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("===onTimingSetup====full_time: ");
                    sb.append(l.longValue() - lValueOf.longValue());
                    c1538420q1l.LJ("livesdk_live_container_timing", StringBuilderCache.release(sb));
                }
            }
        }

        @Override // com.lynx.tasm.LynxViewClient
        public void onUpdatePerfReady(LynxPerfMetric lynxPerfMetric) {
            super.onUpdatePerfReady(lynxPerfMetric);
            LynxComponent lynxComponent = LynxComponent.this;
            Iterator<C1538050q1A> it = lynxComponent.mLifecycleCallbacks.iterator();
            while (it.hasNext()) {
                C1538050q1A next = it.next();
                LynxView lynxView = lynxComponent.mLynxView;
                next.getClass();
                Intrinsics.checkNotNullParameter(lynxView, "lynxView");
            }
            C1538420q1l c1538420q1l = LynxComponent.this.mAnnieContext.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("===onUpdatePerfReady: ");
            String url = LynxComponent.this.getUrl();
            if (url == null) {
                url = "empty";
            }
            sb.append(url);
            sb.append("===");
            c1538420q1l.LJFF("LynxComponent", "on_update_perf_ready", StringBuilderCache.release(sb));
        }

        @Override // com.lynx.tasm.LynxViewClient
        public void onFirstLoadPerfReady(LynxPerfMetric lynxPerfMetric) throws JSONException {
            Boolean boolLIZ = AnnieConfigSettingKeys.SEND_LYNX_PERF_EVENT.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ, "SEND_LYNX_PERF_EVENT.value");
            if (boolLIZ.booleanValue()) {
                LynxComponent.this.sendJsEvent(PerformerBox.TYPE, MapsKt__MapsKt.mapOf(TuplesKt.to("perfBaseTimeStamp", String.valueOf(System.currentTimeMillis())), TuplesKt.to(PerformerBox.TYPE, lynxPerfMetric)));
            }
            super.onFirstLoadPerfReady(lynxPerfMetric);
            LynxComponent lynxComponent = LynxComponent.this;
            Iterator<C1538050q1A> it = lynxComponent.mLifecycleCallbacks.iterator();
            while (it.hasNext()) {
                C1538050q1A next = it.next();
                LynxView lynxView = lynxComponent.mLynxView;
                next.getClass();
                Intrinsics.checkNotNullParameter(lynxView, "lynxView");
            }
            C1538420q1l c1538420q1l = LynxComponent.this.mAnnieContext.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("===onFirstLoadPerfReady: ");
            String url = LynxComponent.this.getUrl();
            if (url == null) {
                url = "empty";
            }
            sb.append(url);
            sb.append("===");
            c1538420q1l.LJ("LynxComponent", StringBuilderCache.release(sb));
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x009b A[PHI: r3
          0x009b: PHI (r3v2 X.0pqY) = (r3v1 X.0pqY), (r3v3 X.0pqY) binds: [B:16:0x0069, B:23:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.behavior.ImageInterceptor
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.String shouldRedirectImageUrl(java.lang.String r11) {
            /*
                r10 = this;
                if (r11 != 0) goto L7
                java.lang.String r0 = super.shouldRedirectImageUrl(r11)
                return r0
            L7:
                com.bytedance.android.annie.lynx.LynxComponent r1 = com.bytedance.android.annie.lynx.LynxComponent.this
                X.0q16 r0 = r1.loaderConfig
                boolean r0 = r0.LIZ
                r7 = 1
                r2 = 0
                r6 = 0
                if (r0 == 0) goto Lce
                java.lang.Boolean r1 = r1.getUseForestLoadImg()
                java.lang.String r0 = "useForestLoadImg"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                boolean r0 = r1.booleanValue()
                if (r0 == 0) goto Lce
                java.lang.String r1 = "http"
                r0 = 2
                boolean r0 = kotlin.text.StringsKt.startsWith$default(r11, r1, r6, r0, r2)
                if (r0 == 0) goto Lce
                java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
                r5.<init>()
                com.bytedance.android.annie.lynx.LynxComponent r0 = com.bytedance.android.annie.lynx.LynxComponent.this
                X.0q1F r0 = r0.intercept
                com.bytedance.android.annie.api.resource.AnnieResType r9 = com.bytedance.android.annie.api.resource.AnnieResType.LYNX_IMAGE
                com.bytedance.android.annie.api.card.IHybridComponent$HybridType r8 = com.bytedance.android.annie.api.card.IHybridComponent.HybridType.LYNX
                r0.LIZIZ(r11, r9, r8, r5)
                com.bytedance.android.annie.service.preload.PreLoadUtils r0 = com.bytedance.android.annie.service.preload.PreLoadUtils.LIZ
                r0.getClass()
                kotlin.Lazy r0 = com.bytedance.android.annie.service.preload.PreLoadUtils.LIZIZ
                java.lang.Object r0 = r0.getValue()
                X.0pvH r0 = (X.C1534400pvH) r0
                java.util.LinkedHashSet<java.lang.String> r0 = r0.LIZIZ
                boolean r4 = kotlin.collections.CollectionsKt.contains(r0, r11)
                if (r4 != 0) goto L5f
                com.bytedance.android.annie.lynx.LynxComponent r1 = com.bytedance.android.annie.lynx.LynxComponent.this
                java.lang.Class<X.0q0l> r0 = X.InterfaceC1537800q0l.class
                X.02Xl r0 = r1.getService(r0)
                X.0q0l r0 = (X.InterfaceC1537800q0l) r0
                boolean r0 = r0.LJJLJLI(r11)
                if (r0 == 0) goto Lc3
            L5f:
                com.bytedance.android.annie.lynx.LynxComponent r0 = com.bytedance.android.annie.lynx.LynxComponent.this
                java.util.HashMap<java.lang.String, X.0pqY> r0 = r0.imageCache
                java.lang.Object r3 = r0.get(r11)
                X.0pqY r3 = (X.C1531470pqY) r3
                if (r3 != 0) goto L9b
                com.bytedance.android.annie.service.resource.RequestConfig r2 = new com.bytedance.android.annie.service.resource.RequestConfig
                r2.<init>(r9)
                com.bytedance.android.annie.lynx.LynxComponent r1 = com.bytedance.android.annie.lynx.LynxComponent.this
                boolean r0 = com.bytedance.android.annie.resource.ResourceLoaderHelper.LIZJ(r8)
                r2.LIZJ = r0
                r2.LIZLLL = r7
                r2.LJI = r4
                r2.LJ = r6
                java.util.Map r0 = r2.LIZ()
                r0.putAll(r5)
                X.0q16 r1 = r1.loaderConfig
                boolean r0 = r1.LIZJ
                if (r0 == 0) goto L8f
                java.lang.String r0 = r1.LIZLLL
                r2.LJII = r0
            L8f:
                X.0pvG r0 = com.bytedance.android.annie.resource.ResourceLoaderHelper.LJII(r11, r2)
                if (r0 == 0) goto Lc3
                X.0pqX r3 = r0.LIZIZ()
                if (r3 == 0) goto Lc3
            L9b:
                com.bytedance.android.annie.lynx.LynxComponent r2 = com.bytedance.android.annie.lynx.LynxComponent.this
                java.lang.String r0 = r3.LIZ
                if (r0 == 0) goto Lc8
                boolean r0 = kotlin.text.StringsKt.isBlank(r0)
                if (r0 != 0) goto Lc8
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "file://"
                r1.append(r0)
                java.lang.String r0 = r3.LIZ
                r1.append(r0)
                java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                java.util.HashMap<java.lang.String, X.0pqY> r0 = r2.imageCache
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                r0.put(r1, r3)
                if (r1 != 0) goto Lc7
            Lc3:
                java.lang.String r1 = com.bytedance.android.annie.resource.ResourceLoaderHelper.LIZ(r11)
            Lc7:
                return r1
            Lc8:
                java.util.HashMap<java.lang.String, X.0pqY> r0 = r2.imageCache
                r0.put(r11, r3)
                goto Lc3
            Lce:
                X.0q0L r0 = X.C1537540q0L.LIZ
                java.lang.String r1 = r0.LJJIJIIJI(r11)
                if (r1 == 0) goto Le2
                boolean r0 = kotlin.text.StringsKt.isBlank(r1)
                if (r0 == 0) goto Le0
                java.lang.String r1 = super.shouldRedirectImageUrl(r11)
            Le0:
                if (r1 != 0) goto Lc7
            Le2:
                java.lang.String r1 = super.shouldRedirectImageUrl(r11)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.lynx.LynxComponent.AnnieLynxViewClient.shouldRedirectImageUrl(java.lang.String):java.lang.String");
        }

        @Override // com.lynx.tasm.LynxViewClient
        public void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
            Long lValueOf;
            super.onTimingUpdate(map, map2, str);
            if (C1482800oa3.LIZIZ().LIZ.LIZ && map2 != null) {
                LynxComponent lynxComponent = LynxComponent.this;
                Long l = map2.get("draw_end");
                Bundle bundle = lynxComponent.mAnnieContext.getBundle();
                if (bundle != null && (lValueOf = Long.valueOf(bundle.getLong("open_time"))) != null && l != null) {
                    C1538420q1l c1538420q1l = lynxComponent.mAnnieContext.LIZLLL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("===onTimingUpdate====full_time: ");
                    sb.append(l.longValue() - lValueOf.longValue());
                    c1538420q1l.LJ("livesdk_live_container_timing", StringBuilderCache.release(sb));
                }
            }
        }

        @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.behavior.ImageInterceptor
        public void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler handler) {
            CloseableReference<CloseableBitmap> closeableReferenceLIZIZ;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(handler, "handler");
            if (str2 == null) {
                return;
            }
            if (!StringsKt__StringsJVMKt.startsWith$default(str2, "http", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str2, "file", false, 2, null)) {
                return;
            }
            C1531470pqY c1531470pqY = LynxComponent.this.imageCache.get(str2);
            if (c1531470pqY != null) {
                closeableReferenceLIZIZ = c1531470pqY.LIZIZ();
                if (closeableReferenceLIZIZ == null) {
                }
                handler.imageLoadCompletion(closeableReferenceLIZIZ, null);
            }
            closeableReferenceLIZIZ = null;
            C1538420q1l c1538420q1l = LynxComponent.this.mAnnieContext.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preload image failed url: ");
            sb.append(str2);
            c1538420q1l.LJ("LynxComponent", StringBuilderCache.release(sb));
            handler.imageLoadCompletion(closeableReferenceLIZIZ, null);
        }
    }

    private final boolean enableViewZoom() {
        CardParamVoNew cardParamVoNew = this.mCardParamVoNew;
        if (cardParamVoNew == null || !cardParamVoNew.LJJIZ()) {
            return false;
        }
        return true;
    }

    private final Boolean getTryFixViewSizeOnPreDraw() {
        return (Boolean) this.tryFixViewSizeOnPreDraw$delegate.getValue();
    }

    public final String getUrl() {
        CardParamVoNew cardParamVoNew = this.mCardParamVoNew;
        if (cardParamVoNew != null) {
            return cardParamVoNew.getUrl();
        }
        return null;
    }

    public final Boolean getUseForestLoadImg() {
        return (Boolean) this.useForestLoadImg$delegate.getValue();
    }

    private final String getForestSessionID() {
        String strLJJJI;
        CardParamVoNew cardParamVoNew = this.mCardParamVoNew;
        if (cardParamVoNew != null && (strLJJJI = cardParamVoNew.LJJJI()) != null) {
            if (StringsKt__StringsKt.isBlank(strLJJJI)) {
                String strContainerId = containerId();
                if (strContainerId != null) {
                    return strContainerId;
                }
            } else {
                return strLJJJI;
            }
        }
        return containerId();
    }

    private final String getSchema() {
        CardParamVoNew cardParamVoNew = this.mCardParamVoNew;
        if (cardParamVoNew != null) {
            String strLJIIJ = cardParamVoNew.LJIIJ();
            if (strLJIIJ == null) {
                String url = cardParamVoNew.getUrl();
                if (url == null) {
                    return "";
                }
                return url;
            }
            return strLJIIJ;
        }
        return null;
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent, com.bytedance.android.annie.api.card.IHybridComponent
    public void hide() throws JSONException {
        super.hide();
        sendJsEvent("viewDisappeared", new JSONObject());
        this.mLynxView.onEnterBackground();
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent, com.bytedance.android.annie.api.card.IHybridComponent
    public boolean isPopup() {
        PageType pageTypeLJJJJJ;
        CardParamVoNew cardParamVoNew = this.mCardParamVoNew;
        if (cardParamVoNew != null) {
            pageTypeLJJJJJ = cardParamVoNew.LJJJJJ();
        } else {
            pageTypeLJJJJJ = null;
        }
        if (pageTypeLJJJJJ == PageType.POPUP) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent, com.bytedance.android.annie.api.card.IHybridComponent
    public void show() throws JSONException {
        super.show();
        sendJsEvent("viewAppeared", new JSONObject());
        this.mLynxView.onEnterForeground();
    }

    private final void initTemplateProviderCallback() {
        LynxTemplateProvider lynxTemplateProvider = this.templateProvider;
        InterfaceC1538200q1P interfaceC1538200q1P = new InterfaceC1538200q1P() { // from class: X.0ptt
            @Override // X.InterfaceC1538200q1P
            public final void LIZIZ(C1532030prS resourceInfo) {
                Intrinsics.checkNotNullParameter(resourceInfo, "resourceInfo");
                boolean z = resourceInfo.LIZ;
                LynxComponent lynxComponent = this.LIZ;
                if (lynxComponent.mIsOffline != z) {
                    lynxComponent.updateGlobalProps(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(BuiltinFetcher.BUILTIN_DIR, Integer.valueOf(z ? 1 : 0))));
                    this.LIZ.mIsOffline = z;
                }
                LynxComponent lynxComponent2 = this.LIZ;
                Iterator<C1538050q1A> it = lynxComponent2.mLifecycleCallbacks.iterator();
                while (it.hasNext()) {
                    it.next().onTemplateLoaded(lynxComponent2.mLynxView, resourceInfo.LIZ);
                }
                LynxComponent lynxComponent3 = this.LIZ;
                Iterator<C1538050q1A> it2 = lynxComponent3.mLifecycleCallbacks.iterator();
                while (it2.hasNext()) {
                    it2.next().LJII(lynxComponent3.mLynxView, resourceInfo);
                }
            }

            @Override // X.InterfaceC1538200q1P
            public final void LIZ(String url, String path) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(path, "path");
                LynxComponent lynxComponent = this.LIZ;
                Iterator<C1538050q1A> it = lynxComponent.mLifecycleCallbacks.iterator();
                while (it.hasNext()) {
                    it.next().LIZ(lynxComponent.mLynxView, url, path);
                }
            }

            @Override // X.InterfaceC1538200q1P
            public final void LIZJ(int i, int i2, String type, String path) {
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(path, "path");
                Iterator<C1538050q1A> it = this.LIZ.mLifecycleCallbacks.iterator();
                while (it.hasNext()) {
                    it.next().LJIILL(i, i2, type, path);
                }
            }
        };
        lynxTemplateProvider.getClass();
        lynxTemplateProvider.e = interfaceC1538200q1P;
        C1538420q1l c1538420q1l = this.mAnnieContext.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===initTemplateProviderCallback: ");
        String url = getUrl();
        if (url == null) {
            url = "empty";
        }
        sb.append(url);
        sb.append("===");
        c1538420q1l.LJ("LynxComponent", StringBuilderCache.release(sb));
    }

    private final boolean enableAdapterFontScale() {
        String strLJJIJLIJ;
        String url;
        CardParamVoNew cardParamVoNew = this.mCardParamVoNew;
        String strLJJIJLIJ2 = null;
        if (cardParamVoNew != null) {
            strLJJIJLIJ = cardParamVoNew.LJJIJLIJ();
        } else {
            strLJJIJLIJ = null;
        }
        if (Intrinsics.areEqual(strLJJIJLIJ, ProfileManager.VERSION)) {
            return true;
        }
        CardParamVoNew cardParamVoNew2 = this.mCardParamVoNew;
        if (cardParamVoNew2 != null) {
            strLJJIJLIJ2 = cardParamVoNew2.LJJIJLIJ();
        }
        if (Intrinsics.areEqual(strLJJIJLIJ2, "") && (url = getUrl()) != null) {
            if (AnnieConfigSettingKeys.LYNX_FONT_SCALE_PAGE_LIST.LIZ().contains(StringsKt__StringsKt.split$default((CharSequence) url, new String[]{"?"}, false, 0, 6, (Object) null).get(0))) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final kotlin.Pair<java.lang.Integer, java.lang.Integer> getRealPair() {
        /*
            r5 = this;
            com.bytedance.android.annie.scheme.vo.refactor.CardParamVoNew r0 = r5.mCardParamVoNew
            r4 = 0
            if (r0 == 0) goto L32
            boolean r1 = r0.LJJJJLL()
            r0 = 1
            if (r1 != r0) goto L32
        Lc:
            r3 = 1073741824(0x40000000, float:2.0)
            if (r0 == 0) goto L34
            kotlin.Pair r2 = new kotlin.Pair
            int r0 = r5.mPresetWidth
            if (r0 > 0) goto L1a
            int r0 = X.C1539540q3Z.LJI()
        L1a:
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r3)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = X.C1539540q3Z.LJFF()
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r3)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.<init>(r1, r0)
            return r2
        L32:
            r0 = 0
            goto Lc
        L34:
            kotlin.Pair r2 = new kotlin.Pair
            int r0 = r5.mPresetWidth
            if (r0 > 0) goto L3e
            int r0 = X.C1539540q3Z.LJI()
        L3e:
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r3)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r4, r4)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.<init>(r1, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.lynx.LynxComponent.getRealPair():kotlin.Pair");
    }

    public boolean com_bytedance_android_annie_lynx_LynxComponent__onPreDraw$___twin___() {
        if (this.mLynxView.getWidth() == 0 && this.mLynxView.getHeight() == 0) {
            Boolean tryFixViewSizeOnPreDraw = getTryFixViewSizeOnPreDraw();
            Intrinsics.checkNotNullExpressionValue(tryFixViewSizeOnPreDraw, "tryFixViewSizeOnPreDraw");
            if (tryFixViewSizeOnPreDraw.booleanValue()) {
                return true;
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.mLynxView.getViewTreeObserver(), this);
        Boolean boolLIZ = AnnieConfigSettingKeys.ANNIE_OPEN_PRE_DRAW_FOR_LYNX.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "ANNIE_OPEN_PRE_DRAW_FOR_LYNX.value");
        if (boolLIZ.booleanValue()) {
            this.mLynxView.updateScreenMetrics(C1539540q3Z.LJI(), C1539540q3Z.LJFF());
        } else {
            LynxView lynxView = this.mLynxView;
            lynxView.updateScreenMetrics(lynxView.getWidth(), this.mLynxView.getHeight());
        }
        this.mLynxView.requestLayout();
        return true;
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent, com.bytedance.android.annie.api.card.IHybridComponent
    public void release() {
        this.imageCache.clear();
        super.release();
        Iterator<C1538050q1A> it = this.mLifecycleCallbacks.iterator();
        while (it.hasNext()) {
            it.next().onRelease();
        }
        this.mLynxView.destroy();
        this.mJSBridgeManager.unRegisterForService();
        LynxTemplateProvider lynxTemplateProvider = this.templateProvider;
        lynxTemplateProvider.b = true;
        C1538010q16 c1538010q16 = lynxTemplateProvider.a;
        if (c1538010q16.LIZJ) {
            String containerId = c1538010q16.LIZLLL;
            ResourceLoaderHelper resourceLoaderHelper = ResourceLoaderHelper.LIZ;
            Intrinsics.checkNotNullParameter(containerId, "containerId");
            ((InterfaceC1537800q0l) Annie.LJIIIZ(InterfaceC1537800q0l.class, "host")).closeSession(containerId);
        }
        C1537960q11.LIZ(lynxTemplateProvider);
        C1537910q0w c1537910q0w = this.dynamicComponentProvider;
        c1537910q0w.b = true;
        C1537960q11.LIZ(c1537910q0w);
        LynxExternalJSProvider lynxExternalJSProvider = this.externalJsProvider;
        lynxExternalJSProvider.b = true;
        C1537960q11.LIZ(lynxExternalJSProvider);
    }

    private final void preLynxViewCreate() {
        InterfaceC1483180oaf interfaceC1483180oaf;
        registerLifecycleCallback(this.mInitializeLifecycle);
        Iterator<T> it = this.monitorProvider.LIZJ().iterator();
        while (it.hasNext()) {
            registerLifecycleCallback((InterfaceC1538090q1E) it.next());
        }
        boolean zHasInited = LynxEnv.inst().hasInited();
        Iterator<C1538050q1A> it2 = this.mLifecycleCallbacks.iterator();
        while (it2.hasNext()) {
            it2.next().onBeforeLynxEnvInitialize(!zHasInited);
        }
        if (!zHasInited && (interfaceC1483180oaf = C1486310ofi.LIZ().LIZIZ) != null) {
            interfaceC1483180oaf.init();
        }
        Iterator<C1538050q1A> it3 = this.mLifecycleCallbacks.iterator();
        while (it3.hasNext()) {
            it3.next().onLynxEnvInitialized();
        }
        C1538420q1l c1538420q1l = this.mAnnieContext.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===preLynxViewCreate: ");
        String url = getUrl();
        if (url == null) {
            url = "empty";
        }
        sb.append(url);
        sb.append("===");
        c1538420q1l.LJFF("LynxComponent", "pre_create_view", StringBuilderCache.release(sb));
    }

    private final LynxView createLynxViewAndBridge() {
        Object objCreateFailure;
        String strLJIILL;
        boolean z;
        int i;
        String strLJIIJ;
        String asString;
        String asString2;
        int iIntValue;
        String asString3;
        String asString4;
        String url;
        InterfaceC1538210q1Q interfaceC1538210q1Q;
        String asString5;
        Integer intOrNull;
        float f;
        InterfaceC1536790pz8 interfaceC1536790pz8;
        List<InterfaceC1527470pk6> listLLJJIII;
        C1538420q1l c1538420q1l = this.mAnnieContext.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===createLynxViewAndBridge: ");
        String url2 = getUrl();
        String str = "empty";
        if (url2 == null) {
            url2 = "empty";
        }
        sb.append(url2);
        sb.append("===");
        c1538420q1l.LJFF("LynxComponent", "create_component_view", StringBuilderCache.release(sb));
        JsonObject queryItem = getQueryItem(getSchema());
        try {
            C1521380paH c1521380paH = new C1521380paH(this.mContext, this.mLifecycleCallbacks, getSchema(), this.mAnnieContext, new ALambdaS862S0100000_31(this, 23));
            Iterator<C1538050q1A> it = this.mLifecycleCallbacks.iterator();
            while (it.hasNext()) {
                it.next().onBeforeJsbRegister();
            }
            String url3 = getUrl();
            String str2 = "";
            if (url3 == null) {
                url3 = "";
            }
            CardParamVoNew cardParamVoNew = this.mCardParamVoNew;
            if (cardParamVoNew == null || (strLJIILL = cardParamVoNew.LJIILL()) == null) {
                strLJIILL = "all";
            }
            this.mJSBridgeManager.LIZIZ(this, this.mContext, c1521380paH, CollectionsKt__CollectionsJVMKt.listOf(this.mLynxJsBridgeListenerProxy), url3, strLJIILL);
            Iterator<C1538050q1A> it2 = this.mLifecycleCallbacks.iterator();
            while (it2.hasNext()) {
                it2.next().onJsbRegistered();
            }
            this.mBridgeImpl = c1521380paH;
            LynxViewBuilder lynxViewBuilderBuilder = LynxView.builder();
            Intrinsics.checkNotNullExpressionValue(lynxViewBuilderBuilder, "this");
            bindLynxModule(lynxViewBuilderBuilder);
            InterfaceC1483720obX interfaceC1483720obX = this.mAnnieContext.LIZ;
            if ((interfaceC1483720obX instanceof InterfaceC1536790pz8) && (interfaceC1536790pz8 = (InterfaceC1536790pz8) interfaceC1483720obX) != null && (listLLJJIII = interfaceC1536790pz8.LLJJIII()) != null) {
                for (InterfaceC1527470pk6 interfaceC1527470pk6 : listLLJJIII) {
                    lynxViewBuilderBuilder.registerModule(interfaceC1527470pk6.getName(), interfaceC1527470pk6.LIZ(), interfaceC1527470pk6.getParams());
                }
            }
            CardParamVoNew cardParamVoNew2 = this.mCardParamVoNew;
            if (cardParamVoNew2 != null && cardParamVoNew2.LJJIJ()) {
                z = true;
            } else {
                z = false;
            }
            lynxViewBuilderBuilder.setEnableCreateViewAsync(z);
            InterfaceC1483570obI interfaceC1483570obI = C1486310ofi.LIZ().LIZ;
            if (interfaceC1483570obI != null) {
                lynxViewBuilderBuilder.addBehaviors(interfaceC1483570obI.provide());
                InterfaceC1527570pkG interfaceC1527570pkG = (InterfaceC1527570pkG) getService(InterfaceC1527570pkG.class);
                String url4 = getUrl();
                if (url4 != null) {
                    for (Object obj : interfaceC1527570pkG.LJJII(this.mContext, url4)) {
                        if (obj instanceof Behavior) {
                            lynxViewBuilderBuilder.addBehavior((Behavior) obj);
                            C1538420q1l c1538420q1l2 = this.mAnnieContext.LIZLLL;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("add new behavior, name is ");
                            sb2.append(obj);
                            sb2.append(", url is ");
                            sb2.append(url4);
                            c1538420q1l2.LJ("LynxComponent", StringBuilderCache.release(sb2));
                        }
                    }
                }
            }
            List<Behavior> listLLIIII = ((InterfaceC1527570pkG) getService(InterfaceC1527570pkG.class)).LLIIII(this.mContext, this.xResourceLoader);
            if (listLLIIII != null) {
                for (Behavior behavior : listLLIIII) {
                    lynxViewBuilderBuilder.addBehavior(behavior);
                    C1538420q1l c1538420q1l3 = this.mAnnieContext.LIZLLL;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("add new behavior, name is ");
                    sb3.append(behavior);
                    c1538420q1l3.LJ("LynxComponent", StringBuilderCache.release(sb3));
                }
            }
            Pair<Integer, Integer> viewPort = getViewPort();
            lynxViewBuilderBuilder.setPresetMeasuredSpec(viewPort.getFirst().intValue(), viewPort.getSecond().intValue());
            CardParamVoNew cardParamVoNew3 = this.mCardParamVoNew;
            if (cardParamVoNew3 != null) {
                i = cardParamVoNew3.D;
            } else {
                i = 0;
            }
            lynxViewBuilderBuilder.setThreadStrategyForRendering(getThreadStrategy(i));
            Iterator<C1538050q1A> it3 = this.mLifecycleCallbacks.iterator();
            while (it3.hasNext()) {
                it3.next().LIZJ(lynxViewBuilderBuilder);
            }
            if (enableAdapterFontScale()) {
                Context context = this.mContext;
                if (context != null) {
                    f = context.getResources().getConfiguration().fontScale;
                    if (f > 1.3d) {
                        f = 1.3f;
                    }
                } else {
                    f = 1.0f;
                }
                lynxViewBuilderBuilder.setFontScale(f);
            }
            if (enableViewZoom()) {
                float fLJIIIIZZ = C1539540q3Z.LJIIIIZZ(this.mContext);
                lynxViewBuilderBuilder.setScreenSize((int) (C1539540q3Z.LJI() * fLJIIIIZZ), (int) (C1539540q3Z.LJFF() * fLJIIIIZZ));
            }
            CardParamVoNew cardParamVoNew4 = this.mCardParamVoNew;
            if (cardParamVoNew4 == null || (strLJIIJ = cardParamVoNew4.LJIIJ()) == null) {
                strLJIIJ = "";
            }
            String url5 = getUrl();
            if (url5 != null) {
                str2 = url5;
            }
            String strContainerId = containerId();
            JsonElement jsonElement = queryItem.get("enable_canvas");
            if (jsonElement != null && jsonElement.isJsonPrimitive()) {
                asString = jsonElement.getAsString();
            } else {
                asString = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(asString, ProfileManager.VERSION);
            JsonElement jsonElement2 = queryItem.get("enable_dynamic_v8");
            if (jsonElement2 != null && jsonElement2.isJsonPrimitive()) {
                asString2 = jsonElement2.getAsString();
            } else {
                asString2 = null;
            }
            boolean zAreEqual2 = Intrinsics.areEqual(asString2, ProfileManager.VERSION);
            JsonElement jsonElement3 = queryItem.get("enable_canvas_optimize");
            if (jsonElement3 != null && jsonElement3.isJsonPrimitive() && (asString5 = jsonElement3.getAsString()) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(asString5)) != null) {
                iIntValue = intOrNull.intValue();
            } else {
                iIntValue = -1;
            }
            C1483490obA.LIZIZ(lynxViewBuilderBuilder, strLJIIJ, str2, strContainerId, zAreEqual, zAreEqual2, iIntValue);
            JsonElement jsonElement4 = queryItem.get("enable_animax");
            if (jsonElement4 != null && jsonElement4.isJsonPrimitive()) {
                asString3 = jsonElement4.getAsString();
            } else {
                asString3 = null;
            }
            if (Intrinsics.areEqual(asString3, ProfileManager.VERSION)) {
                C592060N3x.LIZ.LIZIZ(this.mContext, lynxViewBuilderBuilder);
            }
            lynxViewBuilderBuilder.setDynamicComponentFetcher(this.dynamicComponentProvider);
            lynxViewBuilderBuilder.setTemplateProvider(this.templateProvider);
            lynxViewBuilderBuilder.setResourceProvider("EXTERNAL_JS_SOURCE", this.externalJsProvider);
            final C1538010q16 c1538010q16 = this.loaderConfig;
            final C1538100q1F c1538100q1F = this.intercept;
            lynxViewBuilderBuilder.setResourceProvider("FONT", new LynxResourceProvider<LynxResourceRequest<Bundle>, String>(c1538010q16, c1538100q1F) { // from class: X.0q0u
                public final C1538010q16 a;
                public final InterfaceC1537990q14 b;

                {
                    Intrinsics.checkNotNullParameter(c1538010q16, "loaderConfig");
                    this.a = c1538010q16;
                    this.b = c1538100q1F;
                }

                @Override // com.lynx.tasm.provider.LynxResourceProvider
                public final void request(LynxResourceRequest<LynxResourceRequest<Bundle>> request, LynxResourceCallback<String> callback) {
                    Intrinsics.checkNotNullParameter(request, "request");
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    String url6 = request.getUrl();
                    if (url6 != null && StringsKt__StringsJVMKt.startsWith$default(url6, "http", false, 2, null)) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        InterfaceC1537990q14 interfaceC1537990q14 = this.b;
                        if (interfaceC1537990q14 != null) {
                            String url7 = request.getUrl();
                            Intrinsics.checkNotNullExpressionValue(url7, "request.url");
                            interfaceC1537990q14.LIZIZ(url7, AnnieResType.LYNX_FONT, IHybridComponent.HybridType.LYNX, linkedHashMap);
                        }
                        String url8 = request.getUrl();
                        Intrinsics.checkNotNullExpressionValue(url8, "request.url");
                        RequestConfig requestConfig = new RequestConfig(AnnieResType.LYNX_FONT);
                        requestConfig.LIZJ = false;
                        requestConfig.LIZLLL = true;
                        requestConfig.LJ = false;
                        requestConfig.LIZ().putAll(linkedHashMap);
                        C1538010q16 c1538010q162 = this.a;
                        if (c1538010q162.LIZJ) {
                            requestConfig.LJII = c1538010q162.LIZLLL;
                        }
                        String strLIZLLL = ResourceLoaderHelper.LIZLLL(url8, requestConfig);
                        if (strLIZLLL == null) {
                            String url9 = request.getUrl();
                            Intrinsics.checkNotNullExpressionValue(url9, "request.url");
                            strLIZLLL = ResourceLoaderHelper.LIZ(url9);
                        }
                        callback.onResponse(LynxResourceResponse.success(strLIZLLL));
                        return;
                    }
                    callback.onResponse(LynxResourceResponse.success(request.getUrl()));
                }
            });
            JsonElement jsonElement5 = queryItem.get("enable_js");
            if (jsonElement5 != null && jsonElement5.isJsonPrimitive()) {
                asString4 = jsonElement5.getAsString();
            } else {
                asString4 = null;
            }
            if (Intrinsics.areEqual(asString4, "0") && (interfaceC1538210q1Q = C1486310ofi.LIZ().LJ) != null) {
                interfaceC1538210q1Q.LIZ(lynxViewBuilderBuilder);
            }
            CardParamVoNew cardParamVoNew5 = this.mCardParamVoNew;
            if (cardParamVoNew5 != null && cardParamVoNew5.LJJIJL() && (url = getUrl()) != null) {
                String str3 = (String) StringsKt__StringsKt.split$default((CharSequence) url, new String[]{"?"}, false, 0, 6, (Object) null).get(0);
                InterfaceC1538210q1Q interfaceC1538210q1Q2 = C1486310ofi.LIZ().LJ;
                if (interfaceC1538210q1Q2 != null) {
                    interfaceC1538210q1Q2.LIZIZ(lynxViewBuilderBuilder, str3);
                }
            }
            objCreateFailure = lynxViewBuilderBuilder.build(this.mContext);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.ly.LynxComponent", "createLynxViewAndBridge", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1538420q1l c1538420q1l4 = this.mAnnieContext.LIZLLL;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("===createLynxViewAndBridge:");
            String url6 = getUrl();
            if (url6 != null) {
                str = url6;
            }
            sb4.append(str);
            sb4.append("  error msg: ");
            sb4.append(thM1869exceptionOrNullimpl.getMessage());
            sb4.append("}===");
            c1538420q1l4.LJ("LynxComponent", StringBuilderCache.release(sb4));
            this.mJSBridgeManager.release();
        }
        ResultKt.throwOnFailure(objCreateFailure);
        LynxView lynxView = (LynxView) objCreateFailure;
        lynxView.addLynxViewClient(new AnnieLynxViewClient());
        lynxView.setScrollBarStyle(0);
        C1521380paH c1521380paH2 = this.mBridgeImpl;
        if (c1521380paH2 != null) {
            c1521380paH2.LJIJI = lynxView;
        }
        C1519970pY0 c1519970pY0 = this.mLynxJsBridgeListenerProxy;
        c1519970pY0.getClass();
        c1519970pY0.LIZ = c1519970pY0.LIZIZ.monitorProvider.LIZIZ(lynxView);
        realAddOnPreDrawListener(lynxView);
        Intrinsics.checkNotNullExpressionValue(objCreateFailure, "runCatching {\n          …wListener(this)\n        }");
        return lynxView;
    }

    private final void setUrl(String str) {
        C1538550q1y.LIZLLL(this.mCardParamVoNew, str, "url");
    }

    private final String appendUrlQuery(String str) {
        Companion.getClass();
        return C1486240ofb.LIZ(str);
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void updateData(Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.mLynxView.updateData(data);
    }

    private final ThreadStrategyForRendering getThreadStrategy(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return ThreadStrategyForRendering.ALL_ON_UI;
                    }
                    return ThreadStrategyForRendering.MULTI_THREADS;
                }
                return ThreadStrategyForRendering.PART_ON_LAYOUT;
            }
            return ThreadStrategyForRendering.MOST_ON_TASM;
        }
        return ThreadStrategyForRendering.ALL_ON_UI;
    }

    private final Map<String, Object> wrapperUpdateGlobalProps(Map<String, ? extends Object> map) {
        HashMap map2 = new HashMap();
        if (map != null) {
            map2.putAll(map);
        }
        map2.put(BuiltinFetcher.BUILTIN_DIR, Boolean.valueOf(this.mIsOffline));
        return map2;
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent
    public void registerLifecycleCallback(InterfaceC1538090q1E lifecycleCallback) {
        Intrinsics.checkNotNullParameter(lifecycleCallback, "lifecycleCallback");
        if (lifecycleCallback instanceof C1538050q1A) {
            this.mLifecycleCallbacks.add(lifecycleCallback);
        } else {
            this.mLifecycleCallbacks.add(new C1538050q1A(lifecycleCallback));
        }
    }

    private final void bindLynxModule(LynxViewBuilder lynxViewBuilder) {
        try {
            this.mAnnieContext.LIZLLL.LJ("LynxComponent", "===注入XBridge LynxModule===");
            InterfaceC1538220q1R interfaceC1538220q1R = (InterfaceC1538220q1R) getService(InterfaceC1538220q1R.class);
            containerId();
            interfaceC1538220q1R.LJJJI();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.ly.LynxComponent", "bindLynxModule", "java/lang/Exception", ProfileManager.VERSION);
            this.mAnnieContext.LIZLLL.LJ("LynxComponent", "===注入Annie LynxModule===");
            lynxViewBuilder.registerModule("bridge", AnnieLynxBridgeModule.class, this.mBridgeImpl);
        }
    }

    private final void realAddOnPreDrawListener(LynxView lynxView) {
        ViewTreeObserver viewTreeObserver;
        CardParamVoNew cardParamVoNew = this.mCardParamVoNew;
        if (cardParamVoNew != null) {
            boolean zLJJJJZI = cardParamVoNew.LJJJJZI();
            Boolean boolLIZ = AnnieConfigSettingKeys.ANNIE_OPEN_PRE_DRAW_FOR_LYNX.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ, "ANNIE_OPEN_PRE_DRAW_FOR_LYNX.value");
            if ((boolLIZ.booleanValue() || zLJJJJZI) && LynxEnv.inst().isNativeLibraryLoaded() && lynxView != null && (viewTreeObserver = lynxView.getViewTreeObserver()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, this);
            }
        }
    }

    private final Map<String, Object> removeBlackKey(Map<String, ? extends Object> map) {
        if (map == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        String[] strArrLJLJLLL = ((InterfaceC1482610oZk) getService(InterfaceC1482610oZk.class)).LJLJLLL();
        if (strArrLJLJLLL.length == 0) {
            return map;
        }
        Map mutableMap = MapsKt__MapsKt.toMutableMap(map);
        for (String str : strArrLJLJLLL) {
            if (mutableMap.containsKey(str)) {
                mutableMap.remove(str);
            }
        }
        return MapsKt__MapsKt.toMap(mutableMap);
    }

    private final Map<String, Object> toMap(C2399231IpK c2399231IpK) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(C1439530nSG.LIZIZ(c2399231IpK));
        AnnieEnv annieEnv = AnnieEnv.LIZ;
        String bizKey = getBizKey();
        annieEnv.getClass();
        Intrinsics.checkNotNullParameter(bizKey, "bizKey");
        ((InterfaceC1423030n1e) Annie.LJIIIZ(InterfaceC1423030n1e.class, bizKey)).LLFFF(linkedHashMap);
        return linkedHashMap;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void updateGlobalProps(Map<String, ? extends Object> map) {
        Map<String, Object> map2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C2399231IpK c2399231IpK = this.mGlobalPropsParams;
        if (c2399231IpK != null && (map2 = toMap(c2399231IpK)) != null) {
            linkedHashMap.putAll(map2);
        }
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        this.mLynxView.updateGlobalProps(removeBlackKey(linkedHashMap));
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent
    public void updateHybridParamsNew(CardParamVoNew params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.updateHybridParamsNew(params);
        this.mCardParamVoNew = params;
        Pair<Integer, Integer> viewPort = getViewPort();
        this.mLynxView.updateViewport(viewPort.getFirst().intValue(), viewPort.getSecond().intValue());
    }

    private final JsonObject getQueryItem(String str) {
        JsonObject jsonObject = new JsonObject();
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            try {
                Uri uri = Uri.parse(str);
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                Intrinsics.checkNotNullExpressionValue(queryParameterNames, "this.queryParameterNames");
                for (String str2 : queryParameterNames) {
                    jsonObject.addProperty(str2, uri.getQueryParameter(str2));
                }
                Result.m1866constructorimpl(uri);
                return jsonObject;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ann.ly.LynxComponent", "gqit", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return jsonObject;
            }
        }
        return jsonObject;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void reloadTemplate(Map<String, ? extends Object> map) {
        Iterator<C1538050q1A> it = this.mLifecycleCallbacks.iterator();
        while (it.hasNext()) {
            it.next().onCardLoadStart();
        }
        LynxView lynxView = this.mLynxView;
        Intrinsics.checkNotNull(map, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, java.lang.Object>");
        TemplateData templateDataFromMap = TemplateData.fromMap(map);
        templateDataFromMap.markReadOnly();
        lynxView.reloadTemplate(templateDataFromMap);
        Iterator<C1538050q1A> it2 = this.mLifecycleCallbacks.iterator();
        while (it2.hasNext()) {
            it2.next().onPageFinished(this.mLynxView, getUrl());
        }
        Iterator<C1538050q1A> it3 = this.mLifecycleCallbacks.iterator();
        while (it3.hasNext()) {
            it3.next().onEngineLoadEnd();
        }
    }

    public static boolean com_bytedance_android_annie_lynx_LynxComponent_com_ss_android_ugc_aweme_lancet_OnPreDrawLancet_onPreDraw(LynxComponent lynxComponent) {
        boolean zCom_bytedance_android_annie_lynx_LynxComponent__onPreDraw$___twin___ = lynxComponent.com_bytedance_android_annie_lynx_LynxComponent__onPreDraw$___twin___();
        if (!zCom_bytedance_android_annie_lynx_LynxComponent__onPreDraw$___twin___) {
            String strCheckClassName = OnPreDrawLancet.checkClassName(LynxComponent.class.getName());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("predraw false ");
            sb.append(strCheckClassName);
            Trace.beginSection(StringBuilderCache.release(sb));
            OnPreDrawLancet.cancelCount++;
            C0XNK.LJII.LJIILIIL("onPreDraw", false, "false");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("predraw false ");
            sb2.append(strCheckClassName);
            ALog.e("OnPreDrawLancet", StringBuilderCache.release(sb2));
            if (C1077710e2g.LIZ() && OnPreDrawLancet.cancelCount >= C1077710e2g.LIZ) {
                OnPreDrawLancet.cancelCount = 0;
                int i = OnPreDrawLancet.reportCount;
                OnPreDrawLancet.reportCount = i + 1;
                if (i % ReportExperiment.MASK_REPORT == 0) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("OnPreDrawLancet ");
                    sb3.append(strCheckClassName);
                    Ensure.ensureNotReachHere(StringBuilderCache.release(sb3));
                    FeedCommonLogger.LIZ.e("OnPreDrawLancet", strCheckClassName, new Throwable());
                }
            }
            Trace.endSection();
            return zCom_bytedance_android_annie_lynx_LynxComponent__onPreDraw$___twin___;
        }
        OnPreDrawLancet.cancelCount = 0;
        return zCom_bytedance_android_annie_lynx_LynxComponent__onPreDraw$___twin___;
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent
    public void updateScreenMetrics(int i, int i2) {
        this.mLynxView.updateScreenMetrics(i, i2);
    }

    private final Map<String, Object> getGlobalPropsParamsInternal(boolean z, String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str == null) {
            str = "";
        }
        linkedHashMap.putAll(createGlobalProps(z, str));
        return linkedHashMap;
    }

    private final Map<String, Object> createGlobalProps(boolean z, String str) {
        int i;
        C1486240ofb c1486240ofb = Companion;
        Context context = this.mContext;
        String schema = getSchema();
        String strContainerId = containerId();
        C1538380q1h c1538380q1h = this.mAnnieContext;
        c1486240ofb.getClass();
        C2399231IpK c2399231IpKLIZIZ = C1486240ofb.LIZIZ(context, schema, str, strContainerId, c1538380q1h, z);
        c2399231IpKLIZIZ.LLILZ(getForestSessionID());
        Bundle bundle = this.mAnnieContext.getBundle();
        if (bundle != null) {
            i = bundle.getInt("isPrerender");
        } else {
            i = 0;
        }
        c2399231IpKLIZIZ.LLJL(i);
        this.mGlobalPropsParams = c2399231IpKLIZIZ;
        return toMap(c2399231IpKLIZIZ);
    }

    private final void realLoad(String url, Map<String, ? extends Object> map) {
        Object objCreateFailure;
        InputStream data;
        boolean z;
        String str;
        int i;
        Pair pair;
        int iIntValue;
        int iIntValue2;
        LynxTemplateProvider lynxTemplateProvider = this.templateProvider;
        AnnieResType resType = AnnieResType.LYNX_TEMPLATE;
        lynxTemplateProvider.getClass();
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(resType, "resType");
        byte[] bArr = null;
        if (!lynxTemplateProvider.a.LIZ) {
            try {
                objCreateFailure = Uri.parse(url).getPath();
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ann.ly.res2.lyn63", "lolocres2", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            String str2 = (String) objCreateFailure;
            if (str2 == null) {
                str2 = "";
            }
            InterfaceC1538200q1P interfaceC1538200q1P = lynxTemplateProvider.e;
            if (interfaceC1538200q1P != null) {
                interfaceC1538200q1P.LIZ(url, str2);
            }
            Boolean bool = C1537930q0y.LIZ;
            WebResourceResponse webResourceResponseLoadResource = C1537540q0L.LIZ.loadResource(url);
            if (webResourceResponseLoadResource != null) {
                data = webResourceResponseLoadResource.getData();
            } else {
                data = null;
            }
            byte[] bArrLIZ = C1537930q0y.LIZ(data);
            if (bArrLIZ != null) {
                if (bArrLIZ.length == 0) {
                    pair = TuplesKt.to(VerifyTemplateType.EMPTY_FILE, null);
                } else {
                    if (bArrLIZ.length < 4) {
                        i = -1;
                    } else {
                        i = (bArrLIZ[0] & 255) | ((bArrLIZ[1] & 255) << 8) | ((bArrLIZ[2] & 255) << 16) | ((bArrLIZ[3] & 255) << 24);
                    }
                    if (i != bArrLIZ.length) {
                        pair = TuplesKt.to(VerifyTemplateType.BROKEN_FILE, TuplesKt.to(Integer.valueOf(i), Integer.valueOf(bArrLIZ.length)));
                    } else {
                        pair = TuplesKt.to(VerifyTemplateType.VERIFY_SUCCEED, null);
                    }
                }
                VerifyTemplateType verifyTemplateType = (VerifyTemplateType) pair.getFirst();
                Pair pair2 = (Pair) pair.getSecond();
                if (verifyTemplateType != VerifyTemplateType.VERIFY_SUCCEED) {
                    InterfaceC1538200q1P interfaceC1538200q1P2 = lynxTemplateProvider.e;
                    if (interfaceC1538200q1P2 != null) {
                        String type = verifyTemplateType.getTYPE();
                        if (pair2 != null) {
                            iIntValue = ((Number) pair2.getFirst()).intValue();
                            iIntValue2 = ((Number) pair2.getSecond()).intValue();
                        } else {
                            iIntValue = 0;
                            iIntValue2 = 0;
                        }
                        interfaceC1538200q1P2.LIZJ(iIntValue, iIntValue2, type, str2);
                    }
                } else {
                    bArr = bArrLIZ;
                }
            }
            InterfaceC1538200q1P interfaceC1538200q1P3 = lynxTemplateProvider.e;
            if (interfaceC1538200q1P3 != null) {
                if (bArr != null) {
                    z = true;
                    str = "gecko";
                } else {
                    z = false;
                    str = "cdn";
                }
                interfaceC1538200q1P3.LIZIZ(new C1532030prS(z, str, 0L, false));
            }
        }
        handleLocalTemplate(bArr, url, map);
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void load(String str, Map<String, ? extends Object> map) {
        C1538420q1l c1538420q1l = this.mAnnieContext.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===load start: ");
        String url = getUrl();
        String str2 = "empty";
        if (url == null) {
            url = "empty";
        }
        sb.append(url);
        sb.append("===");
        c1538420q1l.LJFF("LynxComponent", "component_load_start", StringBuilderCache.release(sb));
        Iterator<C1538050q1A> it = this.mLifecycleCallbacks.iterator();
        while (it.hasNext()) {
            it.next().onCardLoadStart();
        }
        if (!TextUtils.isEmpty(str)) {
            Intrinsics.checkNotNull(str);
            setUrl(str);
            realLoad(str, map);
        } else if (this.mCardParamVoNew != null) {
            String url2 = getUrl();
            if (!TextUtils.isEmpty(url2)) {
                Intrinsics.checkNotNull(url2);
                realLoad(url2, map);
            }
        }
        Iterator<C1538050q1A> it2 = this.mLifecycleCallbacks.iterator();
        while (it2.hasNext()) {
            it2.next().onEngineLoadEnd();
        }
        C1538420q1l c1538420q1l2 = this.mAnnieContext.LIZLLL;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("===load end: ");
        String url3 = getUrl();
        if (url3 != null) {
            str2 = url3;
        }
        sb2.append(str2);
        sb2.append("===");
        c1538420q1l2.LJFF("LynxComponent", "component_load_end", StringBuilderCache.release(sb2));
    }

    private final void handleLocalTemplate(byte[] bArr, String str, Map<String, ? extends Object> map) {
        boolean z;
        C1538420q1l c1538420q1l = this.mAnnieContext.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===handleLocalTemplate: ");
        String url = getUrl();
        if (url == null) {
            url = "empty";
        }
        sb.append(url);
        sb.append("===");
        c1538420q1l.LJ("LynxComponent", StringBuilderCache.release(sb));
        if (bArr != null) {
            z = true;
        } else {
            z = false;
        }
        this.mIsOffline = z;
        C1538420q1l c1538420q1l2 = this.mAnnieContext.LIZLLL;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("===handleLocalTemplate realUrl: ");
        sb2.append(str);
        sb2.append(", is Offline Resource: ");
        sb2.append(this.mIsOffline);
        sb2.append(", is use forest loader: ");
        sb2.append(this.loaderConfig.LIZ);
        c1538420q1l2.LJ("LynxComponent", StringBuilderCache.release(sb2));
        this.templateProvider.g = str;
        renderTemplate(bArr, appendUrlQuery(str), map);
    }

    private final Map<String, Object> getRenderData(boolean z, String str, Map<String, ? extends Object> map) {
        String strLJIIJ;
        Iterator<C1538050q1A> it = this.mLifecycleCallbacks.iterator();
        while (it.hasNext()) {
            it.next().onBeforeGlobalPropsInitialize();
        }
        ((ILatchService) getService(ILatchService.class)).LLF(str);
        Map<String, Object> globalPropsParamsInternal = getGlobalPropsParamsInternal(z, str);
        Iterator<C1538050q1A> it2 = this.mLifecycleCallbacks.iterator();
        while (it2.hasNext()) {
            it2.next().onGlobalPropsInitialized();
        }
        Iterator<C1538050q1A> it3 = this.mLifecycleCallbacks.iterator();
        while (it3.hasNext()) {
            it3.next().onBeforeInitialPropsInitialize();
        }
        CardParamVoNew cardParamVoNew = this.mCardParamVoNew;
        if (cardParamVoNew != null) {
            strLJIIJ = cardParamVoNew.LJIIJ();
        } else {
            strLJIIJ = null;
        }
        Map<String, Object> mapObserveWith = observeWith(str, strLJIIJ);
        Iterator<C1538050q1A> it4 = this.mLifecycleCallbacks.iterator();
        while (it4.hasNext()) {
            it4.next().onInitialPropsInitialized();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("__globalProps", globalPropsParamsInternal);
        linkedHashMap.put("initialProps", mapObserveWith);
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        return linkedHashMap;
    }

    private final void renderTemplate(byte[] bArr, String str, Map<String, ? extends Object> map) {
        boolean z;
        Set<String> setEmptySet;
        Map<String, ? extends Object> map2;
        Set<String> setEmptySet2;
        Iterator<C1538050q1A> it = this.mLifecycleCallbacks.iterator();
        while (it.hasNext()) {
            it.next().onBeforeCreateRenderData(this.mLynxView);
        }
        if (bArr != null) {
            z = true;
        } else {
            z = false;
        }
        Map<String, Object> renderData = getRenderData(z, str, map);
        Object obj = renderData.get("initialProps");
        if (obj instanceof Map) {
            setEmptySet = ((Map) obj).keySet();
            if (!(setEmptySet instanceof Set)) {
                setEmptySet = null;
            }
        } else {
            setEmptySet = SetsKt__SetsKt.emptySet();
        }
        Iterator<C1538050q1A> it2 = this.mLifecycleCallbacks.iterator();
        while (it2.hasNext()) {
            C1538050q1A next = it2.next();
            LynxView lynxView = this.mLynxView;
            if (setEmptySet == null) {
                setEmptySet2 = SetsKt__SetsKt.emptySet();
            } else {
                setEmptySet2 = setEmptySet;
            }
            next.onCreateRenderData(lynxView, setEmptySet2);
        }
        try {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            C1486310ofi.LIZJ = str;
            HashMap map3 = new HashMap();
            map3.put("last_lynx_url", str);
            String lynxVersion = LynxEnv.inst().getLynxVersion();
            Intrinsics.checkNotNullExpressionValue(lynxVersion, "inst().lynxVersion");
            map3.put("lynx_sdk_version", lynxVersion);
            Npth.addTags(map3);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.ly.LynxComponent", "rentem", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere("Npth.addTags exception");
        }
        Iterator<C1538050q1A> it3 = this.mLifecycleCallbacks.iterator();
        while (it3.hasNext()) {
            it3.next().onEngineLoadStart();
        }
        Object obj2 = renderData.get("__globalProps");
        if (obj2 instanceof Map) {
            map2 = (Map) obj2;
        } else {
            map2 = null;
        }
        C2399231IpK c2399231IpK = this.mGlobalPropsParams;
        if (c2399231IpK != null && (c2399231IpK.LJJLIIIJLLLLLLLZ != null || (c2399231IpK != null && c2399231IpK.LJJLIIJ != null))) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (map2 != null) {
                linkedHashMap.putAll(map2);
            }
            Map<String, ? extends Object> map4 = c2399231IpK.LJJLIIIJLLLLLLLZ;
            if (map4 != null) {
                linkedHashMap.put("prefetch_data", map4);
            }
            Map<String, ? extends Object> map5 = c2399231IpK.LJJLIIJ;
            if (map5 != null) {
                linkedHashMap.put("storage_data", map5);
            }
            map2 = linkedHashMap;
        }
        this.mLynxView.setGlobalProps(removeBlackKey(map2));
        renderData.remove("__globalProps");
        ((InterfaceC1483760obb) getService(InterfaceC1483760obb.class)).LLFF(this.mLynxView);
        if (bArr != null) {
            LynxView lynxView2 = this.mLynxView;
            TemplateData templateDataFromMap = TemplateData.fromMap(renderData);
            templateDataFromMap.markReadOnly();
            lynxView2.renderTemplateWithBaseUrl(bArr, templateDataFromMap, str);
        } else {
            LynxView lynxView3 = this.mLynxView;
            TemplateData templateDataFromMap2 = TemplateData.fromMap(renderData);
            templateDataFromMap2.markReadOnly();
            lynxView3.renderTemplateUrl(str, templateDataFromMap2);
        }
        C1538420q1l c1538420q1l = this.mAnnieContext.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===renderTemplate: ");
        String url = getUrl();
        if (url == null) {
            url = "empty";
        }
        sb.append(url);
        sb.append("===");
        c1538420q1l.LJFF("LynxComponent", "on_render_template", StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v35, types: [X.0q0x] */
    public LynxComponent(Context mContext, CardParamVoNew cardParamVoNew, InterfaceC1538090q1E mInitializeLifecycle, InterfaceC1483590obK monitorProvider, C1538380q1h mAnnieContext) {
        int i;
        String strLJIIIIZZ;
        boolean zLJJIL;
        String strLJJJ;
        String strLJJJJIZL;
        super(mAnnieContext);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mInitializeLifecycle, "mInitializeLifecycle");
        Intrinsics.checkNotNullParameter(monitorProvider, "monitorProvider");
        Intrinsics.checkNotNullParameter(mAnnieContext, "mAnnieContext");
        this.mContext = mContext;
        this.mCardParamVoNew = cardParamVoNew;
        this.mInitializeLifecycle = mInitializeLifecycle;
        this.monitorProvider = monitorProvider;
        this.mAnnieContext = mAnnieContext;
        ConcurrentLinkedQueue<C1538050q1A> concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
        this.mLifecycleCallbacks = concurrentLinkedQueue;
        CardParamVoNew cardParamVoNew2 = this.mCardParamVoNew;
        if (cardParamVoNew2 != null) {
            i = cardParamVoNew2.y;
        } else {
            i = -1;
        }
        this.mPresetWidth = i;
        this.mLynxJsBridgeListenerProxy = new C1519970pY0(this);
        this.useForestLoadImg$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(33));
        this.tryFixViewSizeOnPreDraw$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(32));
        this.imageCache = new HashMap<>();
        final C1538100q1F c1538100q1F = new C1538100q1F(this);
        this.intercept = c1538100q1F;
        C1538420q1l c1538420q1l = mAnnieContext.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===init start: ");
        String url = getUrl();
        sb.append(url == null ? "empty" : url);
        sb.append("===");
        c1538420q1l.LJFF("LynxComponent", "init_component", StringBuilderCache.release(sb));
        preLynxViewCreate();
        this.mJSBridgeManager = new JSBridgeManager(mAnnieContext);
        final C1538010q16 c1538010q16 = new C1538010q16();
        String url2 = getUrl();
        url2 = url2 == null ? "" : url2;
        IHybridComponent.HybridType hybridType = IHybridComponent.HybridType.LYNX;
        CardParamVoNew cardParamVoNew3 = this.mCardParamVoNew;
        if (cardParamVoNew3 != null) {
            strLJIIIIZZ = cardParamVoNew3.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        c1538010q16.LIZ = ResourceLoaderHelper.LJIIIZ(url2, hybridType, strLJIIIIZZ);
        CardParamVoNew cardParamVoNew4 = this.mCardParamVoNew;
        if (cardParamVoNew4 != null) {
            zLJJIL = cardParamVoNew4.LJJIL();
        } else {
            zLJJIL = false;
        }
        c1538010q16.LIZJ = ResourceLoaderHelper.LJIIIIZZ(zLJJIL);
        String forestSessionID = getForestSessionID();
        Intrinsics.checkNotNullParameter(forestSessionID, "<set-?>");
        c1538010q16.LIZLLL = forestSessionID;
        CardParamVoNew cardParamVoNew5 = this.mCardParamVoNew;
        if (cardParamVoNew5 != null) {
            strLJJJ = cardParamVoNew5.LJJJ();
        } else {
            strLJJJ = null;
        }
        boolean z = !Intrinsics.areEqual(strLJJJ, "downloader");
        c1538010q16.LJ = z;
        c1538100q1F.LIZ = z;
        this.loaderConfig = c1538010q16;
        this.xResourceLoader = new IXSyncResourceLoader<XResourceLoadInfo>(c1538010q16, c1538100q1F) { // from class: X.0q0x
            public final C1538010q16 LIZ;
            public final InterfaceC1537990q14 LIZIZ;

            @Override // com.bytedance.ies.xelement.api.IXSyncResourceLoader
            public final XResourceLoadInfo loadResource(String resUrl) {
                Intrinsics.checkNotNullParameter(resUrl, "resUrl");
                if (!StringsKt__StringsJVMKt.startsWith$default(resUrl, "http", false, 2, null)) {
                    return null;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                InterfaceC1537990q14 interfaceC1537990q14 = this.LIZIZ;
                if (interfaceC1537990q14 != null) {
                    interfaceC1537990q14.LIZIZ(resUrl, AnnieResType.LYNX_CHILD_RESOURCE, IHybridComponent.HybridType.LYNX, linkedHashMap);
                }
                RequestConfig requestConfig = new RequestConfig(AnnieResType.LYNX_CHILD_RESOURCE);
                requestConfig.LIZJ = false;
                requestConfig.LIZLLL = true;
                requestConfig.LJ = false;
                requestConfig.LIZ().putAll(linkedHashMap);
                C1538010q16 c1538010q162 = this.LIZ;
                if (c1538010q162.LIZJ) {
                    requestConfig.LJII = c1538010q162.LIZLLL;
                }
                String strLIZLLL = ResourceLoaderHelper.LIZLLL(resUrl, requestConfig);
                if (strLIZLLL == null) {
                    strLIZLLL = ResourceLoaderHelper.LIZ(resUrl);
                }
                Uri uri = Uri.parse(strLIZLLL);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(resultUrl)");
                return new XResourceLoadInfo(uri, strLIZLLL, null, null);
            }

            {
                Intrinsics.checkNotNullParameter(c1538010q16, "loaderConfig");
                this.LIZ = c1538010q16;
                this.LIZIZ = c1538100q1F;
            }
        };
        LynxTemplateProvider lynxTemplateProvider = new LynxTemplateProvider(c1538010q16);
        lynxTemplateProvider.f = c1538100q1F;
        this.templateProvider = lynxTemplateProvider;
        C1537910q0w c1537910q0w = new C1537910q0w(c1538010q16);
        c1537910q0w.e = c1538100q1F;
        this.dynamicComponentProvider = c1537910q0w;
        LynxExternalJSProvider lynxExternalJSProvider = new LynxExternalJSProvider(c1538010q16);
        lynxExternalJSProvider.d = c1538100q1F;
        this.externalJsProvider = lynxExternalJSProvider;
        this.mLynxView = createLynxViewAndBridge();
        initTemplateProviderCallback();
        Iterator<C1538050q1A> it = concurrentLinkedQueue.iterator();
        while (it.hasNext()) {
            C1538050q1A next = it.next();
            LynxView lynxView = this.mLynxView;
            CardParamVoNew cardParamVoNew6 = this.mCardParamVoNew;
            if (cardParamVoNew6 != null) {
                strLJJJJIZL = cardParamVoNew6.LJJJJIZL();
            } else {
                strLJJJJIZL = null;
            }
            next.LJIIJJI(lynxView, new C1530490poy(strLJJJJIZL, containerId()));
        }
        try {
            InterfaceC1538220q1R interfaceC1538220q1R = (InterfaceC1538220q1R) getService(InterfaceC1538220q1R.class);
            containerId();
            interfaceC1538220q1R.LIZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.ly.LynxComponent", "<i", "java/lang/Exception", ProfileManager.VERSION);
        }
        ((InterfaceC712802jb) getService(InterfaceC712802jb.class)).LJLLI(this);
        C1538420q1l c1538420q1l2 = this.mAnnieContext.LIZLLL;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("===init end: ");
        String url3 = getUrl();
        sb2.append(url3 != null ? url3 : "empty");
        sb2.append("===");
        c1538420q1l2.LJFF("LynxComponent", "init_component_end", StringBuilderCache.release(sb2));
        AnnieNGServiceCenter.LIZ.LJ(InterfaceC1527570pkG.class, new InterfaceC1527570pkG() { // from class: X.07zD
            @Override // X.InterfaceC1527570pkG
            public final List LLIIII(Context context, C1537920q0x xResourceLoader) {
                Intrinsics.checkNotNullParameter(xResourceLoader, "xResourceLoader");
                return null;
            }

            @Override // X.InterfaceC1527570pkG
            public final List<Object> LJJII(Context context, String url4) {
                Intrinsics.checkNotNullParameter(url4, "url");
                return CollectionsKt__CollectionsKt.emptyList();
            }
        }, "default");
    }
}
