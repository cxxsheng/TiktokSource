package com.bytedance.android.ecom.arch.slice.render.context;

import X.C0CQK;
import X.C0DZ4;
import X.C1870860yfx;
import X.C1895570zJo;
import X.C1895840zKF;
import X.C1896110zKg;
import X.C1896180zKn;
import X.C1896230zKs;
import X.C1896530zLM;
import X.InterfaceC1896300zKz;
import X.InterfaceC1896310zL0;
import X.InterfaceC1896360zL5;
import X.InterfaceC615100Nxh;
import X.RunnableC1896260zKv;
import X.RunnableC321200Cbj;
import android.content.Context;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.expr.ISlcExprEnv;
import com.bytedance.android.ecom.arch.slice.action.ISlcActionListener;
import com.bytedance.android.ecom.arch.slice.action.SlcActionInfo;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprContext;
import com.bytedance.android.ecom.arch.slice.render.ISlcCreateViewNotify;
import com.bytedance.android.ecom.arch.slice.render.ISlcTemplateProvider;
import com.bytedance.android.ecom.arch.slice.render.SlcCreateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateCreateResult;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateInfo;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.arch.slice.render.api.ISliceRenderConfig;
import com.bytedance.android.ecom.arch.slice.render.cache.TemplateViewPool;
import com.bytedance.android.ecom.arch.slice.render.context.SlcHook;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.elements.asyncimage.ISlcImageLoaderHook;
import com.bytedance.android.ecom.arch.slice.render.event.performance.SlcCreateViewEvent;
import com.bytedance.android.ecom.arch.slice.render.util.SlcOsUtils;
import com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt;
import com.bytedance.android.ecom.arch.slice.render.util.keyboard.SlcKeyboardMonitor;
import com.bytedance.android.ecom.arch.slice.render.widget.SlcRootView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.facebook.yoga.YogaNode;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS20S1500000_37;
import kotlin.jvm.internal.ALambdaS213S1100000_37;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public class SlcRenderContext {
    public static final C0CQK Companion = new Object() { // from class: X.0CQK
    };
    public ArrayList<InterfaceC615100Nxh> _bindDataListeners;
    public Map<String, ? extends Object> _globalProps;
    public ISlcViewManager _placeHolderVM;
    public final ArrayList<ISlcActionListener> actionListeners;
    public final HashMap<String, String> animCache;
    public final HashMap<String, Object> animPropValues;
    public final String biz;
    public boolean clickDebounceDefaultValue;
    public int clickInterval;
    public final Context context;
    public BaseSlcViewManager<?> curFocusedElement;
    public Map<String, ? extends Object> customEventParams;
    public Map<String, ? extends Object> customGlobalProps;
    public SlcDisplayMetrics displayMetrics;
    public boolean drawableResetPreFetch;
    public final SlcTemplateContext emptyTemplateContext;
    public boolean enableBlurView;
    public boolean enableFilterDisplayNone;
    public boolean enableHitSlop;
    public boolean enableImageOpt;
    public boolean enableInputFormat;
    public boolean enableInputLynxTypeface;
    public boolean enableLazyAddChildren;
    public boolean enableLynxTypeface;
    public boolean enableMeasureTwiceOpt;
    public boolean enableNewFindViewByKey;
    public boolean enableTouchEvent;
    public boolean enableViewPool;
    public long exposureInterval;
    public final HashMap<String, C1895840zKF> exposureItems;
    public final SlcExprContext exprContext;
    public boolean fixAnimationAttach;
    public boolean fixConsumeDisableClick;
    public boolean fixExposureVisibleCheck;
    public boolean fixForceFilterDisplayNone;
    public boolean fixListItemWidthPercent100;
    public boolean fixScrollClick;
    public boolean forceEnableFilterDisplayNone;
    public int frescoFadeDuration;
    public SlcHook hook;
    public String imageBizTag;
    public ISlcImageLoaderHook imageLoaderHook;
    public boolean inFirstScreen;
    public boolean isPreRender;
    public SlcKeyboardMonitor keyboardMonitor;
    public volatile boolean keyboardMonitorInitialized;
    public String logId;
    public SlcOnBlurAdapterInfo onBlurAdapterInfo;
    public InterfaceC1896310zL0 scaleProvider;
    public final ConcurrentHashMap<Object, Object> services;
    public ISlcTemplateProvider templateProvider;
    public final HashMap<Long, C1896110zKg> timers;
    public boolean useImageLoaderHook;
    public final TemplateViewPool viewPool;

    public final HashMap<String, String> getAnimCache$slice_render_release() {
        return this.animCache;
    }

    public final HashMap<String, Object> getAnimPropValues$slice_render_release() {
        return this.animPropValues;
    }

    public final ArrayList<InterfaceC615100Nxh> getBindDataListeners$slice_render_release() {
        return this._bindDataListeners;
    }

    public final String getBiz() {
        return this.biz;
    }

    public final boolean getClickDebounceDefaultValue() {
        return this.clickDebounceDefaultValue;
    }

    public final int getClickInterval() {
        return this.clickInterval;
    }

    public final Context getContext() {
        return this.context;
    }

    public final BaseSlcViewManager<?> getCurFocusedElement$slice_render_release() {
        return this.curFocusedElement;
    }

    public final Map<String, Object> getCustomEventParams() {
        return this.customEventParams;
    }

    public final Map<String, Object> getCustomGlobalProps$slice_render_release() {
        return this.customGlobalProps;
    }

    public final SlcDisplayMetrics getDisplayMetrics() {
        return this.displayMetrics;
    }

    public final boolean getDrawableResetPreFetch() {
        return this.drawableResetPreFetch;
    }

    public final SlcTemplateContext getEmptyTemplateContext$slice_render_release() {
        return this.emptyTemplateContext;
    }

    public final boolean getEnableBlurView$slice_render_release() {
        return this.enableBlurView;
    }

    public final boolean getEnableHitSlop() {
        return this.enableHitSlop;
    }

    public final boolean getEnableImageOpt() {
        return this.enableImageOpt;
    }

    public final boolean getEnableInputFormat() {
        return this.enableInputFormat;
    }

    public final boolean getEnableInputLynxTypeface() {
        return this.enableInputLynxTypeface;
    }

    public final boolean getEnableLazyAddChildren() {
        return this.enableLazyAddChildren;
    }

    public final boolean getEnableLynxTypeface() {
        return this.enableLynxTypeface;
    }

    public final boolean getEnableMeasureTwiceOpt() {
        return this.enableMeasureTwiceOpt;
    }

    public final boolean getEnableNewFindViewByKey() {
        return this.enableNewFindViewByKey;
    }

    public final boolean getEnableTouchEvent() {
        return this.enableTouchEvent;
    }

    public final boolean getEnableViewPool$slice_render_release() {
        return this.enableViewPool;
    }

    public final long getExposureInterval() {
        return this.exposureInterval;
    }

    public final HashMap<String, C1895840zKF> getExposureItems$slice_render_release() {
        return this.exposureItems;
    }

    public final SlcExprContext getExprContext() {
        return this.exprContext;
    }

    public final boolean getFixAnimationAttach() {
        return this.fixAnimationAttach;
    }

    public final boolean getFixListItemWidthPercent100() {
        return this.fixListItemWidthPercent100;
    }

    public final int getFrescoFadeDuration() {
        return this.frescoFadeDuration;
    }

    public final SlcHook getHook() {
        return this.hook;
    }

    public final String getImageBizTag() {
        return this.imageBizTag;
    }

    public final ISlcImageLoaderHook getImageLoaderHook() {
        return this.imageLoaderHook;
    }

    public final boolean getInFirstScreen() {
        return this.inFirstScreen;
    }

    public final String getLogId() {
        return this.logId;
    }

    public final SlcOnBlurAdapterInfo getOnBlurAdapterInfo() {
        return this.onBlurAdapterInfo;
    }

    public final InterfaceC1896310zL0 getScaleProvider() {
        return this.scaleProvider;
    }

    public final ISlcTemplateProvider getTemplateProvider() {
        return this.templateProvider;
    }

    public final boolean getUseImageLoaderHook() {
        return this.useImageLoaderHook;
    }

    public final boolean isPreRender() {
        return this.isPreRender;
    }

    private final SlcCreateViewEvent beginCreate() {
        SlcCreateViewEvent slcCreateViewEvent = new SlcCreateViewEvent();
        slcCreateViewEvent.setFirstScreen(this.inFirstScreen);
        slcCreateViewEvent.start();
        return slcCreateViewEvent;
    }

    private final void updateViewPoolStatus() {
        if (getEnableViewPool$slice_render_release()) {
            this.viewPool.LIZJ();
        } else {
            this.viewPool.LIZ();
        }
    }

    public final void checkInitKeyboardMonitor$slice_render_release() {
        SlcOnBlurAdapterInfo slcOnBlurAdapterInfo = this.onBlurAdapterInfo;
        if (slcOnBlurAdapterInfo != null && slcOnBlurAdapterInfo.LIZ && !this.keyboardMonitorInitialized) {
            SlcOsUtils.executeOnUIThread(new ALambdaS562S0200000_37(this, slcOnBlurAdapterInfo, 2));
        }
    }

    public final long getCurrentServerTimeMs() {
        Object service;
        ISlcExprEnv exprEnv = this.exprContext.getExprEnv();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (exprEnv != null) {
            service = exprEnv.getService();
        } else {
            service = null;
        }
        return jCurrentTimeMillis - (C0DZ4.LJIIJ(0L, service) * 1000);
    }

    public final Map<String, Object> getGlobalProps$slice_render_release() {
        Map<String, ? extends Object> map = this._globalProps;
        if (map == null) {
            SliceRender sliceRender = SliceRender.INSTANCE;
            Context context = this.context;
            SlcDisplayMetrics slcDisplayMetrics = this.displayMetrics;
            Map<String, ? extends Object> map2 = this.customGlobalProps;
            sliceRender.getClass();
            Map<String, ? extends Object> mapLIZJ = SliceRender.LIZJ(context, slcDisplayMetrics, map2);
            this._globalProps = mapLIZJ;
            return mapLIZJ;
        }
        return map;
    }

    private final ISlcViewManager getPlaceHolderVM() {
        ISlcViewManager iSlcViewManager = this._placeHolderVM;
        if (iSlcViewManager == null) {
            BaseSlcViewManager<?> baseSlcViewManagerCreateByType = this.emptyTemplateContext.createByType(new SlcElement("View", null, null, null, null, null, null, null, null, null, null, null, null, null).getType(), true);
            this._placeHolderVM = baseSlcViewManagerCreateByType;
            return baseSlcViewManagerCreateByType;
        }
        return iSlcViewManager;
    }

    private final void setSlcOptSwitch() {
        JSONObject jSONObjectProvideSliceSwitch;
        ISliceRenderConfig config = SliceRender.INSTANCE.getConfig();
        if (config != null && (jSONObjectProvideSliceSwitch = config.provideSliceSwitch()) != null) {
            this.enableLazyAddChildren = jSONObjectProvideSliceSwitch.optBoolean("enable_lazy_add_children", true);
            this.enableViewPool = jSONObjectProvideSliceSwitch.optBoolean("enable_view_pool", true);
            this.enableNewFindViewByKey = jSONObjectProvideSliceSwitch.optBoolean("enable_new_findview_by_key", true);
            this.enableLynxTypeface = jSONObjectProvideSliceSwitch.optBoolean("enable_lynx_typeface", true);
            this.enableInputLynxTypeface = jSONObjectProvideSliceSwitch.optBoolean("enable_input_lynx_typeface", true);
            C1895570zJo.LJIILJJIL = jSONObjectProvideSliceSwitch.optBoolean("disable_radius_provider", false);
            this.enableMeasureTwiceOpt = jSONObjectProvideSliceSwitch.optBoolean("enable_measure_twice_opt", false);
            this.useImageLoaderHook = jSONObjectProvideSliceSwitch.optBoolean("use_image_loader_hook", false);
            this.enableImageOpt = jSONObjectProvideSliceSwitch.optBoolean("enable_image_opt", true);
            this.enableInputFormat = jSONObjectProvideSliceSwitch.optBoolean("enable_input_format", true);
            this.enableFilterDisplayNone = jSONObjectProvideSliceSwitch.optBoolean("enable_filter_display_none", true);
            this.forceEnableFilterDisplayNone = jSONObjectProvideSliceSwitch.optBoolean("force_enable_filter_display_none", true);
            this.fixForceFilterDisplayNone = jSONObjectProvideSliceSwitch.optBoolean("fix_force_filter_display_none", true);
            this.fixConsumeDisableClick = jSONObjectProvideSliceSwitch.optBoolean("fix_consume_disable_click", true);
            this.fixScrollClick = jSONObjectProvideSliceSwitch.optBoolean("fix_scroll_click", true);
            this.fixExposureVisibleCheck = jSONObjectProvideSliceSwitch.optBoolean("fix_exposure_visible_check", true);
            this.fixListItemWidthPercent100 = jSONObjectProvideSliceSwitch.optBoolean("fix_list_item_width_percent_100", true);
            this.drawableResetPreFetch = jSONObjectProvideSliceSwitch.optBoolean("drawable_reset_pre_fetch", false);
            this.enableBlurView = jSONObjectProvideSliceSwitch.optBoolean("enable_blur_view", true);
            this.fixAnimationAttach = jSONObjectProvideSliceSwitch.optBoolean("fix_animation_attach", true);
        }
    }

    public void destroy() {
        InterfaceC1896300zKz interfaceC1896300zKz;
        setEnabledViewPool(false);
        SlcKeyboardMonitor slcKeyboardMonitor = this.keyboardMonitor;
        if (slcKeyboardMonitor != null) {
            slcKeyboardMonitor.LJ = true;
            if (slcKeyboardMonitor.LJIIIIZZ) {
                C1896530zLM c1896530zLM = slcKeyboardMonitor.LJFF;
                if (c1896530zLM != null && (interfaceC1896300zKz = slcKeyboardMonitor.LJIIIZ) != null) {
                    interfaceC1896300zKz.LIZ(c1896530zLM);
                }
            } else {
                ViewTreeObserver viewTreeObserver = slcKeyboardMonitor.LJII.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, slcKeyboardMonitor.LIZJ);
                }
                slcKeyboardMonitor.LIZJ = null;
            }
            slcKeyboardMonitor.LIZ.clear();
        }
        Iterator<Map.Entry<Long, C1896110zKg>> it = this.timers.entrySet().iterator();
        while (it.hasNext()) {
            C1896110zKg value = it.next().getValue();
            value.LIZ = true;
            value.LIZIZ = false;
            QmiHandler.removeCallbacks2(value.LJ, value.LJFF);
        }
        for (Map.Entry<Object, Object> entry : this.services.entrySet()) {
            if (entry.getValue() instanceof InterfaceC1896360zL5) {
                Object value2 = entry.getValue();
                if (value2 != null) {
                    ((InterfaceC1896360zL5) value2).close();
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.ecom.arch.slice.render.ISlcAutoCloseableService");
                }
            }
        }
        ISlcTemplateProvider iSlcTemplateProvider = this.templateProvider;
        if (iSlcTemplateProvider != null) {
            iSlcTemplateProvider.release();
        }
    }

    public final void setClickDebounceDefaultValue(boolean z) {
        this.clickDebounceDefaultValue = z;
    }

    public final void setClickInterval(int i) {
        this.clickInterval = i;
    }

    public final void setCurFocusedElement$slice_render_release(BaseSlcViewManager<?> baseSlcViewManager) {
        this.curFocusedElement = baseSlcViewManager;
    }

    public final void setCustomEventParams(Map<String, ? extends Object> map) {
        this.customEventParams = map;
    }

    public final void setCustomGlobalProps$slice_render_release(Map<String, ? extends Object> map) {
        this.customGlobalProps = map;
    }

    public final void setDisplayMetrics(SlcDisplayMetrics slcDisplayMetrics) {
        this.displayMetrics = slcDisplayMetrics;
    }

    public final void setDrawableResetPreFetch(boolean z) {
        this.drawableResetPreFetch = z;
    }

    public final void setEnableBlurView$slice_render_release(boolean z) {
        this.enableBlurView = z;
    }

    public final void setEnableHitSlop(boolean z) {
        this.enableHitSlop = z;
    }

    public final void setEnableImageOpt(boolean z) {
        this.enableImageOpt = z;
    }

    public final void setEnableInputFormat(boolean z) {
        this.enableInputFormat = z;
    }

    public final void setEnableInputLynxTypeface(boolean z) {
        this.enableInputLynxTypeface = z;
    }

    public final void setEnableLazyAddChildren(boolean z) {
        this.enableLazyAddChildren = z;
    }

    public final void setEnableLynxTypeface(boolean z) {
        this.enableLynxTypeface = z;
    }

    public final void setEnableMeasureTwiceOpt(boolean z) {
        this.enableMeasureTwiceOpt = z;
    }

    public final void setEnableNewFindViewByKey(boolean z) {
        this.enableNewFindViewByKey = z;
    }

    public final void setEnableTouchEvent(boolean z) {
        this.enableTouchEvent = z;
    }

    public final void setEnableViewPool$slice_render_release(boolean z) {
        this.enableViewPool = z;
    }

    public final void setExposureInterval(long j) {
        this.exposureInterval = j;
    }

    public final void setFixAnimationAttach(boolean z) {
        this.fixAnimationAttach = z;
    }

    public final void setFixListItemWidthPercent100(boolean z) {
        this.fixListItemWidthPercent100 = z;
    }

    public final void setFrescoFadeDuration(int i) {
        this.frescoFadeDuration = i;
    }

    public final void setHook(SlcHook slcHook) {
        this.hook = slcHook;
    }

    public final void setImageBizTag(String str) {
        this.imageBizTag = str;
    }

    public final void setImageLoaderHook(ISlcImageLoaderHook iSlcImageLoaderHook) {
        this.imageLoaderHook = iSlcImageLoaderHook;
    }

    public final void setInFirstScreen(boolean z) {
        this.inFirstScreen = z;
    }

    public final void setLogId(String str) {
        this.logId = str;
    }

    public final void setPreRender(boolean z) {
        this.isPreRender = z;
    }

    public final void setScaleProvider(InterfaceC1896310zL0 interfaceC1896310zL0) {
        this.scaleProvider = interfaceC1896310zL0;
    }

    public final void setTemplateProvider(ISlcTemplateProvider iSlcTemplateProvider) {
        this.templateProvider = iSlcTemplateProvider;
    }

    public final void setUseImageLoaderHook(boolean z) {
        this.useImageLoaderHook = z;
    }

    public final void addActionListener(ISlcActionListener iSlcActionListener) {
        this.actionListeners.add(iSlcActionListener);
    }

    public final Object getService(Object obj) {
        return this.services.get(obj);
    }

    public final void removeActionListener(ISlcActionListener iSlcActionListener) {
        this.actionListeners.remove(iSlcActionListener);
    }

    public final void unregisterService(Object obj) {
        this.services.remove(obj);
    }

    public final void registerKeyboardListener(SlcKeyboardMonitor.IKeyboardBehaviorListener iKeyboardBehaviorListener) {
        SlcOsUtils.executeOnUIThread(new ALambdaS562S0200000_37(this, iKeyboardBehaviorListener, 3));
    }

    public final void removeBindDataListener(InterfaceC615100Nxh interfaceC615100Nxh) {
        SlcDebug.assertMainThread();
        ArrayList<InterfaceC615100Nxh> arrayList = this._bindDataListeners;
        if (arrayList != null) {
            arrayList.remove(interfaceC615100Nxh);
        }
    }

    public final void unRegisterKeyboardListener(SlcKeyboardMonitor.IKeyboardBehaviorListener iKeyboardBehaviorListener) {
        SlcOsUtils.executeOnUIThread(new ALambdaS562S0200000_37(this, iKeyboardBehaviorListener, 4));
    }

    public final void addBindDataListener(InterfaceC615100Nxh interfaceC615100Nxh) {
        SlcDebug.assertMainThread();
        ArrayList<InterfaceC615100Nxh> arrayList = this._bindDataListeners;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this._bindDataListeners = arrayList;
        }
        arrayList.add(interfaceC615100Nxh);
    }

    public final void clearFocus(boolean z) {
        BaseSlcViewManager<?> baseSlcViewManager;
        SlcOnBlurAdapterInfo slcOnBlurAdapterInfo = this.onBlurAdapterInfo;
        if ((slcOnBlurAdapterInfo == null || !slcOnBlurAdapterInfo.LIZ || z) && (baseSlcViewManager = this.curFocusedElement) != null) {
            baseSlcViewManager.setFocusState$slice_render_release(false);
        }
    }

    public final void doBeforeHandleAction$slice_render_release(SlcActionInfo slcActionInfo) {
        if (this.actionListeners.isEmpty()) {
            return;
        }
        Iterator<ISlcActionListener> it = this.actionListeners.iterator();
        while (it.hasNext()) {
            it.next().onBeforeHandleAction(slcActionInfo);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Cbj] */
    public final void postOnBgSingleExecutor$slice_render_release(Function0<Unit> function0) {
        ExecutorService bgSingleExecutor = SliceRender.INSTANCE.getBgSingleExecutor();
        if (function0 != null) {
            function0 = new RunnableC321200Cbj(function0);
        }
        bgSingleExecutor.execute((Runnable) function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Cbj] */
    public final void postOnLogThread$slice_render_release(Function0<Unit> function0) {
        ExecutorService logExecutor = SliceRender.INSTANCE.getLogExecutor();
        if (function0 != null) {
            function0 = new RunnableC321200Cbj(function0);
        }
        logExecutor.execute((Runnable) function0);
    }

    public final void setCustomGlobalProps(Map<String, ? extends Object> map) {
        if (this.customGlobalProps == null) {
            this.customGlobalProps = map;
        } else {
            if (!SlcDebug.isDebug()) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this.context, "无效设置，setCustomGlobalProps，只有首次生效", 0));
        }
    }

    public final void setEnabledViewPool(boolean z) {
        if (this.enableViewPool != z) {
            this.enableViewPool = z;
            if (getEnableViewPool$slice_render_release()) {
                this.viewPool.LIZJ();
            } else {
                this.viewPool.LIZ();
            }
        }
    }

    public final void setServerTime(long j) {
        this.exprContext.registerService("slc_server_time", Long.valueOf((System.currentTimeMillis() / 1000) - j));
    }

    public final void dispatchTouchEvent(MotionEvent motionEvent) {
        BaseSlcViewManager<?> baseSlcViewManager = this.curFocusedElement;
        SlcOnBlurAdapterInfo slcOnBlurAdapterInfo = this.onBlurAdapterInfo;
        if (slcOnBlurAdapterInfo != null && slcOnBlurAdapterInfo.LIZ && motionEvent != null && baseSlcViewManager != null) {
            View view = baseSlcViewManager.getView();
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1 && actionMasked != 3) {
                    if (actionMasked != 5) {
                        if (actionMasked != 6) {
                            return;
                        }
                    }
                }
                if (SlcViewExtensionsKt.LJI(view, motionEvent)) {
                    return;
                }
                baseSlcViewManager.setFocusState$slice_render_release(false);
                return;
            }
            if (SlcViewExtensionsKt.LJI(view, motionEvent)) {
                return;
            }
            baseSlcViewManager.setFocusState$slice_render_release(false);
        }
    }

    public final C1896110zKg getTimer$slice_render_release(long j) {
        C1896110zKg c1896110zKg = this.timers.get(Long.valueOf(j));
        if (c1896110zKg == null || c1896110zKg.LIZ) {
            C1896110zKg c1896110zKg2 = new C1896110zKg(j);
            this.timers.put(Long.valueOf(j), c1896110zKg2);
            return c1896110zKg2;
        }
        return c1896110zKg;
    }

    public final void setOnBlurAdapterInfo(SlcOnBlurAdapterInfo slcOnBlurAdapterInfo) {
        if (slcOnBlurAdapterInfo != null && slcOnBlurAdapterInfo.LIZ && slcOnBlurAdapterInfo.LIZIZ == null) {
            logEvent$slice_render_release("slice_render_error", new ALambdaS213S1100000_37(this, "The content View in the onBlur adaptation information is null", 0));
            C1896230zKs.LIZ(new C1896230zKs("CUSTOM_ERROR", "content_view_null", "The content View in the onBlur adaptation information is null", null, null, null, 56), this.emptyTemplateContext, null, false, 6);
        }
        this.onBlurAdapterInfo = slcOnBlurAdapterInfo;
    }

    public final void registerService(Object obj, Object obj2) {
        this.services.put(obj, obj2);
    }

    public final void logErrorEvent$slice_render_release(final String str, final Function0<? extends Map<String, ? extends Object>> function0) {
        SliceRender.INSTANCE.getLogExecutor().execute(new Runnable() { // from class: X.0zKu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Map<String, ? extends Object> map = (Map) function0.invoke();
                ISliceRenderConfig config = SliceRender.INSTANCE.getConfig();
                if (config != null) {
                    config.logEvent(str, map);
                }
                SlcHook hook = this.a.getHook();
                if (hook != null) {
                    hook.LIZIZ();
                }
            }
        });
    }

    public final void logEvent$slice_render_release(final String str, final Function0<? extends Map<String, ? extends Object>> function0) {
        SliceRender.INSTANCE.getLogExecutor().execute(new Runnable() { // from class: X.0DwI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ISliceRenderConfig config = SliceRender.INSTANCE.getConfig();
                if (config != null) {
                    config.logEvent(str, (Map) function0.invoke());
                }
            }
        });
    }

    public final void logPerfEvent$slice_render_release(String str, Function0<? extends Map<String, ? extends Object>> function0) {
        SliceRender.INSTANCE.getLogExecutor().execute(new RunnableC1896260zKv(this, function0, str));
    }

    public final View findViewBySliceKey(View view, String str) {
        SlcTemplateContext templateContext;
        BaseSlcViewManager<?> root$slice_render_release;
        View view2;
        BaseSlcViewManager<?> baseSlcViewManagerFindViewManagerBySliceKey;
        ISlcViewManager iSlcViewManagerLIZJ = SlcViewExtensionsKt.LIZJ(view);
        if (iSlcViewManagerLIZJ != null) {
            templateContext = iSlcViewManagerLIZJ.getTemplateContext();
        } else {
            templateContext = null;
        }
        if (this.enableNewFindViewByKey) {
            if (templateContext == null || (baseSlcViewManagerFindViewManagerBySliceKey = templateContext.findViewManagerBySliceKey(str)) == null) {
                return null;
            }
            return baseSlcViewManagerFindViewManagerBySliceKey.getView();
        }
        if (templateContext == null || (root$slice_render_release = templateContext.getRoot$slice_render_release()) == null || (view2 = root$slice_render_release.getView()) == null) {
            return null;
        }
        return SlcViewExtensionsKt.LIZLLL(view2, str);
    }

    public final void logEventSync$slice_render_release(String str, Map<String, ? extends Object> map) {
        if (SlcDebug.isDebug() && Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            throw new IllegalStateException("必须执行在子线程");
        }
        ISliceRenderConfig config = SliceRender.INSTANCE.getConfig();
        if (config != null) {
            config.logEvent(str, map);
        }
    }

    private final SlcTemplateViewInfo createEmptyViewInfo(SlcRenderContext slcRenderContext, SlcTemplateInfo slcTemplateInfo) {
        boolean zLIZ = SlcOsUtils.LIZ();
        SlcTemplateContext slcTemplateContext = new SlcTemplateContext(slcRenderContext, slcTemplateInfo);
        slcTemplateContext.inMainThread = zLIZ;
        YogaNode yogaNodeLJ = C1870860yfx.LJ(slcRenderContext.getPlaceHolderVM(), false);
        yogaNodeLJ.setHeight(1.0f);
        yogaNodeLJ.setWidth(1.0f);
        yogaNodeLJ.setMeasureFunction(null);
        SlcRootView slcRootView = new SlcRootView(slcRenderContext.context);
        YogaNode yogaNode = slcRootView.a;
        if (yogaNode != null) {
            yogaNode.addChildAt(yogaNodeLJ, yogaNode.getChildCount());
        }
        slcRootView.j = yogaNodeLJ;
        slcRootView.setCreateLayoutListener$slice_render_release(slcTemplateContext._perfManager.LJ);
        return new SlcTemplateViewInfo(slcTemplateContext, slcRootView);
    }

    public final SlcTemplateViewInfo createView(SlcCreateViewInfo slcCreateViewInfo, ISlcCreateViewNotify iSlcCreateViewNotify) {
        SlcCreateViewEvent slcCreateViewEventBeginCreate = beginCreate();
        new Ref.ObjectRef();
        C1896180zKn c1896180zKn = new C1896180zKn(new WeakReference(this), slcCreateViewEventBeginCreate, slcCreateViewInfo);
        if (iSlcCreateViewNotify != null) {
            c1896180zKn.LIZJ = new WeakReference<>(iSlcCreateViewNotify);
        }
        ISlcTemplateProvider iSlcTemplateProvider = this.templateProvider;
        if (iSlcTemplateProvider != null) {
            iSlcTemplateProvider.loadTemplate(slcCreateViewInfo, this.customEventParams, c1896180zKn);
        } else {
            SlcDebug.assertNotPossible(null, new ALambdaS868S0100000_37(this, 9));
        }
        SlcTemplateViewInfo slcTemplateViewInfo = c1896180zKn.LIZ;
        if (slcTemplateViewInfo == null) {
            String str = null;
            SlcTemplateViewInfo slcTemplateViewInfoCreateEmptyViewInfo = createEmptyViewInfo(this, new SlcTemplateInfo(slcCreateViewInfo.getUrl(), slcCreateViewInfo.getName(), slcCreateViewInfo.getVersion(), str, str, 120));
            c1896180zKn.LIZIZ = new WeakReference<>(slcTemplateViewInfoCreateEmptyViewInfo);
            return slcTemplateViewInfoCreateEmptyViewInfo;
        }
        return slcTemplateViewInfo;
    }

    public SlcRenderContext(Context context, String str, SlcExprContext slcExprContext) {
        this.context = context;
        this.biz = str;
        this.exprContext = slcExprContext;
        TemplateViewPool templateViewPool = new TemplateViewPool(this);
        this.viewPool = templateViewPool;
        this.emptyTemplateContext = new SlcTemplateContext(this, null);
        this.displayMetrics = SlcDisplayMetrics.Companion.getDefaultDisplayMetrics();
        this.enableLynxTypeface = true;
        this.enableInputLynxTypeface = true;
        this.clickInterval = LivePhotoEditExperiments.DEFAULT;
        this.services = new ConcurrentHashMap<>();
        this.exposureInterval = 100L;
        this.exposureItems = new HashMap<>();
        this.animPropValues = new HashMap<>();
        this.animCache = new HashMap<>();
        this.enableViewPool = true;
        this.frescoFadeDuration = -1;
        this.enableLazyAddChildren = true;
        this.enableHitSlop = true;
        this.enableFilterDisplayNone = true;
        this.forceEnableFilterDisplayNone = true;
        this.fixForceFilterDisplayNone = true;
        this.fixConsumeDisableClick = true;
        this.fixScrollClick = true;
        this.fixExposureVisibleCheck = true;
        this.fixListItemWidthPercent100 = true;
        this.fixAnimationAttach = true;
        this.enableNewFindViewByKey = true;
        this.enableInputFormat = true;
        this.enableImageOpt = true;
        this.enableBlurView = true;
        this.timers = new HashMap<>();
        this.actionListeners = new ArrayList<>();
        SlcDebug.LIZ(SlcOsUtils.getActivity(context) != null, null, (AnonymousClass1) new Function0<String>() { // from class: com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext.1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                return "context 不是一个 Activity context";
            }
        });
        setSlcOptSwitch();
        if (getEnableViewPool$slice_render_release()) {
            templateViewPool.LIZJ();
        } else {
            templateViewPool.LIZ();
        }
    }

    public static /* synthetic */ void clearFocus$default(SlcRenderContext slcRenderContext, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                z = false;
            }
            slcRenderContext.clearFocus(z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clearFocus");
    }

    private final void logCreateEvent(final SlcCreateViewEvent slcCreateViewEvent, final SlcTemplateContext slcTemplateContext, final SlcTemplateCreateResult slcTemplateCreateResult, final boolean z) {
        slcCreateViewEvent.end();
        slcTemplateContext._perfManager.LIZ = slcCreateViewEvent;
        SliceRender.INSTANCE.getLogExecutor().execute(new Runnable() { // from class: X.0zKq
            public CallbackRunnable _d_p;
            public final /* synthetic */ String b = "slice_create_view";

            @Override // java.lang.Runnable
            public final void run() {
                long j;
                int i;
                slcCreateViewEvent.setSuccess(z);
                SlcCreateViewEvent slcCreateViewEvent2 = slcCreateViewEvent;
                SlcTemplateCreateResult slcTemplateCreateResult2 = slcTemplateCreateResult;
                if (slcTemplateCreateResult2 != null) {
                    j = slcTemplateCreateResult2.LIZLLL;
                } else {
                    j = 0;
                }
                slcCreateViewEvent2.setGeckoVersion(j);
                SlcCreateViewEvent slcCreateViewEvent3 = slcCreateViewEvent;
                SlcTemplateCreateResult slcTemplateCreateResult3 = slcTemplateCreateResult;
                if (slcTemplateCreateResult3 != null) {
                    i = slcTemplateCreateResult3.LJ;
                } else {
                    i = 0;
                }
                slcCreateViewEvent3.setGeckoErrorCode(i);
                Map<String, ? extends Object> mapBuildParams = slcCreateViewEvent.buildParams(slcTemplateContext, false);
                ISliceRenderConfig config = SliceRender.INSTANCE.getConfig();
                if (config != null) {
                    config.logEvent(this.b, mapBuildParams);
                }
                SlcHook hook = this.a.getHook();
                if (hook != null) {
                    hook.LIZ(this.b, mapBuildParams);
                }
            }
        });
    }

    public static /* synthetic */ SlcTemplateViewInfo createView$default(SlcRenderContext slcRenderContext, SlcCreateViewInfo slcCreateViewInfo, ISlcCreateViewNotify iSlcCreateViewNotify, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                iSlcCreateViewNotify = null;
            }
            return slcRenderContext.createView(slcCreateViewInfo, iSlcCreateViewNotify);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createView");
    }

    public final void logCreateErrorEvent(SlcCreateViewEvent slcCreateViewEvent, SlcTemplateInfo slcTemplateInfo, SlcTemplateCreateResult slcTemplateCreateResult, String str, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create slice view failure:");
        sb.append(str);
        sb.append(",template name:");
        sb.append(slcTemplateInfo.LIZIZ);
        String strRelease = StringBuilderCache.release(sb);
        SlcTemplateContext slcTemplateContext = new SlcTemplateContext(this, slcTemplateInfo);
        logCreateEvent(slcCreateViewEvent, slcTemplateContext, slcTemplateCreateResult, false);
        slcTemplateContext.getRenderContext().postOnLogThread$slice_render_release(new ALambdaS20S1500000_37(this, strRelease, slcTemplateCreateResult, slcTemplateContext, th, slcCreateViewEvent, 0));
    }

    public static /* synthetic */ void logCreateEvent$default(SlcRenderContext slcRenderContext, SlcCreateViewEvent slcCreateViewEvent, SlcTemplateContext slcTemplateContext, SlcTemplateCreateResult slcTemplateCreateResult, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 8) != 0) {
                z = true;
            }
            slcRenderContext.logCreateEvent(slcCreateViewEvent, slcTemplateContext, slcTemplateCreateResult, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logCreateEvent");
    }

    public static /* synthetic */ void logCreateErrorEvent$default(SlcRenderContext slcRenderContext, SlcCreateViewEvent slcCreateViewEvent, SlcTemplateInfo slcTemplateInfo, SlcTemplateCreateResult slcTemplateCreateResult, String str, Throwable th, int i, Object obj) {
        if (obj == null) {
            if ((i & 16) != 0) {
                th = null;
            }
            slcRenderContext.logCreateErrorEvent(slcCreateViewEvent, slcTemplateInfo, slcTemplateCreateResult, str, th);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logCreateErrorEvent");
    }
}
