package com.bytedance.android.ecom.arch.slice.render.context;

import X.C0DZ4;
import X.C1895770zK8;
import X.C1895850zKG;
import X.C1896110zKg;
import X.C1896230zKs;
import X.C1896240zKt;
import X.C1896270zKw;
import X.C1896280zKx;
import X.C1896320zL1;
import X.C359400DwF;
import X.InterfaceC1896310zL0;
import X.InterfaceC615100Nxh;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.action.SlcActionInfo;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprContext;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprErrorInfo;
import com.bytedance.android.ecom.arch.slice.render.ISlcActionHandler;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateConfig;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateInfo;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.arch.slice.render.api.ISliceRenderConfig;
import com.bytedance.android.ecom.arch.slice.render.api.SlcLogBuilder;
import com.bytedance.android.ecom.arch.slice.render.cache.DefaultViewManagerPool$fillElementPool$1;
import com.bytedance.android.ecom.arch.slice.render.cache.TemplateViewPool;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.event.SlcPerfManager;
import com.bytedance.android.ecom.arch.slice.render.event.performance.SlcRenderErrorEvent;
import com.bytedance.android.ecom.arch.slice.render.exposure.SlcTemplateExposureMgr;
import com.bytedance.android.ecom.arch.slice.render.util.SlcOsUtils;
import com.bytedance.android.ecom.arch.slice.render.widget.animation.SlcAnimationHelper;
import com.bytedance.android.ecom.arch.slice.template.JsonTemplate;
import com.bytedance.android.ecom.arch.slice.utils.SlcLogUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS164S1200000_37;
import kotlin.jvm.internal.ALambdaS213S1100000_37;
import kotlin.jvm.internal.ALambdaS311S0300000_37;
import kotlin.jvm.internal.ALambdaS49S0301000_37;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.ALambdaS94S0210000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class SlcTemplateContext {
    public static final C1896320zL1 Companion = new Object() { // from class: X.0zL1
    };
    public HashMap<String, C1895770zK8> _animationDataMap;
    public SlcTemplateExposureMgr _exposureMgr;
    public Map<String, ? extends Object> _globalProps;
    public String _imageCallerBizTag;
    public SlcDisplayMetrics _templateDisplayMetrics;
    public HashMap<Object, Object> _templateServices;
    public ISlcActionHandler actionHandler;
    public int activeStyleCount;
    public int bindCount;
    public int bindFailCount;
    public Map<String, ? extends Object> dataCtx;
    public boolean hadSetHandler;
    public boolean isCreateByPreload;
    public boolean isPreloading;
    public boolean isSetHandlerNull;
    public int measureCount;
    public int measureOptCount;
    public final SlcRenderContext renderContext;
    public BaseSlcViewManager<?> rootViewManager;
    public ArrayList<Runnable> runOnceOnAfterBind;
    public final SlcTemplateInfo templateInfo;
    public SlcTemplateViewInfo templateViewInfo;
    public String uniqueNodeId;
    public boolean inMainThread = true;
    public SlcPerfManager _perfManager = new SlcPerfManager(this);
    public final Function1<SlcExprErrorInfo, Unit> exprFailCallback = new ALambdaS921S0100000_37(this, 5);

    public final int getActiveStyleCount$slice_render_release() {
        return this.activeStyleCount;
    }

    public final int getBindCount$slice_render_release() {
        return this.bindCount;
    }

    public final int getBindFailCount$slice_render_release() {
        return this.bindFailCount;
    }

    public final Map<String, Object> getDataCtx() {
        return this.dataCtx;
    }

    public final int getMeasureCount$slice_render_release() {
        return this.measureCount;
    }

    public final int getMeasureOptCount$slice_render_release() {
        return this.measureOptCount;
    }

    public final SlcPerfManager getPerfManager$slice_render_release() {
        return this._perfManager;
    }

    public final SlcRenderContext getRenderContext() {
        return this.renderContext;
    }

    public final BaseSlcViewManager<?> getRoot$slice_render_release() {
        return this.rootViewManager;
    }

    public final SlcTemplateInfo getTemplateInfo() {
        return this.templateInfo;
    }

    public final String getUniqueNodeId() {
        return this.uniqueNodeId;
    }

    private final TemplateViewPool getViewPool() {
        return getRenderContext().viewPool;
    }

    public final void blockLayoutLogOnce$slice_render_release() {
        this._perfManager.LIZLLL = true;
    }

    public final Context getContext() {
        return this.renderContext.getContext();
    }

    private final HashMap<String, C1895770zK8> getAnimationDataMap() {
        HashMap<String, C1895770zK8> map = this._animationDataMap;
        if (map == null) {
            HashMap<String, C1895770zK8> map2 = new HashMap<>();
            this._animationDataMap = map2;
            return map2;
        }
        return map;
    }

    public final SlcExprContext getExprContext$slice_render_release() {
        return getRenderContext().getExprContext();
    }

    public final SlcDisplayMetrics getTemplateDisplayMetrics() {
        SlcDisplayMetrics slcDisplayMetrics = this._templateDisplayMetrics;
        if (slcDisplayMetrics == null) {
            SlcDisplayMetrics displayMetrics = getDisplayMetrics();
            this._templateDisplayMetrics = displayMetrics;
            return displayMetrics;
        }
        return slcDisplayMetrics;
    }

    public final String getTemplateFrom() {
        String str;
        SlcTemplateInfo slcTemplateInfo = this.templateInfo;
        if (slcTemplateInfo != null && (str = slcTemplateInfo.LJ) != null) {
            return str;
        }
        return "";
    }

    public final String getTemplateName() {
        String str;
        SlcTemplateInfo slcTemplateInfo = this.templateInfo;
        if (slcTemplateInfo != null && (str = slcTemplateInfo.LIZIZ) != null) {
            return str;
        }
        return "";
    }

    public final String getTemplateUrl() {
        String str;
        SlcTemplateInfo slcTemplateInfo = this.templateInfo;
        if (slcTemplateInfo != null && (str = slcTemplateInfo.LIZ) != null) {
            return str;
        }
        return "";
    }

    public final String getTemplateVersion() {
        String str;
        SlcTemplateInfo slcTemplateInfo = this.templateInfo;
        if (slcTemplateInfo != null && (str = slcTemplateInfo.LIZJ) != null) {
            return str;
        }
        return "";
    }

    private final float getCustomFontScale() {
        boolean z;
        InterfaceC1896310zL0 scaleProvider;
        String customScaleKey = getCustomScaleKey();
        if (customScaleKey != null && !StringsKt__StringsKt.isBlank(customScaleKey)) {
            z = false;
        } else {
            z = true;
        }
        if (z || (scaleProvider = this.renderContext.getScaleProvider()) == null) {
            return 0.0f;
        }
        return scaleProvider.LIZIZ(customScaleKey);
    }

    private final String getCustomScaleKey() {
        SlcElement element;
        SlcTemplateConfig config;
        BaseSlcViewManager<?> baseSlcViewManager = this.rootViewManager;
        if (baseSlcViewManager != null && (element = baseSlcViewManager.getElement()) != null && (config = element.getConfig()) != null) {
            return config.LIZ();
        }
        return null;
    }

    private final float getCustomViewScale() {
        boolean z;
        InterfaceC1896310zL0 scaleProvider;
        String customScaleKey = getCustomScaleKey();
        if (customScaleKey != null && !StringsKt__StringsKt.isBlank(customScaleKey)) {
            z = false;
        } else {
            z = true;
        }
        if (z || (scaleProvider = this.renderContext.getScaleProvider()) == null) {
            return 0.0f;
        }
        return scaleProvider.LIZ(customScaleKey);
    }

    private final String getImageCallerBizTag() {
        String str = this._imageCallerBizTag;
        if (str == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("slice_");
            sb.append(this.renderContext.getBiz());
            String strRelease = StringBuilderCache.release(sb);
            this._imageCallerBizTag = strRelease;
            return strRelease;
        }
        return str;
    }

    private final boolean isDisableAdaptScreen() {
        SlcElement element;
        SlcTemplateConfig config;
        BaseSlcViewManager<?> baseSlcViewManager = this.rootViewManager;
        if (baseSlcViewManager != null && (element = baseSlcViewManager.getElement()) != null && (config = element.getConfig()) != null) {
            return config.LIZIZ();
        }
        return false;
    }

    private final boolean isDisableScale() {
        SlcElement element;
        SlcTemplateConfig config;
        BaseSlcViewManager<?> baseSlcViewManager = this.rootViewManager;
        if (baseSlcViewManager != null && (element = baseSlcViewManager.getElement()) != null && (config = element.getConfig()) != null && config.LIZJ()) {
            return true;
        }
        return false;
    }

    public final boolean getEnableFilterDisplayNoneOpt$slice_render_release() {
        if (!getRenderContext().forceEnableFilterDisplayNone) {
            if (getRenderContext().enableFilterDisplayNone && !this.isCreateByPreload) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final String getGeckoVersion() {
        Long lValueOf;
        SlcTemplateInfo slcTemplateInfo = this.templateInfo;
        if (slcTemplateInfo != null) {
            lValueOf = Long.valueOf(slcTemplateInfo.LIZLLL);
        } else {
            lValueOf = null;
        }
        return String.valueOf(lValueOf);
    }

    private final Map<String, Object> getGlobalProps() {
        Map<String, Object> mapLIZJ = this._globalProps;
        if (mapLIZJ == null) {
            float customViewScale = getCustomViewScale();
            if (!isDisableScale() && customViewScale <= 0 && !isDisableAdaptScreen()) {
                mapLIZJ = this.renderContext.getGlobalProps$slice_render_release();
            } else {
                SliceRender sliceRender = SliceRender.INSTANCE;
                Context context = getContext();
                SlcDisplayMetrics templateDisplayMetrics = getTemplateDisplayMetrics();
                Map<String, Object> customGlobalProps$slice_render_release = this.renderContext.getCustomGlobalProps$slice_render_release();
                sliceRender.getClass();
                mapLIZJ = SliceRender.LIZJ(context, templateDisplayMetrics, customGlobalProps$slice_render_release);
            }
            this._globalProps = mapLIZJ;
        }
        return mapLIZJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics getDisplayMetrics() {
        /*
            r7 = this;
            com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext r0 = r7.renderContext
            com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics r4 = r0.getDisplayMetrics()
            boolean r6 = r7.isDisableAdaptScreen()
            if (r6 == 0) goto L59
            com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics$Companion r0 = com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics.Companion
            com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics r0 = r0.getDefaultDisplayMetrics()
            float r5 = r0.density
        L14:
            boolean r0 = r7.isDisableScale()
            if (r0 == 0) goto L2f
            r2 = r5
            r3 = r5
        L1c:
            float r0 = r4.density
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 != 0) goto L5c
            float r0 = r4.viewScaledDensity
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto L5c
            float r0 = r4.fontScaledDensity
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 != 0) goto L5c
            return r4
        L2f:
            float r3 = r7.getCustomFontScale()
            float r2 = r7.getCustomViewScale()
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto L43
            if (r6 == 0) goto L4a
            float r3 = r4.fontScaledDensity
            float r0 = r4.density
            float r3 = r3 / r0
        L43:
            float r3 = r3 * r5
        L44:
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 <= 0) goto L4d
            float r2 = r2 * r5
            goto L1c
        L4a:
            float r3 = r4.fontScaledDensity
            goto L44
        L4d:
            if (r6 == 0) goto L56
            float r2 = r4.viewScaledDensity
            float r0 = r4.density
            float r2 = r2 / r0
            float r2 = r2 * r5
            goto L1c
        L56:
            float r2 = r4.viewScaledDensity
            goto L1c
        L59:
            float r5 = r4.density
            goto L14
        L5c:
            float r0 = r4.fontScale
            com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics r4 = r4.copy(r5, r2, r3, r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext.getDisplayMetrics():com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics");
    }

    public final SlcTemplateExposureMgr getExposureMgr$slice_render_release() {
        boolean z;
        SlcTemplateExposureMgr slcTemplateExposureMgr = this._exposureMgr;
        if (slcTemplateExposureMgr == null) {
            slcTemplateExposureMgr = new SlcTemplateExposureMgr(this);
            if (this.rootViewManager != null) {
                z = true;
            } else {
                z = false;
            }
            SlcDebug.LIZ(z, null, null);
            BaseSlcViewManager<?> baseSlcViewManager = this.rootViewManager;
            if (baseSlcViewManager != null) {
                baseSlcViewManager.getView().addOnAttachStateChangeListener(slcTemplateExposureMgr.LJ);
                if (baseSlcViewManager.getView().isAttachedToWindow() && !slcTemplateExposureMgr.LIZLLL) {
                    slcTemplateExposureMgr.LIZLLL = true;
                    Lazy lazy = slcTemplateExposureMgr.LIZIZ;
                    KProperty[] kPropertyArr = SlcTemplateExposureMgr.LJII;
                    ((C1896110zKg) lazy.getValue()).LIZ(slcTemplateExposureMgr.LIZJ);
                    slcTemplateExposureMgr.LIZ();
                }
            }
            this._exposureMgr = slcTemplateExposureMgr;
        }
        return slcTemplateExposureMgr;
    }

    private final void reportHandlerNullEvent() {
        Boolean boolValueOf;
        View view;
        try {
            throw new IllegalStateException("slice_action_handle_null");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.ren.con5.SlcTemplateContext", "reportHandlerNullEvent", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("slice_action_handle_null,template name:");
            sb.append(getTemplateName());
            sb.append(",isEmpty:");
            sb.append(Intrinsics.areEqual(this, this.renderContext.getEmptyTemplateContext$slice_render_release()));
            sb.append(",hadSet:");
            sb.append(this.hadSetHandler);
            sb.append(",setNull:");
            sb.append(this.isSetHandlerNull);
            sb.append(",isAttach:");
            BaseSlcViewManager<?> baseSlcViewManager = this.rootViewManager;
            if (baseSlcViewManager != null && (view = baseSlcViewManager.getView()) != null) {
                boolValueOf = Boolean.valueOf(view.isAttachedToWindow());
            } else {
                boolValueOf = null;
            }
            sb.append(boolValueOf);
            final String strRelease = StringBuilderCache.release(sb);
            SlcRenderErrorEvent slcRenderErrorEvent = new SlcRenderErrorEvent();
            slcRenderErrorEvent.setErrorCode("action_handler_null");
            slcRenderErrorEvent.setErrorMsg(strRelease);
            this.renderContext.logEvent$slice_render_release("slice_render_error", new ALambdaS562S0200000_37(this, slcRenderErrorEvent, 6));
            C1896230zKs.LIZ(new C1896230zKs("ACTION_ERROR", "no_action_handler", strRelease, null, null, null, 56), this, th, false, 4);
            this.renderContext.postOnLogThread$slice_render_release(new ALambdaS164S1200000_37(this, strRelease, th, 0));
            final int iHashCode = hashCode();
            SlcLogUtil.INSTANCE.e(new Function1<SlcLogBuilder, Unit>() { // from class: com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext.reportHandlerNullEvent.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SlcLogBuilder slcLogBuilder) {
                    int iHashCode2;
                    SlcLogBuilder slcLogBuilder2 = slcLogBuilder;
                    slcLogBuilder2.setTag("slice_action_handler");
                    slcLogBuilder2.LIZJ = th;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(SlcTemplateContext.this.getTemplateName());
                    sb2.append('(');
                    sb2.append(iHashCode);
                    sb2.append("),handler(");
                    ISlcActionHandler iSlcActionHandler = SlcTemplateContext.this.actionHandler;
                    if (iSlcActionHandler != null) {
                        iHashCode2 = iSlcActionHandler.hashCode();
                    } else {
                        iHashCode2 = 0;
                    }
                    sb2.append(iHashCode2);
                    sb2.append("): ");
                    sb2.append(strRelease);
                    slcLogBuilder2.setMsg(sb2.toString());
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public final void openDebugPanel() {
        String str;
        String str2;
        SlcElement element;
        HashMap map = new HashMap();
        map.put("slice_version", "2.24");
        map.put("biz", this.renderContext.getBiz());
        map.put("template_name", getTemplateName());
        map.put("template_ver", getTemplateVersion());
        map.put("load_from", getTemplateFrom());
        SlcTemplateInfo slcTemplateInfo = this.templateInfo;
        if (slcTemplateInfo == null || (str = slcTemplateInfo.LJFF) == null) {
            str = "";
        }
        map.put("load_seq", str);
        map.put("gecko_version", getGeckoVersion());
        map.put("unique_node_id", String.valueOf(this.uniqueNodeId));
        map.put("load_template_time", String.valueOf(this._perfManager.LIZ.getLoadTemplateTime$slice_render_release()));
        map.put("create_view_time", String.valueOf(this._perfManager.LIZ.getCreateViewTime$slice_render_release()));
        C1896240zKt c1896240zKt = this._perfManager.LIZIZ;
        map.put("bind_duration", String.valueOf(c1896240zKt.LIZIZ - c1896240zKt.LIZ));
        map.put("init_elements_time", String.valueOf(this._perfManager.LIZIZ.LJIIIZ));
        map.put("diff_time", String.valueOf(this._perfManager.LIZIZ.LJIIIIZZ));
        map.put("expr_time", String.valueOf(this._perfManager.LIZIZ.LJFF));
        map.put("bind_time", String.valueOf(this._perfManager.LIZIZ.LJII));
        map.put("text_bind_time", String.valueOf(this._perfManager.LIZIZ.LJIIL));
        C1896280zKx c1896280zKx = this._perfManager.LIZJ;
        map.put("layout_duration", String.valueOf(c1896280zKx.LIZIZ - c1896280zKx.LIZ));
        SlcTemplateInfo slcTemplateInfo2 = this.templateInfo;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        if (slcTemplateInfo2 != null) {
            str2 = slcTemplateInfo2.LJI;
        } else {
            str2 = null;
        }
        map.put("template_json_string", str2);
        BaseSlcViewManager<?> baseSlcViewManager = this.rootViewManager;
        if (baseSlcViewManager != null) {
            element = baseSlcViewManager.getElement();
        } else {
            element = null;
        }
        map.put("root_element", element);
        Map<String, ? extends Object> map2 = this.dataCtx;
        if (map2 != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map2));
        }
        map.put("data_json_string", String.valueOf(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
        ISliceRenderConfig config = SliceRender.INSTANCE.getConfig();
        if (config != null) {
            config.openDebugPanel(map);
        }
    }

    public final void setActiveStyleCount$slice_render_release(int i) {
        this.activeStyleCount = i;
    }

    public final void setBindCount$slice_render_release(int i) {
        this.bindCount = i;
    }

    public final void setBindFailCount$slice_render_release(int i) {
        this.bindFailCount = i;
    }

    public final void setMeasureCount$slice_render_release(int i) {
        this.measureCount = i;
    }

    public final void setMeasureOptCount$slice_render_release(int i) {
        this.measureOptCount = i;
    }

    public final void setRoot$slice_render_release(BaseSlcViewManager<?> baseSlcViewManager) {
        this.rootViewManager = baseSlcViewManager;
    }

    public final void setTemplateViewInfo$slice_render_release(SlcTemplateViewInfo slcTemplateViewInfo) {
        this.templateViewInfo = slcTemplateViewInfo;
    }

    public final void unregisterTemplateService(Object obj) {
        HashMap<Object, Object> map = this._templateServices;
        if (map != null) {
            map.remove(obj);
        }
    }

    public final void asyncLogExecuteFail(SlcExprErrorInfo slcExprErrorInfo) {
        this.renderContext.postOnLogThread$slice_render_release(new ALambdaS562S0200000_37(this, slcExprErrorInfo, 5));
    }

    public final Object getTemplateService(Object obj) {
        HashMap<Object, Object> map = this._templateServices;
        if (map != null) {
            return map.get(obj);
        }
        return null;
    }

    public final void runOnceOnAfterBind$slice_render_release(Runnable runnable) {
        ArrayList<Runnable> arrayList = this.runOnceOnAfterBind;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.runOnceOnAfterBind = arrayList;
        }
        arrayList.add(runnable);
    }

    public final BaseSlcViewManager<?> findViewManagerBySliceKey(String str) {
        boolean z;
        BaseSlcViewManager<?> baseSlcViewManager;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || (baseSlcViewManager = this.rootViewManager) == null) {
            return null;
        }
        return baseSlcViewManager.findViewManagerBySliceKey$slice_render_release(str);
    }

    public final List<Object> getStorageWithKey(String str) {
        BaseSlcViewManager<?> baseSlcViewManager = this.rootViewManager;
        if (baseSlcViewManager != null) {
            ArrayList<Object> arrayList = new ArrayList<>();
            baseSlcViewManager.collectStorageWithKey(str, arrayList);
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final Map<String, Object> injectGlobalProps$slice_render_release(Map<String, ? extends Object> map) {
        HashMap map2 = new HashMap();
        map2.putAll(map);
        map2.put("__globalProps", getGlobalProps());
        return map2;
    }

    public final Object imageCallerContext$slice_render_release(String str) {
        ISliceRenderConfig config = SliceRender.INSTANCE.getConfig();
        if (config != null) {
            String imageBizTag = this.renderContext.getImageBizTag();
            if (imageBizTag == null) {
                imageBizTag = getImageCallerBizTag();
            }
            if (str == null) {
                str = getTemplateName();
            }
            return config.provideImageCallerContext(imageBizTag, str);
        }
        return null;
    }

    public final void setActionHandler(ISlcActionHandler iSlcActionHandler) {
        this.actionHandler = iSlcActionHandler;
        this.hadSetHandler = true;
        if (iSlcActionHandler != null) {
            this.isSetHandlerNull = false;
            return;
        }
        this.isSetHandlerNull = true;
        try {
            throw new IllegalStateException("slice_set_action_handler_null");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.ren.con5.SlcTemplateContext", "setActionHandler", "java/lang/Throwable", ProfileManager.VERSION);
            SlcDebug.ensureNotReachHere(th, "slice_set_action_handler_null");
            SlcLogUtil.INSTANCE.e(new ALambdaS49S0301000_37(this, th, hashCode(), iSlcActionHandler, 0));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0zK8] */
    public final C1895770zK8 getAnimationData$slice_render_release(String str) {
        SlcElement element;
        Map<String, List<C1895850zKG>> animations;
        List<C1895850zKG> list;
        Map<String, Object> mapLIZIZ;
        C1895850zKG c1895770zK8 = null;
        if (str == null) {
            return null;
        }
        HashMap<String, C1895770zK8> animationDataMap = getAnimationDataMap();
        Object obj = animationDataMap.get(str);
        if (obj == null) {
            BaseSlcViewManager<?> root$slice_render_release = getRoot$slice_render_release();
            if (root$slice_render_release != null && (element = root$slice_render_release.getElement()) != null && (animations = element.getAnimations()) != null && (list = animations.get(str)) != null && !list.isEmpty()) {
                SlcAnimationHelper.LJ.getClass();
                ArrayList arrayList = new ArrayList();
                C1895850zKG c1895850zKG = null;
                for (C1895850zKG c1895850zKG2 : list) {
                    int iRound = Math.round(c1895850zKG2.LIZ());
                    if (iRound != 0) {
                        if (iRound == 1) {
                            c1895850zKG = c1895850zKG2;
                        }
                    } else {
                        c1895770zK8 = c1895850zKG2;
                    }
                }
                if (c1895770zK8 != null && (mapLIZIZ = c1895770zK8.LIZIZ()) != null) {
                    for (Map.Entry<String, Object> entry : mapLIZIZ.entrySet()) {
                        if (!arrayList.contains(entry.getKey())) {
                            arrayList.add(entry.getKey());
                        }
                    }
                }
                c1895770zK8 = new C1895770zK8(c1895770zK8, c1895850zKG, arrayList);
            }
            animationDataMap.put(str, c1895770zK8);
            obj = c1895770zK8;
        }
        return (C1895770zK8) obj;
    }

    public final Object evalExpr$slice_render_release(String str, Map<String, ? extends Object> map) {
        return getRenderContext().getExprContext().evaluate(str, map, this.exprFailCallback);
    }

    public final void registerTemplateService(Object obj, Object obj2) {
        HashMap<Object, Object> map = this._templateServices;
        if (map == null) {
            map = new HashMap<>();
            this._templateServices = map;
        }
        map.put(obj, obj2);
    }

    public SlcTemplateContext(SlcRenderContext slcRenderContext, SlcTemplateInfo slcTemplateInfo) {
        this.renderContext = slcRenderContext;
        this.templateInfo = slcTemplateInfo;
    }

    public final SlcTemplateContext copy(SlcTemplateInfo slcTemplateInfo, SlcDisplayMetrics slcDisplayMetrics) {
        SlcRenderContext slcRenderContext = this.renderContext;
        if (slcTemplateInfo == null) {
            slcTemplateInfo = this.templateInfo;
        }
        SlcTemplateContext slcTemplateContext = new SlcTemplateContext(slcRenderContext, slcTemplateInfo);
        slcTemplateContext._perfManager = this._perfManager;
        if (slcDisplayMetrics == null) {
            slcDisplayMetrics = getTemplateDisplayMetrics();
        }
        slcTemplateContext._templateDisplayMetrics = slcDisplayMetrics;
        return slcTemplateContext;
    }

    private final void reportActionTypeEmptyEvent(IAction iAction, Map<String, ? extends Object> map) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("action_type_empty,template name:");
        sb.append(getTemplateName());
        String strRelease = StringBuilderCache.release(sb);
        this.renderContext.logEvent$slice_render_release("slice_render_error", new ALambdaS213S1100000_37(this, strRelease, 2));
        C1896230zKs.LIZ(new C1896230zKs("ACTION_ERROR", "action_type_empty", strRelease, null, null, null, 56), this, null, true, 2);
        this.renderContext.postOnLogThread$slice_render_release(new ALambdaS311S0300000_37(this, iAction, map, 0));
    }

    private final void notifyAfterBind(String str, Throwable th) {
        ArrayList<InterfaceC615100Nxh> bindDataListeners$slice_render_release = getRenderContext().getBindDataListeners$slice_render_release();
        if (bindDataListeners$slice_render_release != null && !bindDataListeners$slice_render_release.isEmpty()) {
            int size = bindDataListeners$slice_render_release.size();
            for (int i = 0; i < size; i++) {
                bindDataListeners$slice_render_release.get(i).LIZ(this);
            }
        }
        ArrayList<Runnable> arrayList = this.runOnceOnAfterBind;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size2 = arrayList.size();
            for (int i2 = 0; i2 < size2; i2++) {
                arrayList.get(i2).run();
            }
            arrayList.clear();
        }
    }

    public final Map<String, Object> evalExprMap$slice_render_release(Map<String, String> map, Map<String, ? extends Object> map2) {
        if (map != null && !map.isEmpty()) {
            HashMap map3 = new HashMap((int) ((map.size() / 0.75f) + 1.0f));
            for (Map.Entry<String, String> entry : map.entrySet()) {
                map3.put(entry.getKey(), getRenderContext().getExprContext().evaluate(entry.getValue(), map2, this.exprFailCallback));
            }
            return map3;
        }
        return null;
    }

    public final BaseSlcViewManager<?> createByType(String str, boolean z) {
        BaseSlcViewManager<?> baseSlcViewManagerRemove;
        if (z && this.renderContext.getEnableViewPool$slice_render_release() && !this.isPreloading) {
            TemplateViewPool templateViewPool = getRenderContext().viewPool;
            if (str != null) {
                C1896270zKw c1896270zKw = templateViewPool.LIZJ.get(str);
                if (c1896270zKw != null) {
                    SlcRenderContext slcRenderContext = templateViewPool.LJ;
                    ArrayList<BaseSlcViewManager<?>> arrayList = c1896270zKw.LIZIZ;
                    int size = arrayList.size();
                    int i = size - 1;
                    if (i < c1896270zKw.LIZ && c1896270zKw.LIZLLL > 0) {
                        SlcTemplateContext emptyTemplateContext$slice_render_release = slcRenderContext.getEmptyTemplateContext$slice_render_release();
                        if (!c1896270zKw.LIZJ) {
                            c1896270zKw.LIZJ = true;
                            emptyTemplateContext$slice_render_release.getRenderContext().postOnBgSingleExecutor$slice_render_release(new DefaultViewManagerPool$fillElementPool$1(c1896270zKw, emptyTemplateContext$slice_render_release));
                        }
                    }
                    if (size > 0 && (baseSlcViewManagerRemove = arrayList.remove(i)) != null) {
                        baseSlcViewManagerRemove.resetTemplateContext(this);
                        C1896240zKt c1896240zKt = this._perfManager.LIZIZ;
                        c1896240zKt.LJIIJ++;
                        c1896240zKt.LJIIJJI++;
                        return baseSlcViewManagerRemove;
                    }
                }
            } else {
                templateViewPool.getClass();
            }
        }
        this._perfManager.LIZIZ.LJIIJ++;
        C359400DwF c359400DwF = C359400DwF.LIZLLL;
        if (str == null) {
            str = "";
        }
        c359400DwF.getClass();
        return C359400DwF.LIZ(this, str);
    }

    public final Map<String, Object> evalJsonTemplateMap$slice_render_release(Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        boolean z;
        if (map != null && !map.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        HashMap map3 = new HashMap((int) ((map.size() / 0.75f) + 1.0f));
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            String key = entry.getKey();
            if (key.length() > 0 && key.charAt(0) == ':') {
                Object value = entry.getValue();
                if (!(value instanceof String)) {
                    value = null;
                }
                String str = (String) value;
                if (str == null) {
                    continue;
                } else {
                    String key2 = entry.getKey();
                    if (key2 != null) {
                        String strSubstring = key2.substring(1);
                        Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
                        map3.put(strSubstring, getRenderContext().getExprContext().evaluate(str, map2, this.exprFailCallback));
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                }
            } else {
                map3.put(entry.getKey(), entry.getValue());
            }
        }
        return map3;
    }

    public final void bindData$slice_render_release(Map<String, ? extends Object> map, String str) {
        boolean z;
        boolean z2;
        SlcPerfManager slcPerfManager;
        View view;
        this.inMainThread = SlcOsUtils.LIZ();
        int i = 0;
        try {
            this.activeStyleCount = 0;
            this.uniqueNodeId = str;
            this.dataCtx = map;
            BaseSlcViewManager<?> baseSlcViewManager = this.rootViewManager;
            if (baseSlcViewManager != null) {
                this._perfManager.LIZIZ();
                this.bindCount++;
                baseSlcViewManager.bindData(injectGlobalProps$slice_render_release(map));
                BaseSlcViewManager<?> baseSlcViewManager2 = this.rootViewManager;
                if (baseSlcViewManager2 != null && (view = baseSlcViewManager2.getView()) != null) {
                    if (this.activeStyleCount > 0) {
                        view.setClickable(true);
                    } else if (!view.hasOnClickListeners()) {
                        view.setClickable(false);
                    }
                    ArrayList<InterfaceC615100Nxh> bindDataListeners$slice_render_release = getRenderContext().getBindDataListeners$slice_render_release();
                    if (bindDataListeners$slice_render_release != null && !bindDataListeners$slice_render_release.isEmpty()) {
                        int size = bindDataListeners$slice_render_release.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            bindDataListeners$slice_render_release.get(i2).LIZ(this);
                        }
                    }
                    ArrayList<Runnable> arrayList = this.runOnceOnAfterBind;
                    if (arrayList != null && !arrayList.isEmpty()) {
                        int size2 = arrayList.size();
                        while (i < size2) {
                            arrayList.get(i).run();
                            i++;
                        }
                        arrayList.clear();
                    }
                    this._perfManager.LIZ(true);
                    return;
                }
                ArrayList<InterfaceC615100Nxh> bindDataListeners$slice_render_release2 = getRenderContext().getBindDataListeners$slice_render_release();
                if (bindDataListeners$slice_render_release2 != null && !bindDataListeners$slice_render_release2.isEmpty()) {
                    int size3 = bindDataListeners$slice_render_release2.size();
                    for (int i3 = 0; i3 < size3; i3++) {
                        bindDataListeners$slice_render_release2.get(i3).LIZ(this);
                    }
                }
                ArrayList<Runnable> arrayList2 = this.runOnceOnAfterBind;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    int size4 = arrayList2.size();
                    while (i < size4) {
                        arrayList2.get(i).run();
                        i++;
                    }
                    arrayList2.clear();
                }
                slcPerfManager = this._perfManager;
            } else {
                ArrayList<InterfaceC615100Nxh> bindDataListeners$slice_render_release3 = getRenderContext().getBindDataListeners$slice_render_release();
                if (bindDataListeners$slice_render_release3 != null && !bindDataListeners$slice_render_release3.isEmpty()) {
                    int size5 = bindDataListeners$slice_render_release3.size();
                    for (int i4 = 0; i4 < size5; i4++) {
                        bindDataListeners$slice_render_release3.get(i4).LIZ(this);
                    }
                }
                ArrayList<Runnable> arrayList3 = this.runOnceOnAfterBind;
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    int size6 = arrayList3.size();
                    while (i < size6) {
                        arrayList3.get(i).run();
                        i++;
                    }
                    arrayList3.clear();
                }
                slcPerfManager = this._perfManager;
            }
            slcPerfManager.LIZ(true);
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.ren.con5.SlcTemplateContext", "bindData$slice_render_release", "java/lang/Throwable", ProfileManager.VERSION);
                this.bindFailCount++;
            } catch (Throwable th2) {
                th = th2;
                z = true;
            }
            try {
                if (!this.inMainThread) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.renderContext.postOnLogThread$slice_render_release(new ALambdaS94S0210000_37(this, th, z2, 0));
                throw th;
            } catch (Throwable th3) {
                th = th3;
                z = false;
                ArrayList<InterfaceC615100Nxh> bindDataListeners$slice_render_release4 = getRenderContext().getBindDataListeners$slice_render_release();
                if (bindDataListeners$slice_render_release4 != null && !bindDataListeners$slice_render_release4.isEmpty()) {
                    int size7 = bindDataListeners$slice_render_release4.size();
                    for (int i5 = 0; i5 < size7; i5++) {
                        bindDataListeners$slice_render_release4.get(i5).LIZ(this);
                    }
                }
                ArrayList<Runnable> arrayList4 = this.runOnceOnAfterBind;
                if (arrayList4 != null && !arrayList4.isEmpty()) {
                    int size8 = arrayList4.size();
                    while (i < size8) {
                        arrayList4.get(i).run();
                        i++;
                    }
                    arrayList4.clear();
                }
                this._perfManager.LIZ(z);
                throw th;
            }
        }
    }

    public final IAction getEvalAction(IAction iAction, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        String simpleName;
        Map<String, ? extends Object> dataCtx = map;
        if (iAction instanceof SlcCommonAction) {
            SlcCommonAction slcCommonAction = (SlcCommonAction) iAction;
            Map<String, Object> data = slcCommonAction.getData();
            if (slcCommonAction.getHasDynamicProp()) {
                if ((dataCtx == null || dataCtx.isEmpty()) && (dataCtx = getDataCtx()) == null) {
                    dataCtx = MapsKt__MapsKt.emptyMap();
                }
                data = new JsonTemplate(slcCommonAction.getData(), getRenderContext().getExprContext()).execute(dataCtx, 2, this.exprFailCallback);
            }
            Object obj = null;
            if (data == null) {
                if (slcCommonAction.getData() == null) {
                    simpleName = "null";
                } else {
                    simpleName = slcCommonAction.getData().getClass().getSimpleName();
                }
                this.renderContext.logEvent$slice_render_release("slice_render_error", new ALambdaS213S1100000_37(this, simpleName, 1));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("actionDatatype:");
                sb.append(simpleName);
                sb.append(",template name:");
                sb.append(getTemplateName());
                C1896230zKs.LIZ(new C1896230zKs("ACTION_ERROR", "action_eval_null", StringBuilderCache.release(sb), null, null, null, 56), this, null, false, 6);
            } else {
                if (map2 != null && !map2.isEmpty()) {
                    HashMap map3 = new HashMap(data);
                    Object obj2 = data.get("fields");
                    if (obj2 instanceof Map) {
                        obj = obj2;
                    }
                    map3.put("fields", C0DZ4.LJIJJ((Map) obj, map2));
                    data = map3;
                }
                SlcCommonAction.Companion.getClass();
                return SlcCommonAction.Companion.LIZIZ(data, true);
            }
        }
        return iAction;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0Dyx] */
    public final int dispatchAction(IAction iAction, View view, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        BaseSlcViewManager<?> baseSlcViewManager;
        System.currentTimeMillis();
        if (map == null && ((baseSlcViewManager = this.rootViewManager) == 0 || (map = baseSlcViewManager.getDataCtx()) == null)) {
            map = MapsKt__MapsKt.emptyMap();
        }
        IAction evalAction = getEvalAction(iAction, map, map2);
        if (evalAction.getDisable()) {
            return 1;
        }
        System.currentTimeMillis();
        SlcTemplateViewInfo slcTemplateViewInfo = this.templateViewInfo;
        if (slcTemplateViewInfo != null) {
            this.renderContext.doBeforeHandleAction$slice_render_release(new SlcActionInfo(evalAction, slcTemplateViewInfo, view, new Object() { // from class: X.0Dyx
            }));
        }
        String type = evalAction.getType();
        if (type.length() != 0 && !Intrinsics.areEqual(type, "__SLC_UNKNOWN__")) {
            ISlcActionHandler iSlcActionHandler = this.actionHandler;
            if (iSlcActionHandler != null) {
                iSlcActionHandler.handleAction(evalAction, view);
            }
            if (this.actionHandler != null) {
                return 0;
            }
            if (!this.renderContext.isPreRender()) {
                reportHandlerNullEvent();
                return 3;
            }
            return 3;
        }
        reportActionTypeEmptyEvent(iAction, map);
        return 2;
    }
}
