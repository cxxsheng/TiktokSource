package com.alibaba.gaiax;

import X.C2296551Eo6;
import android.content.Context;
import android.content.res.AssetManager;
import android.view.View;
import bolts.Task;
import com.GlobalProxyLancet;
import com.alibaba.gaiax.api.GXIEventListener;
import com.alibaba.gaiax.api.GXRegisterCenterApi;
import com.alibaba.gaiax.api.IGXTemplateEngine;
import com.alibaba.gaiax.context.GXTemplateContext;
import com.alibaba.gaiax.data.GXDataImpl;
import com.alibaba.gaiax.data.assets.GXAssetsBinaryWithoutSuffixTemplate;
import com.alibaba.gaiax.data.assets.GXAssetsTemplate;
import com.alibaba.gaiax.data.cache.GXTemplateInfoSource;
import com.alibaba.gaiax.model.GXAnimation;
import com.alibaba.gaiax.model.GXGesture;
import com.alibaba.gaiax.model.GXScroll;
import com.alibaba.gaiax.model.GXTemplateData;
import com.alibaba.gaiax.render.GXRenderImpl;
import com.alibaba.gaiax.render.node.GXNode;
import com.alibaba.gaiax.render.node.GXNodeExtKt;
import com.alibaba.gaiax.render.node.GXNodeUtils;
import com.alibaba.gaiax.render.node.GXTemplateNode;
import com.alibaba.gaiax.render.utils.GXContainerUtils;
import com.alibaba.gaiax.render.utils.GXIManualExposureEventListener;
import com.alibaba.gaiax.template.GXMeasureSize;
import com.alibaba.gaiax.template.GXStyleConvert;
import com.alibaba.gaiax.template.GXTemplateItem;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.Callable;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class GXTemplateEngine implements IGXTemplateEngine {
    public static final Companion Companion = new Companion();
    public static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(1));
    public Context context;
    public final Lazy data$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 0));
    public final Lazy render$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(2));

    public static final class Companion {
        public final GXTemplateEngine getInstance() {
            return (GXTemplateEngine) GXTemplateEngine.instance$delegate.getValue();
        }
    }

    public interface GXIAdapter {
        void init(Context context);
    }

    public final GXDataImpl getData$GaiaX() {
        return (GXDataImpl) this.data$delegate.getValue();
    }

    public final GXRenderImpl getRender$GaiaX() {
        return (GXRenderImpl) this.render$delegate.getValue();
    }

    public final Context getContext$GaiaX() {
        Context context = this.context;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        return context;
    }

    private final GXIAdapter initGXAdapter() throws IllegalAccessException, InstantiationException {
        try {
            Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.alibaba.gaiax.adapter.GXAdapter").newInstance();
            if (objNewInstance != null) {
                return (GXIAdapter) objNewInstance;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.alibaba.gaiax.GXTemplateEngine.GXIAdapter");
        } catch (Exception unused) {
            return null;
        }
    }

    public final void setContext$GaiaX(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.context = context;
    }

    private final View internalCreateViewOnlyViewTree(GXTemplateContext gXTemplateContext) {
        return getRender$GaiaX().createViewOnlyViewTree(gXTemplateContext);
    }

    @Override // com.alibaba.gaiax.api.IGXTemplateEngine
    public void destroyView(View view) {
        GXTemplateContext.Companion companion = GXTemplateContext.Companion;
        GXTemplateContext context = companion.getContext(view);
        if (context != null) {
            context.release();
        }
        companion.clearContext(view);
    }

    public final GXTemplateContext getGXTemplateContext(View view) {
        if (view != null) {
            return GXTemplateContext.Companion.getContext(view);
        }
        return null;
    }

    private final void internalBindDataOnlyViewTree(View view) {
        GXTemplateContext context = GXTemplateContext.Companion.getContext(view);
        if (context != null) {
            getRender$GaiaX().bindViewDataOnlyViewTree(context);
            return;
        }
        throw new IllegalArgumentException("Not found templateContext from targetView");
    }

    public final void bindDataOnlyViewTree(View view) throws Exception {
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            internalBindDataOnlyViewTree(view);
        } catch (Exception e) {
            GXRegisterCenterApi.GXIExtensionException extensionException$GaiaX = GXRegisterCenter.Companion.getInstance().getExtensionException$GaiaX();
            if (extensionException$GaiaX != null) {
                extensionException$GaiaX.exception(e);
                return;
            }
            throw e;
        }
    }

    public final View createViewOnlyViewTree(GXTemplateContext gxTemplateContext) throws Exception {
        Intrinsics.checkNotNullParameter(gxTemplateContext, "gxTemplateContext");
        try {
            return internalCreateViewOnlyViewTree(gxTemplateContext);
        } catch (Exception e) {
            GXRegisterCenterApi.GXIExtensionException extensionException$GaiaX = GXRegisterCenter.Companion.getInstance().getExtensionException$GaiaX();
            if (extensionException$GaiaX != null) {
                extensionException$GaiaX.exception(e);
                return null;
            }
            throw e;
        }
    }

    @Override // com.alibaba.gaiax.api.IGXTemplateEngine
    public void onAppear(View targetView) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        GXTemplateContext context = GXTemplateContext.Companion.getContext(targetView);
        if (context != null) {
            context.setAppear(true);
            context.manualExposure();
            GXContainerUtils.INSTANCE.notifyOnAppear(context);
        }
    }

    @Override // com.alibaba.gaiax.api.IGXTemplateEngine
    public void onDisappear(View targetView) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        GXTemplateContext context = GXTemplateContext.Companion.getContext(targetView);
        if (context != null) {
            context.setAppear(false);
            GXContainerUtils.INSTANCE.notifyOnDisappear(context);
        }
    }

    private final void processContainerItemManualExposureWhenScrollStateChanged(final GXTemplateContext gXTemplateContext) {
        final GXIEventListener eventListener;
        GXTemplateData templateData;
        GXTemplateData templateData2 = gXTemplateContext.getTemplateData();
        if (templateData2 != null) {
            eventListener = templateData2.getEventListener();
        } else {
            eventListener = null;
        }
        if (gXTemplateContext.getContainers() != null && (!r0.isEmpty()) && !(eventListener instanceof GXIManualExposureEventListener) && (templateData = gXTemplateContext.getTemplateData()) != null) {
            templateData.setEventListener(new GXIManualExposureEventListener() { // from class: com.alibaba.gaiax.GXTemplateEngine.processContainerItemManualExposureWhenScrollStateChanged.1
                @Override // com.alibaba.gaiax.api.GXIEventListener
                public void onAnimationEvent(GXAnimation gxAnimation) {
                    Intrinsics.checkNotNullParameter(gxAnimation, "gxAnimation");
                    GXIEventListener gXIEventListener = eventListener;
                    if (gXIEventListener != null) {
                        gXIEventListener.onAnimationEvent(gxAnimation);
                    }
                }

                @Override // com.alibaba.gaiax.api.GXIEventListener
                public void onGestureEvent(GXGesture gxGesture) {
                    Intrinsics.checkNotNullParameter(gxGesture, "gxGesture");
                    GXIEventListener gXIEventListener = eventListener;
                    if (gXIEventListener != null) {
                        gXIEventListener.onGestureEvent(gxGesture);
                    }
                }

                @Override // com.alibaba.gaiax.api.GXIEventListener
                public void onScrollEvent(GXScroll gxScroll) {
                    Intrinsics.checkNotNullParameter(gxScroll, "gxScroll");
                    GXIEventListener gXIEventListener = eventListener;
                    if (gXIEventListener != null) {
                        gXIEventListener.onScrollEvent(gxScroll);
                    }
                    if (gXTemplateContext.isAppear() && Intrinsics.areEqual("onScrollStateChanged", gxScroll.getType()) && gxScroll.getState() == 0) {
                        GXContainerUtils.INSTANCE.notifyOnAppear(gXTemplateContext);
                    }
                }
            });
        }
    }

    @Override // com.alibaba.gaiax.api.IGXTemplateEngine
    public IGXTemplateEngine init(Context context) throws IllegalAccessException, InstantiationException {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        this.context = applicationContext;
        GXStyleConvert companion = GXStyleConvert.Companion.getInstance();
        AssetManager assets = context.getAssets();
        Intrinsics.checkNotNullExpressionValue(assets, "context.assets");
        companion.init(assets);
        GXRegisterCenter companion2 = GXRegisterCenter.Companion.getInstance();
        companion2.registerExtensionTemplateInfoSource(GXTemplateInfoSource.Companion.getInstance(), 0);
        Context context2 = this.context;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        companion2.registerExtensionTemplateSource((GXRegisterCenterApi.GXIExtensionTemplateSource) new GXAssetsBinaryWithoutSuffixTemplate(context2), 0);
        Context context3 = this.context;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        companion2.registerExtensionTemplateSource((GXRegisterCenterApi.GXIExtensionTemplateSource) new GXAssetsTemplate(context3), 1);
        GXIAdapter gXIAdapterInitGXAdapter = initGXAdapter();
        if (gXIAdapterInitGXAdapter != null) {
            gXIAdapterInitGXAdapter.init(context);
        }
        return this;
    }

    @Override // com.alibaba.gaiax.api.IGXTemplateEngine
    public View createView(GXTemplateItem gxTemplateItem, GXMeasureSize gxMeasureSize) {
        Intrinsics.checkNotNullParameter(gxTemplateItem, "gxTemplateItem");
        Intrinsics.checkNotNullParameter(gxMeasureSize, "gxMeasureSize");
        return createView(gxTemplateItem, gxMeasureSize, null);
    }

    public final void bindDataOnlyNodeTree(View view, GXMeasureSize gXMeasureSize) throws Exception {
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            internalBindDataOnlyNodeTree(view, gXMeasureSize);
        } catch (Exception e) {
            GXRegisterCenterApi.GXIExtensionException extensionException$GaiaX = GXRegisterCenter.Companion.getInstance().getExtensionException$GaiaX();
            if (extensionException$GaiaX != null) {
                extensionException$GaiaX.exception(e);
                return;
            }
            throw e;
        }
    }

    public final GXNode getGXNodeById(View view, String id) {
        GXNode rootNode;
        Intrinsics.checkNotNullParameter(id, "id");
        GXTemplateContext context = GXTemplateContext.Companion.getContext(view);
        if (context != null && (rootNode = context.getRootNode()) != null) {
            return GXNodeExtKt.getGXNodeById(rootNode, id);
        }
        return null;
    }

    @Override // com.alibaba.gaiax.api.IGXTemplateEngine
    public View getGXViewById(View view, String id) {
        GXNode rootNode;
        Intrinsics.checkNotNullParameter(id, "id");
        GXTemplateContext context = GXTemplateContext.Companion.getContext(view);
        if (context != null && (rootNode = context.getRootNode()) != null) {
            return GXNodeExtKt.getGXViewById(rootNode, id);
        }
        return null;
    }

    private final void recomputeWhenMeasureSizeChanged(GXTemplateContext gXTemplateContext, boolean z) {
        GXNode rootNode = gXTemplateContext.getRootNode();
        if (rootNode != null && z) {
            rootNode.resetTree(gXTemplateContext);
            GXNodeUtils.INSTANCE.computeNodeTreeByCreateView(rootNode, new C2296551Eo6<>(gXTemplateContext.getSize().getWidth(), gXTemplateContext.getSize().getHeight()));
        }
    }

    private final void internalBindDataOnlyNodeTree(View view, GXMeasureSize gXMeasureSize) {
        GXTemplateContext context = GXTemplateContext.Companion.getContext(view);
        if (context != null) {
            boolean z = false;
            if (gXMeasureSize != null) {
                GXMeasureSize size = context.getSize();
                context.setSize(gXMeasureSize);
                if ((!Intrinsics.areEqual(size.getWidth(), gXMeasureSize.getWidth())) || (!Intrinsics.areEqual(size.getHeight(), gXMeasureSize.getHeight()))) {
                    z = true;
                }
            }
            processContainerItemManualExposureWhenScrollStateChanged(context);
            recomputeWhenMeasureSizeChanged(context, z);
            getRender$GaiaX().bindViewDataOnlyNodeTree(context);
            return;
        }
        throw new IllegalArgumentException("Not found templateContext from targetView");
    }

    private final GXTemplateContext internalCreateViewOnlyNodeTree(GXTemplateItem gXTemplateItem, GXMeasureSize gXMeasureSize, GXTemplateNode gXTemplateNode) {
        GXTemplateContext gXTemplateContextCreateContext = GXTemplateContext.Companion.createContext(gXTemplateItem, gXMeasureSize, getData$GaiaX().getTemplateInfo(gXTemplateItem), gXTemplateNode);
        getRender$GaiaX().createViewOnlyNodeTree(gXTemplateContextCreateContext);
        return gXTemplateContextCreateContext;
    }

    public final GXTemplateContext createTemplateContext$GaiaX(GXTemplateItem gxTemplateItem, GXMeasureSize gxMeasureSize, GXTemplateNode gXTemplateNode) {
        Intrinsics.checkNotNullParameter(gxTemplateItem, "gxTemplateItem");
        Intrinsics.checkNotNullParameter(gxMeasureSize, "gxMeasureSize");
        return GXTemplateContext.Companion.createContext(gxTemplateItem, gxMeasureSize, getData$GaiaX().getTemplateInfo(gxTemplateItem), gXTemplateNode);
    }

    public final View createView(GXTemplateItem gxTemplateItem, GXMeasureSize gxMeasureSize, GXTemplateNode gXTemplateNode) throws Exception {
        Intrinsics.checkNotNullParameter(gxTemplateItem, "gxTemplateItem");
        Intrinsics.checkNotNullParameter(gxMeasureSize, "gxMeasureSize");
        View viewCreateViewOnlyViewTree = null;
        try {
            GXTemplateContext gXTemplateContextCreateViewOnlyNodeTree = createViewOnlyNodeTree(gxTemplateItem, gxMeasureSize, gXTemplateNode);
            if (gXTemplateContextCreateViewOnlyNodeTree != null) {
                viewCreateViewOnlyViewTree = createViewOnlyViewTree(gXTemplateContextCreateViewOnlyNodeTree);
                return viewCreateViewOnlyViewTree;
            }
        } catch (Exception e) {
            GXRegisterCenterApi.GXIExtensionException extensionException$GaiaX = GXRegisterCenter.Companion.getInstance().getExtensionException$GaiaX();
            if (extensionException$GaiaX != null) {
                extensionException$GaiaX.exception(e);
            } else {
                throw e;
            }
        }
        return viewCreateViewOnlyViewTree;
    }

    public final GXTemplateContext createViewOnlyNodeTree(GXTemplateItem gxTemplateItem, GXMeasureSize gxMeasureSize, GXTemplateNode gXTemplateNode) throws Exception {
        Intrinsics.checkNotNullParameter(gxTemplateItem, "gxTemplateItem");
        Intrinsics.checkNotNullParameter(gxMeasureSize, "gxMeasureSize");
        try {
            return internalCreateViewOnlyNodeTree(gxTemplateItem, gxMeasureSize, gXTemplateNode);
        } catch (Exception e) {
            GXRegisterCenterApi.GXIExtensionException extensionException$GaiaX = GXRegisterCenter.Companion.getInstance().getExtensionException$GaiaX();
            if (extensionException$GaiaX != null) {
                extensionException$GaiaX.exception(e);
                return null;
            }
            throw e;
        }
    }

    @Override // com.alibaba.gaiax.api.IGXTemplateEngine
    public void bindData(final View view, GXTemplateData gxTemplateData, final GXMeasureSize gXMeasureSize, boolean z, final Function0<Unit> function0) throws Exception {
        boolean z2;
        Intrinsics.checkNotNullParameter(gxTemplateData, "gxTemplateData");
        try {
            if (view != null) {
                GXTemplateContext context = GXTemplateContext.Companion.getContext(view);
                if (context != null) {
                    final ThreadPoolExecutor threadPoolExecutor = context.getThreadPoolExecutor();
                    context.setTemplateData(gxTemplateData);
                    if (threadPoolExecutor.isShutdown() || threadPoolExecutor.isTerminating() || threadPoolExecutor.isTerminated()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z && !z2) {
                        threadPoolExecutor.getQueue().clear();
                        Task.call(new Callable<Unit>() { // from class: com.alibaba.gaiax.GXTemplateEngine.bindData.1
                            @Override // java.util.concurrent.Callable
                            public /* bridge */ /* synthetic */ Unit call() throws Exception {
                                call2();
                                return Unit.INSTANCE;
                            }

                            @Override // java.util.concurrent.Callable
                            /* renamed from: call, reason: avoid collision after fix types in other method */
                            public final void call2() throws Exception {
                                GXTemplateEngine.this.bindDataOnlyNodeTree(view, gXMeasureSize);
                                Intrinsics.checkNotNullExpressionValue(threadPoolExecutor.getQueue(), "executor.queue");
                                if (!r1.isEmpty()) {
                                    return;
                                }
                                Task.UI_THREAD_EXECUTOR.execute(new Runnable() { // from class: com.alibaba.gaiax.GXTemplateEngine.bindData.1.1
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() throws Exception {
                                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                        GXTemplateEngine.this.bindDataOnlyViewTree(view);
                                        Function0 function02 = function0;
                                        if (function02 != null) {
                                            function02.invoke();
                                        }
                                    }
                                });
                            }
                        }, threadPoolExecutor);
                        return;
                    }
                    bindDataOnlyNodeTree(view, gXMeasureSize);
                    bindDataOnlyViewTree(view);
                    if (function0 != null) {
                        function0.invoke();
                        return;
                    }
                    return;
                }
                throw new IllegalArgumentException("Not found templateContext from targetView");
            }
            throw new IllegalArgumentException("view is null");
        } catch (Exception e) {
            GXRegisterCenterApi.GXIExtensionException extensionException$GaiaX = GXRegisterCenter.Companion.getInstance().getExtensionException$GaiaX();
            if (extensionException$GaiaX != null) {
                extensionException$GaiaX.exception(e);
                return;
            }
            throw e;
        }
    }
}
