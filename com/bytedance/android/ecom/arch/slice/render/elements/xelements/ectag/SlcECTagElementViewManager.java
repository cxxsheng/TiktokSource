package com.bytedance.android.ecom.arch.slice.render.elements.xelements.ectag;

import X.C0DZ4;
import X.C1870860yfx;
import X.C1885230z38;
import X.C1896190zKo;
import X.C1896400zL9;
import X.C1896460zLF;
import X.C283290Awm;
import X.ViewOnAttachStateChangeListenerC1896420zLB;
import android.content.Context;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.ISlcActionHandler;
import com.bytedance.android.ecom.arch.slice.render.ISlcTemplateProvider;
import com.bytedance.android.ecom.arch.slice.render.SlcCreateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateInfo;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.arch.slice.render.api.ISliceRenderConfig;
import com.bytedance.android.ecom.arch.slice.render.api.SlcEnvInfo;
import com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.elements.xelements.ectag.SlcECTagElementViewManager;
import com.bytedance.android.ecom.arch.slice.render.elements.xelements.ectaggroup.SlcECTagGroupElementViewManager;
import com.bytedance.android.ecom.arch.slice.render.util.SlcDimensExtensionsKt;
import com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.yoga.YogaAlign;
import com.facebook.yoga.YogaEdge;
import com.facebook.yoga.YogaMeasureMode;
import com.facebook.yoga.YogaMeasureOutput;
import com.facebook.yoga.YogaNode;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS16S0102000_7;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public final class SlcECTagElementViewManager extends BaseSlcViewManager<C283290Awm> {
    public static final /* synthetic */ KProperty[] Z4;
    public static final Rect a5;
    public static final Lazy b5;
    public static final Companion c5;
    public C1896190zKo H4;
    public BaseSlcViewManager<?> I4;
    public Map<String, ? extends Object> J4;
    public Map<String, ? extends Object> K4;
    public boolean L4;
    public boolean M4;
    public Map<String, ? extends Object> N4;
    public String O4;
    public String P4;
    public String Q4;
    public Map<String, ? extends Object> R4;
    public String S4;
    public boolean T4;
    public boolean U4;
    public final Lazy V4;
    public final Lazy W4;
    public final ViewOnAttachStateChangeListenerC1896420zLB X4;
    public long Y4;

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final String LJ() {
        return LJFF();
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final YogaNode onCreateYogaNode() {
        YogaNode yogaNodeLJ = C1870860yfx.LJ(this, false);
        yogaNodeLJ.setFlexShrink(0.0f);
        yogaNodeLJ.setAlignItems(YogaAlign.FLEX_START);
        return yogaNodeLJ;
    }

    public final void LJIILLIIL() {
        if (this.U4) {
            Lazy lazy = this.V4;
            KProperty[] kPropertyArr = Z4;
            C1896400zL9 c1896400zL9 = (C1896400zL9) lazy.getValue();
            Object value = this.W4.getValue();
            c1896400zL9.getClass();
            SlcDebug.assertMainThread();
            c1896400zL9.LIZLLL.remove(value);
            if (c1896400zL9.LIZLLL.isEmpty()) {
                c1896400zL9.LIZIZ = false;
                QmiHandler.removeCallbacks2(c1896400zL9.LIZJ, c1896400zL9.LJ);
            }
            this.U4 = false;
        }
    }

    public final String LJIIZILJ() {
        SlcEnvInfo envInfo;
        String ectagTemplateUrl;
        if (Intrinsics.areEqual(this.S4, "slice")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/etag_template/");
            sb.append(this.Q4);
            sb.append("/main.json");
            return StringBuilderCache.release(sb);
        }
        ISliceRenderConfig config = SliceRender.INSTANCE.getConfig();
        if (config != null && (envInfo = config.getEnvInfo()) != null && (ectagTemplateUrl = envInfo.getEctagTemplateUrl()) != null) {
            return ectagTemplateUrl;
        }
        return "";
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcECTagElementViewManager.class), "timer", "getTimer()Lcom/bytedance/android/ecom/arch/slice/render/elements/xelements/ectag/ECTagCloseableTimer;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcECTagElementViewManager.class), "timerListener", "getTimerListener()Lcom/bytedance/android/ecom/arch/slice/render/elements/xelements/ectag/SlcECTagElementViewManager$timerListener$2$1;");
        Reflection.property1(propertyReference1Impl2);
        Z4 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        c5 = new Companion();
        a5 = new Rect();
        b5 = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS303S0000000_7.get$arr$(237));
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final String LJFF() {
        String strLJ = super.LJ();
        if (strLJ.length() > 0) {
            return strLJ;
        }
        int childCount = getView().getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getView().getChildAt(i);
            if (childAt != null) {
                ISlcViewManager slcViewManager = SlcViewExtensionsKt.getSlcViewManager(childAt);
                if (!(slcViewManager instanceof BaseSlcViewManager)) {
                    slcViewManager = null;
                }
                BaseSlcViewManager baseSlcViewManager = (BaseSlcViewManager) slcViewManager;
                if (baseSlcViewManager != null && (!Intrinsics.areEqual(baseSlcViewManager.LJIIJ(), Boolean.TRUE))) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strLJ);
                    sb.append(baseSlcViewManager.LJFF());
                    strLJ = StringBuilderCache.release(sb);
                }
            }
        }
        return strLJ;
    }

    public final SlcTemplateContext LJIJ() {
        SlcDisplayMetrics templateDisplayMetrics;
        BaseSlcViewManager<?> baseSlcViewManager = this.I4;
        if (baseSlcViewManager != null) {
            return baseSlcViewManager.getTemplateContext();
        }
        Float fLJ = C0DZ4.LJ(getSlcHeightCache$slice_render_release());
        if (fLJ != null && !Intrinsics.areEqual(fLJ, 14.0f)) {
            float fFloatValue = fLJ.floatValue() / 14.0f;
            templateDisplayMetrics = getTemplateContext().getTemplateDisplayMetrics().copyWithScale(fFloatValue, fFloatValue);
        } else {
            templateDisplayMetrics = getTemplateContext().getTemplateDisplayMetrics();
        }
        float f = getTemplateContext().getTemplateDisplayMetrics().fontScale;
        c5.getClass();
        Lazy lazy = b5;
        KProperty[] kPropertyArr = Companion.LIZ;
        ((HashMap) lazy.getValue()).put("etag_font_scale", Float.valueOf(f));
        SlcTemplateContext templateContext = getTemplateContext();
        String templateUrl = getTemplateContext().getTemplateUrl();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SLICE_ECTAG_");
        sb.append(getTemplateContext().getTemplateName());
        SlcTemplateContext slcTemplateContextCopy = templateContext.copy(new SlcTemplateInfo(templateUrl, StringBuilderCache.release(sb), getTemplateContext().getTemplateVersion(), null, null, 120), templateDisplayMetrics);
        slcTemplateContextCopy.setActionHandler(new ISlcActionHandler() { // from class: X.0zLD
            @Override // com.bytedance.android.ecom.arch.slice.render.ISlcActionHandler
            public final void handleAction(IAction iAction, View view) {
                Object obj;
                SlcTemplateContext templateContext2 = this.a.getTemplateContext();
                Map<String, Object> dataCtx = this.a.getDataCtx();
                Map<String, ? extends Object> map = this.a.R4;
                Object obj2 = null;
                if (map != null) {
                    obj = map.get("tag_info");
                } else {
                    obj = null;
                }
                if (obj instanceof Map) {
                    obj2 = obj;
                }
                templateContext2.dispatchAction(iAction, view, dataCtx, (Map) obj2);
            }
        });
        return slcTemplateContextCopy;
    }

    public final void LJIJI() {
        boolean z;
        String strValueOf;
        Object obj;
        Object obj2;
        String uniqueNodeId = getTemplateContext().getUniqueNodeId();
        if (uniqueNodeId != null && uniqueNodeId.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            SlcDebug.assertNotPossible(null, new ALambdaS868S0100000_37(this, 15));
            LJIILLIIL();
            return;
        }
        if (Intrinsics.areEqual(this.S4, "slice")) {
            Map<String, ? extends Object> map = this.R4;
            if (map != null) {
                obj = map.get("tag_info");
            } else {
                obj = null;
            }
            if (!(obj instanceof Map)) {
                obj = null;
            }
            Map map2 = (Map) obj;
            if (map2 != null && (obj2 = map2.get("tag_code")) != null) {
                strValueOf = C0DZ4.LJIILL(obj2);
            }
            SlcDebug.assertNotPossible(null, new ALambdaS868S0100000_37(this, 16));
            LJIILLIIL();
        }
        strValueOf = String.valueOf(getDataCtx().hashCode());
        if (strValueOf != null && strValueOf.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ECTag_");
            sb.append(uniqueNodeId);
            sb.append('_');
            sb.append(strValueOf);
            String strRelease = StringBuilderCache.release(sb);
            Companion companion = c5;
            SlcRenderContext renderContext = getTemplateContext().getRenderContext();
            companion.getClass();
            if (Companion.LIZJ(renderContext, strRelease)) {
                LJIILLIIL();
                return;
            }
            BaseSlcViewManager<?> baseSlcViewManager = this.I4;
            if (baseSlcViewManager != null) {
                float fLJFF = Companion.LJFF(baseSlcViewManager.getView());
                if (fLJFF > 0 && fLJFF >= 0.25f) {
                    final Map<String, ? extends Object> map3 = this.N4;
                    final Map<String, ? extends Object> map4 = this.R4;
                    final String str = this.O4;
                    final String str2 = this.P4;
                    final String str3 = this.S4;
                    final String str4 = this.Q4;
                    Companion.LJIIIZ("etag_show", new Function0<HashMap<String, Object>>() { // from class: com.bytedance.android.ecom.arch.slice.render.elements.xelements.ectag.SlcECTagElementViewManager$reportShowEvent$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ HashMap<String, Object> invoke() {
                            HashMap<String, Object> map5 = new HashMap<>();
                            Map<? extends String, ? extends Object> map6 = map3;
                            if (map6 != null) {
                                map5.putAll(map6);
                            }
                            Map map7 = map4;
                            if (map7 != null) {
                                Object obj3 = map7.get("tag_info");
                                Object obj4 = null;
                                if (!(obj3 instanceof Map)) {
                                    obj3 = null;
                                }
                                Map<? extends String, ? extends Object> map8 = (Map) obj3;
                                Object obj5 = map7.get("track_expend");
                                if (obj5 instanceof Map) {
                                    obj4 = obj5;
                                }
                                Map<? extends String, ? extends Object> map9 = (Map) obj4;
                                if (map9 != null && !map9.isEmpty()) {
                                    map5.putAll(map9);
                                }
                                if (map8 != null && !map8.isEmpty()) {
                                    map5.putAll(map8);
                                }
                            }
                            map5.put("tag_show_scene", str);
                            map5.put("tag_show_page_position", str2);
                            map5.put("data_type", str3);
                            map5.put("etag_template_id", str4);
                            SlcECTagElementViewManager.c5.getClass();
                            SlcECTagElementViewManager.Companion.LIZ(map5);
                            return map5;
                        }
                    });
                    Companion.LIZIZ(getTemplateContext().getRenderContext(), strRelease);
                    LJIILLIIL();
                    return;
                }
                return;
            }
            return;
        }
        SlcDebug.assertNotPossible(null, new ALambdaS868S0100000_37(this, 16));
        LJIILLIIL();
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void setSlcPadding(List<Float> list) {
        SlcViewExtensionsKt.LJIIIIZZ(this, list);
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final View onCreateView(Context context) {
        return new C283290Awm(context);
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final Map<String, Object> onBeforeBindData(Map<String, ? extends Object> map) {
        this.Y4 = SystemClock.elapsedRealtime();
        super.onBeforeBindData(map);
        return map;
    }

    public static final class Companion {
        public static final /* synthetic */ KProperty[] LIZ;

        static {
            PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Companion.class), "ectagGlobalProps", "getEctagGlobalProps()Ljava/util/HashMap;");
            Reflection.property1(propertyReference1Impl);
            LIZ = new KProperty[]{propertyReference1Impl};
        }

        public static void LIZ(Map map) {
            HashMap map2 = (HashMap) map;
            map2.put("etag_sdk_tech", "SLICE_Android");
            map2.put("etag_sdk_version", 1);
            map2.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        }

        public static C1896400zL9 LIZLLL(SlcRenderContext slcRenderContext) {
            Object service = slcRenderContext.getService(C1896400zL9.class);
            if (!(service instanceof C1896400zL9)) {
                service = null;
            }
            C1896400zL9 c1896400zL9 = (C1896400zL9) service;
            if (c1896400zL9 == null) {
                C1896400zL9 c1896400zL92 = new C1896400zL9(100L);
                slcRenderContext.registerService(C1896400zL9.class, c1896400zL92);
                return c1896400zL92;
            }
            return c1896400zL9;
        }

        public static float LJ(Map map) {
            boolean z;
            if (map != null && !map.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                return -1.0f;
            }
            Object obj = map.get("etag_raw_data");
            if (!(obj instanceof Map)) {
                obj = null;
            }
            Map map2 = (Map) obj;
            if (map2 == null) {
                return -1.0f;
            }
            return C0DZ4.LIZJ(-1.0f, map2.get("width"));
        }

        public static float LJFF(View view) {
            if (view.getVisibility() != 0) {
                return 0.0f;
            }
            if (!view.getGlobalVisibleRect(SlcECTagElementViewManager.a5)) {
                return 0.0f;
            }
            return (float) (((r2.width() * r2.height()) * 1.0d) / (view.getWidth() * view.getHeight()));
        }

        public static Map LJI(List list) {
            int size;
            Map map;
            if (list != null) {
                size = list.size();
            } else {
                size = 0;
            }
            int i = 0;
            while (true) {
                map = null;
                if (i >= size || !(list == null || (map = (Map) CollectionsKt___CollectionsKt.getOrNull(list, i)) == null || C0DZ4.LJFF(map.get("version"), 0) > 1)) {
                    break;
                }
                i++;
            }
            return map;
        }

        public static Map LJIIIIZZ(Map map) {
            boolean z;
            if (map != null && !map.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                return null;
            }
            Object obj = map.get("etag_log_extra");
            if (!(obj instanceof Map)) {
                obj = null;
            }
            Map map2 = (Map) obj;
            if (map2 != null) {
                Object obj2 = map2.get("tag_info");
                if (!(obj2 instanceof Map)) {
                    obj2 = null;
                }
                Map map3 = (Map) obj2;
                if (map3 != null) {
                    return map3;
                }
            }
            return null;
        }

        public static Map LJII(Map map) {
            boolean z;
            if (map != null && !map.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                return null;
            }
            if (C0DZ4.LJFF(map.get("version"), 0) > 1) {
                Object obj = map.get("fallback");
                if (!(obj instanceof List)) {
                    obj = null;
                }
                Map mapLJI = LJI((List) obj);
                if (mapLJI != null && !mapLJI.isEmpty()) {
                    return mapLJI;
                }
                SlcDebug.assertNotPossible(null, AFLambdaS335S0000000_37.get$arr$(32));
                return map;
            }
            return map;
        }

        public static void LJIIIZ(final String str, final Function0 function0) {
            SliceRender.INSTANCE.getLogExecutor().execute(new Runnable() { // from class: X.0zLE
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

        public static void LIZIZ(SlcRenderContext slcRenderContext, String str) {
            Object service = slcRenderContext.getService("slice_ectag_exposure_map");
            if (!(service instanceof HashSet)) {
                service = null;
            }
            HashSet hashSet = (HashSet) service;
            if (hashSet == null) {
                HashSet hashSet2 = new HashSet();
                hashSet2.add(str);
                slcRenderContext.registerService("slice_ectag_exposure_map", hashSet2);
                return;
            }
            hashSet.add(str);
        }

        public static boolean LIZJ(SlcRenderContext slcRenderContext, String str) {
            Object service = slcRenderContext.getService("slice_ectag_exposure_map");
            if (!(service instanceof HashSet)) {
                service = null;
            }
            HashSet hashSet = (HashSet) service;
            if (hashSet == null) {
                slcRenderContext.registerService("slice_ectag_exposure_map", new HashSet());
                return false;
            }
            return hashSet.contains(str);
        }
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final BaseSlcViewManager<?> findViewManagerBySliceKey$slice_render_release(String str) {
        BaseSlcViewManager<?> baseSlcViewManagerFindViewManagerBySliceKey$slice_render_release = super.findViewManagerBySliceKey$slice_render_release(str);
        if (baseSlcViewManagerFindViewManagerBySliceKey$slice_render_release != null) {
            return baseSlcViewManagerFindViewManagerBySliceKey$slice_render_release;
        }
        BaseSlcViewManager<?> baseSlcViewManager = this.I4;
        if (baseSlcViewManager != null) {
            return baseSlcViewManager.findViewManagerBySliceKey$slice_render_release(str);
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0zLB] */
    public SlcECTagElementViewManager(SlcTemplateContext slcTemplateContext) {
        super(slcTemplateContext);
        this.O4 = slcTemplateContext.getRenderContext().getBiz();
        this.P4 = slcTemplateContext.getTemplateName();
        this.S4 = "feature";
        this.V4 = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS868S0100000_37(slcTemplateContext, 13));
        this.W4 = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 14));
        this.X4 = new View.OnAttachStateChangeListener() { // from class: X.0zLB
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view) {
                this.a.LJIILLIIL();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view) {
                SlcECTagElementViewManager slcECTagElementViewManager = this.a;
                if (!slcECTagElementViewManager.U4) {
                    slcECTagElementViewManager.U4 = true;
                    Lazy lazy = slcECTagElementViewManager.V4;
                    KProperty[] kPropertyArr = SlcECTagElementViewManager.Z4;
                    ((C1896400zL9) lazy.getValue()).LIZ((C1896460zLF) slcECTagElementViewManager.W4.getValue());
                    slcECTagElementViewManager.LJIJI();
                }
            }
        };
        setEnableBeforeBindData(true);
        setEnableAfterBindData(true);
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onAfterBindData(Map<String, ? extends Object> map) {
        super.onAfterBindData(map);
        if (isHidden()) {
            LJIILLIIL();
        } else if (!getTemplateContext().getRenderContext().isPreRender()) {
            if (!this.T4) {
                getView().addOnAttachStateChangeListener(this.X4);
                this.T4 = true;
            }
            if (getView().isAttachedToWindow() && !this.U4) {
                this.U4 = true;
                Lazy lazy = this.V4;
                KProperty[] kPropertyArr = Z4;
                ((C1896400zL9) lazy.getValue()).LIZ((C1896460zLF) this.W4.getValue());
                LJIJI();
            }
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime() - this.Y4;
        final String str = this.O4;
        final String str2 = this.P4;
        final String str3 = this.S4;
        Companion companion = c5;
        Function0<HashMap<String, Object>> function0 = new Function0<HashMap<String, Object>>() { // from class: com.bytedance.android.ecom.arch.slice.render.elements.xelements.ectag.SlcECTagElementViewManager$reportPerfEvent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ HashMap<String, Object> invoke() {
                HashMap<String, Object> map2 = new HashMap<>();
                map2.put("tag_show_scene", str);
                map2.put("tag_show_page_position", str2);
                map2.put("data_type", str3);
                map2.put("component_type", "etag");
                map2.put("etag_render_duration", Long.valueOf(jElapsedRealtime));
                SlcECTagElementViewManager.c5.getClass();
                SlcECTagElementViewManager.Companion.LIZ(map2);
                return map2;
            }
        };
        companion.getClass();
        Companion.LJIIIZ("etag_performance_log", function0);
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final C1885230z38 LIZIZ(MotionEvent motionEvent) {
        ISlcViewManager slcViewManager;
        int childCount = getView().getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getView().getChildAt(i);
            if (childAt != null) {
                slcViewManager = SlcViewExtensionsKt.getSlcViewManager(childAt);
            } else {
                slcViewManager = null;
            }
            if (!(slcViewManager instanceof BaseSlcViewManager)) {
                slcViewManager = null;
            }
            BaseSlcViewManager baseSlcViewManager = (BaseSlcViewManager) slcViewManager;
            if (baseSlcViewManager != null) {
                if ((!Intrinsics.areEqual(baseSlcViewManager.LJIIJ(), Boolean.TRUE)) && SlcViewExtensionsKt.LIZ(baseSlcViewManager.getView()) && SlcViewExtensionsKt.LJFF(motionEvent.getRawX(), motionEvent.getRawY(), baseSlcViewManager.getView())) {
                    float scrollX = getView().getScrollX() - baseSlcViewManager.getView().getLeft();
                    float fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(getView()) - baseSlcViewManager.getView().getTop();
                    motionEvent.offsetLocation(scrollX, fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
                    C1885230z38 c1885230z38LIZIZ = baseSlcViewManager.LIZIZ(motionEvent);
                    motionEvent.offsetLocation(-scrollX, -fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
                    if (c1885230z38LIZIZ != null) {
                        return new C1885230z38(this, false);
                    }
                }
            } else {
                SlcDebug.assertNotPossible(null, new ALambdaS16S0102000_7(this, i, childCount, 1));
            }
        }
        return super.LIZIZ(motionEvent);
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onUpdateProp(Map<String, ? extends Object> map) {
        Map<String, ? extends Object> map2;
        BaseSlcViewManager<?> baseSlcViewManager;
        try {
            String str = this.Q4;
            LJIJJ(map);
            Map<String, ? extends Object> map3 = this.K4;
            if (map3 != null && !map3.isEmpty()) {
                setVisible(true);
                c5.getClass();
                Lazy lazy = b5;
                KProperty[] kPropertyArr = Companion.LIZ;
                this.J4 = MapsKt__MapsKt.hashMapOf(TuplesKt.to("data", this.K4), TuplesKt.to("__globalProps", (HashMap) lazy.getValue()));
                if (str != null && !(!Intrinsics.areEqual(str, this.Q4))) {
                    if (this.L4 && (map2 = this.J4) != null && (baseSlcViewManager = this.I4) != null) {
                        baseSlcViewManager.bindData(map2);
                        return;
                    }
                    return;
                }
                String strLJIIZILJ = LJIIZILJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SLICE_ECTAG_");
                sb.append(getTemplateContext().getTemplateName());
                SlcCreateViewInfo slcCreateViewInfo = new SlcCreateViewInfo(strLJIIZILJ, StringBuilderCache.release(sb), "");
                C1896190zKo c1896190zKo = this.H4;
                if (c1896190zKo != null) {
                    c1896190zKo.LIZIZ = true;
                }
                C1896190zKo c1896190zKo2 = new C1896190zKo(new WeakReference(this));
                this.H4 = c1896190zKo2;
                ISlcTemplateProvider templateProvider = getTemplateContext().getRenderContext().getTemplateProvider();
                if (templateProvider != null) {
                    templateProvider.loadTemplate(slcCreateViewInfo, getTemplateContext().getRenderContext().getCustomEventParams(), c1896190zKo2);
                    return;
                }
                return;
            }
            setVisible(false);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.ren.ele.xelements.ect4.SlcECTagElementViewManager", "onUpdateProp", "java/lang/Throwable", ProfileManager.VERSION);
            SlcDebug.assertNotPossible(th, new ALambdaS833S0100000_2(th, 6));
            String message = th.getMessage();
            String str2 = this.O4;
            String str3 = this.P4;
            String str4 = this.S4;
            Companion companion = c5;
            SlcECTagElementViewManager$reportErrorEvent$1 slcECTagElementViewManager$reportErrorEvent$1 = new SlcECTagElementViewManager$reportErrorEvent$1("BIND_DATA", message, str2, str3, str4);
            companion.getClass();
            Companion.LJIIIZ("etag_runtime_error", slcECTagElementViewManager$reportErrorEvent$1);
            throw th;
        }
    }

    public final void LJIJJ(Map<String, ? extends Object> map) {
        Map<String, ? extends Object> map2;
        Object obj;
        Object obj2;
        boolean z;
        Object obj3;
        Object obj4;
        Map map3;
        Object obj5;
        String strLJIILL;
        Object obj6 = map.get("data");
        Map<String, ? extends Object> mapLJI = null;
        if (!(obj6 instanceof Map)) {
            obj6 = null;
        }
        Map<String, ? extends Object> map4 = (Map) obj6;
        if (!this.M4) {
            Object obj7 = map.get("track_params");
            if (!(obj7 instanceof Map)) {
                obj7 = null;
            }
            this.N4 = (Map) obj7;
            String strLJIILL2 = C0DZ4.LJIILL(map.get("tag_show_scene"));
            if (strLJIILL2 == null || StringsKt__StringsKt.isBlank(strLJIILL2)) {
                strLJIILL2 = getTemplateContext().getRenderContext().getBiz();
            }
            this.O4 = strLJIILL2;
            String strLJIILL3 = C0DZ4.LJIILL(map.get("tag_show_page_position"));
            if (strLJIILL3 == null || StringsKt__StringsKt.isBlank(strLJIILL3)) {
                strLJIILL3 = getTemplateContext().getTemplateName();
            }
            this.P4 = strLJIILL3;
        }
        String str = "feature";
        if (map4 != null) {
            String strLJIILL4 = C0DZ4.LJIILL(map4.get("data_type"));
            if (strLJIILL4 != null) {
                str = strLJIILL4;
            }
            this.S4 = str;
            if (Intrinsics.areEqual(str, "slice")) {
                Object obj8 = map4.get("etag_data");
                if (!(obj8 instanceof Map)) {
                    obj8 = null;
                }
                Companion companion = c5;
                companion.getClass();
                Map mapLJII = Companion.LJII((Map) obj8);
                if (mapLJII != null) {
                    obj = mapLJII.get("etag_template_id");
                } else {
                    obj = null;
                }
                this.Q4 = C0DZ4.LJIILL(obj);
                if (mapLJII != null) {
                    obj2 = mapLJII.get("etag_log_extra");
                } else {
                    obj2 = null;
                }
                if (!(obj2 instanceof Map)) {
                    obj2 = null;
                }
                this.R4 = (Map) obj2;
                float fLJ = Companion.LJ(mapLJII);
                Map mapLJIIIIZZ = Companion.LJIIIIZZ(mapLJII);
                if (mapLJIIIIZZ != null && (obj5 = mapLJIIIIZZ.get("tag_code")) != null && (strLJIILL = C0DZ4.LJIILL(obj5)) != null && strLJIILL.length() != 0) {
                    z = false;
                } else {
                    z = true;
                    SlcECTagElementViewManager$reportErrorEvent$1 slcECTagElementViewManager$reportErrorEvent$1 = new SlcECTagElementViewManager$reportErrorEvent$1("TAG_CODE_NULL", "tag_code is null or an empty string", this.O4, this.P4, this.S4);
                    companion.getClass();
                    Companion.LJIIIZ("etag_runtime_error", slcECTagElementViewManager$reportErrorEvent$1);
                }
                if (mapLJII != null) {
                    obj3 = mapLJII.get("etag_raw_data");
                } else {
                    obj3 = null;
                }
                if (!(obj3 instanceof Map)) {
                    obj3 = null;
                }
                Map map5 = (Map) obj3;
                if (map5 != null) {
                    obj4 = map5.get("fields");
                } else {
                    obj4 = null;
                }
                if (!(obj4 instanceof Map)) {
                    obj4 = null;
                }
                Map map6 = (Map) obj4;
                if (!z && fLJ > 0 && map6 != null && !map6.isEmpty()) {
                    HashMap map7 = new HashMap();
                    map7.putAll(map6);
                    Object obj9 = map6.get("extra_fields");
                    if (obj9 instanceof String) {
                        SlcECTagGroupElementViewManager.d5.getClass();
                        map3 = (Map) GsonProtectorUtils.fromJson(SlcECTagGroupElementViewManager.Companion.LIZ(), (String) obj9, Map.class);
                    } else if (obj9 instanceof Map) {
                        map3 = (Map) obj9;
                    } else {
                        map3 = null;
                    }
                    map2 = map7;
                    map2 = map7;
                    if ((map3 instanceof Map) && map3 != null) {
                        map7.putAll(map3);
                        map2 = map7;
                    }
                    mapLJI = map2;
                }
            } else {
                this.Q4 = null;
                this.R4 = null;
                int iLJFF = C0DZ4.LJFF(map4.get("version"), 0);
                c5.getClass();
                map2 = map4;
                if (iLJFF <= 1) {
                    mapLJI = map2;
                } else {
                    Object obj10 = map4.get("fallback");
                    if (!(obj10 instanceof List)) {
                        obj10 = null;
                    }
                    mapLJI = Companion.LJI((List) obj10);
                    if (mapLJI == null || mapLJI.isEmpty()) {
                        SlcDebug.assertNotPossible(null, AFLambdaS335S0000000_37.get$arr$(33));
                        map2 = map4;
                        mapLJI = map2;
                    }
                }
            }
        } else {
            this.S4 = "feature";
            this.Q4 = null;
            this.R4 = null;
        }
        this.K4 = mapLJI;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void setSlcPaddingAndBorder$slice_render_release(List<?> list, float f) {
        this.f.setBorder(YogaEdge.ALL, SlcDimensExtensionsKt.slcDp(Float.valueOf(f), getTemplateContext().getTemplateDisplayMetrics()));
        SlcViewExtensionsKt.LJIIIIZZ(this, C0DZ4.LIZLLL(list));
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final long measure(float f, YogaMeasureMode yogaMeasureMode, float f2, YogaMeasureMode yogaMeasureMode2) {
        return YogaMeasureOutput.make(0, 0);
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void applyLayout(int i, int i2, int i3, int i4) {
        BaseSlcViewManager<?> baseSlcViewManager;
        super.applyLayout(i, i2, i3, i4);
        if (getView().getVisibility() != 8 && (baseSlcViewManager = this.I4) != null) {
            int iRound = Math.round(baseSlcViewManager.f.getLayoutX());
            int iRound2 = Math.round(baseSlcViewManager.f.getLayoutY());
            baseSlcViewManager.applyLayout(iRound, iRound2, Math.round(baseSlcViewManager.f.getLayoutWidth()) + iRound, Math.round(baseSlcViewManager.f.getLayoutHeight()) + iRound2);
        }
    }
}
