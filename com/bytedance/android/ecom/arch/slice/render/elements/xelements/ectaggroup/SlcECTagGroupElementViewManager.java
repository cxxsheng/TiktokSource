package com.bytedance.android.ecom.arch.slice.render.elements.xelements.ectaggroup;

import X.C0DZ4;
import X.C1870860yfx;
import X.C1885230z38;
import X.C1896400zL9;
import X.C1896470zLG;
import X.ViewOnAttachStateChangeListenerC1896430zLC;
import android.content.Context;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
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
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.yoga.YogaNode;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS16S0102000_7;
import kotlin.jvm.internal.ALambdaS27S2300000_37;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public final class SlcECTagGroupElementViewManager extends BaseSlcViewManager<SlcECTagGroupElementView> {
    public static final /* synthetic */ KProperty[] a5;
    public static final Lazy b5;
    public static Function1<? super Long, Unit> c5;
    public static final Companion d5;
    public Object H4;
    public Object I4;
    public List<String> J4;
    public Map<String, ? extends Object> K4;
    public SlcElement L4;
    public List<? extends Map<String, ? extends Object>> M4;
    public List<? extends Map<String, ? extends Object>> N4;
    public Map<String, ? extends Object> O4;
    public String P4;
    public String Q4;
    public long R4;
    public boolean S4;
    public String T4;
    public boolean U4;
    public boolean V4;
    public final Lazy W4;
    public final Lazy X4;
    public final ViewOnAttachStateChangeListenerC1896430zLC Y4;
    public long Z4;

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final String LJ() {
        return LJFF();
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final YogaNode onCreateYogaNode() {
        YogaNode yogaNodeLJ = C1870860yfx.LJ(this, true);
        yogaNodeLJ.setFlexShrink(0.0f);
        return yogaNodeLJ;
    }

    public final void LJIILLIIL() {
        if (this.V4) {
            Lazy lazy = this.W4;
            KProperty[] kPropertyArr = a5;
            C1896400zL9 c1896400zL9 = (C1896400zL9) lazy.getValue();
            Object value = this.X4.getValue();
            c1896400zL9.getClass();
            SlcDebug.assertMainThread();
            c1896400zL9.LIZLLL.remove(value);
            if (c1896400zL9.LIZLLL.isEmpty()) {
                c1896400zL9.LIZIZ = false;
                QmiHandler.removeCallbacks2(c1896400zL9.LIZJ, c1896400zL9.LJ);
            }
            this.V4 = false;
        }
    }

    public final SlcECTagGroupLayoutBuilder LJIIZILJ() {
        View viewOnGetMeasureView = onGetMeasureView();
        if (viewOnGetMeasureView instanceof SlcECTagGroupElementView) {
            SlcECTagGroupElementView slcECTagGroupElementView = (SlcECTagGroupElementView) viewOnGetMeasureView;
            SlcECTagGroupLayoutBuilder layoutBuilder$slice_render_release = slcECTagGroupElementView.getLayoutBuilder$slice_render_release();
            if (layoutBuilder$slice_render_release == null) {
                SlcECTagGroupLayoutBuilder slcECTagGroupLayoutBuilder = new SlcECTagGroupLayoutBuilder(getTemplateContext(), slcECTagGroupElementView);
                slcECTagGroupElementView.setLayoutBuilder$slice_render_release(slcECTagGroupLayoutBuilder);
                return slcECTagGroupLayoutBuilder;
            }
            return layoutBuilder$slice_render_release;
        }
        SlcDebug.assertNotPossible(null, AFLambdaS335S0000000_37.get$arr$(39));
        return null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcECTagGroupElementViewManager.class), "timer", "getTimer()Lcom/bytedance/android/ecom/arch/slice/render/elements/xelements/ectag/ECTagCloseableTimer;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcECTagGroupElementViewManager.class), "timerListener", "getTimerListener()Lcom/bytedance/android/ecom/arch/slice/render/elements/xelements/ectaggroup/SlcECTagGroupElementViewManager$timerListener$2$1;");
        Reflection.property1(propertyReference1Impl2);
        a5 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        d5 = new Companion();
        b5 = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(38));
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

    public final void LJIJI() {
        boolean z;
        String uniqueNodeId = getTemplateContext().getUniqueNodeId();
        if (uniqueNodeId != null && uniqueNodeId.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        List<? extends Map<String, ? extends Object>> list = null;
        if (z) {
            SlcDebug.assertNotPossible(null, new ALambdaS868S0100000_37(this, 19));
            LJIILLIIL();
            return;
        }
        if (this.T4.length() == 0) {
            SlcDebug.assertNotPossible(null, new ALambdaS868S0100000_37(this, 20));
            LJIILLIIL();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECTag_");
        sb.append(uniqueNodeId);
        sb.append('_');
        sb.append(this.T4);
        String strRelease = StringBuilderCache.release(sb);
        SlcECTagElementViewManager.Companion companion = SlcECTagElementViewManager.c5;
        SlcRenderContext renderContext = getTemplateContext().getRenderContext();
        companion.getClass();
        if (SlcECTagElementViewManager.Companion.LIZJ(renderContext, strRelease)) {
            LJIILLIIL();
            return;
        }
        float fLJFF = SlcECTagElementViewManager.Companion.LJFF(getView());
        if (fLJFF > 0 && fLJFF >= 0.25f) {
            Map<String, ? extends Object> map = this.O4;
            String str = this.P4;
            String str2 = this.Q4;
            Companion companion2 = d5;
            List<? extends Map<String, ? extends Object>> list2 = this.M4;
            companion2.getClass();
            List listLJ = Companion.LJ(list2);
            SlcECTagGroupLayoutBuilder slcECTagGroupLayoutBuilderLJIIZILJ = LJIIZILJ();
            if (slcECTagGroupLayoutBuilderLJIIZILJ != null) {
                list = slcECTagGroupLayoutBuilderLJIIZILJ.LJJI;
            }
            SlcECTagElementViewManager.Companion.LJIIIZ("etag_group_show", new ALambdaS27S2300000_37(map, str, str2, listLJ, Companion.LJ(list), 0));
            SlcECTagElementViewManager.Companion.LIZIZ(getTemplateContext().getRenderContext(), strRelease);
            LJIILLIIL();
        }
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final Map<String, Object> onBeforeBindData(Map<String, ? extends Object> map) {
        this.S4 = true;
        this.Z4 = SystemClock.elapsedRealtime();
        super.onBeforeBindData(map);
        return map;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final View onCreateView(Context context) {
        SlcECTagGroupElementView slcECTagGroupElementView = new SlcECTagGroupElementView(context);
        slcECTagGroupElementView.setLayoutBuilder$slice_render_release(new SlcECTagGroupLayoutBuilder(getTemplateContext(), slcECTagGroupElementView));
        return slcECTagGroupElementView;
    }

    public static final class Companion {
        public static final /* synthetic */ KProperty[] LIZ;

        static {
            PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Companion.class), "gson", "getGson$slice_render_release()Lcom/google/gson/Gson;");
            Reflection.property1(propertyReference1Impl);
            LIZ = new KProperty[]{propertyReference1Impl};
        }

        public static Gson LIZ() {
            Lazy lazy = SlcECTagGroupElementViewManager.b5;
            KProperty[] kPropertyArr = LIZ;
            return (Gson) lazy.getValue();
        }

        public static Map LIZLLL(Object obj) {
            try {
                if (obj instanceof String) {
                    Object objFromJson = LIZ().fromJson((String) obj, Map.class);
                    if (!(objFromJson instanceof Map)) {
                        objFromJson = null;
                    }
                    return (Map) objFromJson;
                }
                if (!(obj instanceof Map)) {
                    return null;
                }
                if (!(obj instanceof Map)) {
                    obj = null;
                }
                return (Map) obj;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.ren.ele.xelements.ectaggroup.SlcECTagGroupElementViewManager$Companion", "getTagGroupData", "java/lang/Throwable", ProfileManager.VERSION);
                SlcDebug.assertNotPossible(th, AFLambdaS335S0000000_37.get$arr$(37));
                return null;
            }
        }

        public static SlcElement LIZIZ(Object obj) {
            try {
                if (obj instanceof String) {
                    return (SlcElement) LIZ().fromJson((String) obj, SlcElement.class);
                }
                if (obj instanceof Map) {
                    return (SlcElement) LIZ().fromJson(LIZ().toJson(obj), SlcElement.class);
                }
                return null;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.ren.ele.xelements.ectaggroup.SlcECTagGroupElementViewManager$Companion", "getSplitterElement", "java/lang/Throwable", ProfileManager.VERSION);
                SlcDebug.assertNotPossible(th, AFLambdaS335S0000000_37.get$arr$(36));
                return null;
            }
        }

        public static List LIZJ(List list) {
            boolean z;
            Object obj;
            boolean z2;
            Object obj2;
            String strLJIILL;
            if (list != null && !list.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                Map map = (Map) list.get(i);
                if (map != null) {
                    obj = map.get("etag_data");
                } else {
                    obj = null;
                }
                if (!(obj instanceof Map)) {
                    obj = null;
                }
                Map map2 = (Map) obj;
                if (map2 != null && !map2.isEmpty()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    arrayList.add("");
                } else {
                    SlcECTagElementViewManager.c5.getClass();
                    Map mapLJIIIIZZ = SlcECTagElementViewManager.Companion.LJIIIIZZ(map2);
                    if (mapLJIIIIZZ != null && (obj2 = mapLJIIIIZZ.get("tag_code")) != null && (strLJIILL = C0DZ4.LJIILL(obj2)) != null) {
                        arrayList.add(strLJIILL);
                    } else {
                        arrayList.add("");
                    }
                }
            }
            return arrayList;
        }

        public static List LJ(List list) {
            boolean z;
            Object obj;
            if (list != null && !list.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                Map map = (Map) list.get(i);
                if (map != null) {
                    obj = map.get("etag_data");
                } else {
                    obj = null;
                }
                if (!(obj instanceof Map)) {
                    obj = null;
                }
                SlcECTagElementViewManager.c5.getClass();
                arrayList.add(SlcECTagElementViewManager.Companion.LJIIIIZZ((Map) obj));
            }
            return arrayList;
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0zLC] */
    public SlcECTagGroupElementViewManager(SlcTemplateContext slcTemplateContext) {
        super(slcTemplateContext);
        this.P4 = slcTemplateContext.getRenderContext().getBiz();
        this.Q4 = slcTemplateContext.getTemplateName();
        this.T4 = "";
        this.W4 = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS868S0100000_37(slcTemplateContext, 17));
        this.X4 = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 18));
        this.Y4 = new View.OnAttachStateChangeListener() { // from class: X.0zLC
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view) {
                this.a.LJIILLIIL();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view) {
                SlcECTagGroupElementViewManager slcECTagGroupElementViewManager = this.a;
                if (!slcECTagGroupElementViewManager.V4) {
                    slcECTagGroupElementViewManager.V4 = true;
                    Lazy lazy = slcECTagGroupElementViewManager.W4;
                    KProperty[] kPropertyArr = SlcECTagGroupElementViewManager.a5;
                    ((C1896400zL9) lazy.getValue()).LIZ((C1896470zLG) slcECTagGroupElementViewManager.X4.getValue());
                    slcECTagGroupElementViewManager.LJIJI();
                }
            }
        };
        setEnableMeasureOnLayout(true);
        setEnableBeforeBindData(true);
        setEnableAfterBindData(true);
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onAfterBindData(Map<String, ? extends Object> map) {
        super.onAfterBindData(map);
        if (isHidden()) {
            LJIILLIIL();
        } else if (!getTemplateContext().getRenderContext().isPreRender()) {
            if (!this.U4) {
                getView().addOnAttachStateChangeListener(this.Y4);
                this.U4 = true;
            }
            if (getView().isAttachedToWindow() && !this.V4) {
                this.V4 = true;
                Lazy lazy = this.W4;
                KProperty[] kPropertyArr = a5;
                ((C1896400zL9) lazy.getValue()).LIZ((C1896470zLG) this.X4.getValue());
                LJIJI();
            }
        }
        this.R4 = SystemClock.elapsedRealtime() - this.Z4;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final C1885230z38 LIZIZ(MotionEvent motionEvent) {
        float f;
        ISlcViewManager slcViewManager;
        int childCount = getView().getChildCount();
        SlcECTagGroupLayoutBuilder layoutBuilder$slice_render_release = getView().getLayoutBuilder$slice_render_release();
        if (layoutBuilder$slice_render_release != null) {
            f = layoutBuilder$slice_render_release.LJIIJ;
        } else {
            f = 1.0f;
        }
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
                    float scrollX = getView().getScrollX() - (baseSlcViewManager.getView().getLeft() * f);
                    float fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(getView()) - (baseSlcViewManager.getView().getTop() * f);
                    motionEvent.offsetLocation(scrollX, fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
                    C1885230z38 c1885230z38LIZIZ = baseSlcViewManager.LIZIZ(motionEvent);
                    motionEvent.offsetLocation(-scrollX, -fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
                    if (c1885230z38LIZIZ != null) {
                        return new C1885230z38(this, false);
                    }
                }
            } else {
                SlcDebug.assertNotPossible(null, new ALambdaS16S0102000_7(this, i, childCount, 2));
            }
        }
        return super.LIZIZ(motionEvent);
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onUpdateProp(Map<String, ? extends Object> map) {
        boolean z;
        boolean z2;
        String strJoinToString$default;
        List<? extends Map<String, ? extends Object>> list;
        SlcECTagGroupLayoutBuilder slcECTagGroupLayoutBuilderLJIIZILJ = LJIIZILJ();
        Object obj = null;
        if (slcECTagGroupLayoutBuilderLJIIZILJ != null) {
            try {
                Object obj2 = map.get("track_params");
                if (!(obj2 instanceof Map)) {
                    obj2 = null;
                }
                this.O4 = (Map) obj2;
                String strLJIILL = C0DZ4.LJIILL(map.get("tag_show_scene"));
                if (strLJIILL == null || StringsKt__StringsKt.isBlank(strLJIILL)) {
                    strLJIILL = getTemplateContext().getRenderContext().getBiz();
                }
                this.P4 = strLJIILL;
                String strLJIILL2 = C0DZ4.LJIILL(map.get("tag_show_page_position"));
                if (strLJIILL2 == null || StringsKt__StringsKt.isBlank(strLJIILL2)) {
                    strLJIILL2 = getTemplateContext().getTemplateName();
                }
                this.Q4 = strLJIILL2;
                Object obj3 = map.get("tag_group_data");
                if (!Intrinsics.areEqual(this.H4, obj3)) {
                    this.H4 = obj3;
                    Function1<? super Long, Unit> function1 = c5;
                    if (function1 == null) {
                        d5.getClass();
                        this.K4 = Companion.LIZLLL(obj3);
                    } else {
                        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                        d5.getClass();
                        this.K4 = Companion.LIZLLL(obj3);
                        function1.invoke(Long.valueOf(SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos));
                    }
                    z = true;
                } else {
                    z = false;
                }
                Object obj4 = map.get("ignore_tags");
                if (!(obj4 instanceof List)) {
                    obj4 = null;
                }
                List<String> list2 = (List) obj4;
                if (!Intrinsics.areEqual(this.J4, list2)) {
                    this.J4 = list2;
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z || z2) {
                    Map<String, ? extends Object> map2 = this.K4;
                    List<String> list3 = this.J4;
                    if (map2 != null && !map2.isEmpty()) {
                        Object obj5 = map2.get("etag_list");
                        if (obj5 instanceof List) {
                            obj = obj5;
                        }
                        List<? extends Map<String, ? extends Object>> list4 = (List) obj;
                        this.M4 = list4;
                        this.N4 = LJIJ(list4, list3);
                        Companion companion = d5;
                        List<? extends Map<String, ? extends Object>> list5 = this.M4;
                        companion.getClass();
                        List listLIZJ = Companion.LIZJ(list5);
                        if (listLIZJ == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(listLIZJ, "_", null, null, 0, null, null, 62, null)) == null) {
                            strJoinToString$default = "";
                        }
                        this.T4 = strJoinToString$default;
                        Object obj6 = map2.get("etag_list_splitter");
                        if (!Intrinsics.areEqual(this.I4, obj6)) {
                            this.I4 = obj6;
                            this.L4 = Companion.LIZIZ(obj6);
                        }
                    }
                }
                boolean zLIZ = C0DZ4.LIZ(map.get("layout_opt"));
                Map<String, ? extends Object> map3 = this.K4;
                if (map3 != null && !map3.isEmpty() && (list = this.N4) != null && !list.isEmpty()) {
                    setVisible(true);
                } else {
                    SlcDebug.LIZJ(getTemplateContext().getContext(), "SlcECTagGroupElementViewManager has no valid ECTag");
                    setVisible(false);
                }
                float f = 2.0f;
                float fLIZJ = C0DZ4.LIZJ(2.0f, map.get("tag_gap"));
                float f2 = 0;
                if (fLIZJ >= f2) {
                    f = fLIZJ;
                }
                float f3 = 6.0f;
                float fLIZJ2 = C0DZ4.LIZJ(6.0f, map.get("line_gap"));
                if (fLIZJ2 >= f2) {
                    f3 = fLIZJ2;
                }
                int iLJFF = C0DZ4.LJFF(map.get("max_line"), 1);
                if (iLJFF <= 0) {
                    iLJFF = UserPublishActiveness.INVALID_VALUE;
                }
                float fLIZJ3 = C0DZ4.LIZJ(14.0f, map.get("adapt_height"));
                if (fLIZJ3 <= f2) {
                    fLIZJ3 = 14.0f;
                }
                if (f != slcECTagGroupLayoutBuilderLJIIZILJ.LJFF) {
                    slcECTagGroupLayoutBuilderLJIIZILJ.LJFF = f;
                    slcECTagGroupLayoutBuilderLJIIZILJ.LIZIZ();
                    slcECTagGroupLayoutBuilderLJIIZILJ.LJJIIJZLJL.requestLayout();
                }
                if (f3 != slcECTagGroupLayoutBuilderLJIIZILJ.LJI) {
                    slcECTagGroupLayoutBuilderLJIIZILJ.LJI = f3;
                    slcECTagGroupLayoutBuilderLJIIZILJ.LIZIZ();
                    slcECTagGroupLayoutBuilderLJIIZILJ.LJJIIJZLJL.requestLayout();
                }
                if (iLJFF != slcECTagGroupLayoutBuilderLJIIZILJ.LJII) {
                    slcECTagGroupLayoutBuilderLJIIZILJ.LJII = iLJFF;
                    slcECTagGroupLayoutBuilderLJIIZILJ.LIZIZ();
                    slcECTagGroupLayoutBuilderLJIIZILJ.LJJIIJZLJL.requestLayout();
                }
                if (fLIZJ3 != slcECTagGroupLayoutBuilderLJIIZILJ.LJIIIIZZ) {
                    slcECTagGroupLayoutBuilderLJIIZILJ.LJIIIIZZ = fLIZJ3;
                    slcECTagGroupLayoutBuilderLJIIZILJ.LJIIIZ = SlcDimensExtensionsKt.slcDpFloat(Float.valueOf(fLIZJ3), slcECTagGroupLayoutBuilderLJIIZILJ.LJJIIJ.getTemplateDisplayMetrics());
                    slcECTagGroupLayoutBuilderLJIIZILJ.LJIIJ = fLIZJ3 / 14.0f;
                    slcECTagGroupLayoutBuilderLJIIZILJ.LJIIJJI = true;
                    slcECTagGroupLayoutBuilderLJIIZILJ.LIZIZ();
                    slcECTagGroupLayoutBuilderLJIIZILJ.LJJIIJZLJL.requestLayout();
                }
                SlcElement slcElement = this.L4;
                if (!Intrinsics.areEqual(slcElement, slcECTagGroupLayoutBuilderLJIIZILJ.LJIIL)) {
                    slcECTagGroupLayoutBuilderLJIIZILJ.LJIIL = slcElement;
                    slcECTagGroupLayoutBuilderLJIIZILJ.LJIILIIL = true;
                    slcECTagGroupLayoutBuilderLJIIZILJ.LIZIZ();
                    slcECTagGroupLayoutBuilderLJIIZILJ.LJJIIJZLJL.requestLayout();
                }
                List<? extends Map<String, ? extends Object>> list6 = this.N4;
                if (true ^ Intrinsics.areEqual(list6, slcECTagGroupLayoutBuilderLJIIZILJ.LJIILJJIL)) {
                    slcECTagGroupLayoutBuilderLJIIZILJ.LJIILJJIL = list6;
                    slcECTagGroupLayoutBuilderLJIIZILJ.LIZIZ();
                    slcECTagGroupLayoutBuilderLJIIZILJ.LJJIIJZLJL.requestLayout();
                }
                slcECTagGroupLayoutBuilderLJIIZILJ.LJIIZILJ = this.O4;
                slcECTagGroupLayoutBuilderLJIIZILJ.LJIJ = this.P4;
                slcECTagGroupLayoutBuilderLJIIZILJ.LJIJI = this.Q4;
                if (zLIZ != slcECTagGroupLayoutBuilderLJIIZILJ.LIZ) {
                    slcECTagGroupLayoutBuilderLJIIZILJ.LIZ = zLIZ;
                    slcECTagGroupLayoutBuilderLJIIZILJ.LIZIZ();
                    slcECTagGroupLayoutBuilderLJIIZILJ.LJJIIJZLJL.requestLayout();
                    return;
                }
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.ren.ele.xelements.ectaggroup.SlcECTagGroupElementViewManager", "onUpdateProp", "java/lang/Throwable", ProfileManager.VERSION);
                SlcDebug.assertNotPossible(th, new ALambdaS833S0100000_2(th, 7));
                final String message = th.getMessage();
                final String str = this.P4;
                final String str2 = this.Q4;
                SlcECTagElementViewManager.Companion companion2 = SlcECTagElementViewManager.c5;
                Function0<HashMap<String, Object>> function0 = new Function0<HashMap<String, Object>>() { // from class: com.bytedance.android.ecom.arch.slice.render.elements.xelements.ectaggroup.SlcECTagGroupElementViewManager$reportErrorEvent$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ HashMap<String, Object> invoke() {
                        HashMap<String, Object> map4 = new HashMap<>();
                        map4.put("error_code", "BIND_DATA");
                        map4.put("error_msg", message);
                        map4.put("tag_show_scene", str);
                        map4.put("tag_show_page_position", str2);
                        SlcECTagElementViewManager.c5.getClass();
                        SlcECTagElementViewManager.Companion.LIZ(map4);
                        map4.put("component_type", "etag_group");
                        return map4;
                    }
                };
                companion2.getClass();
                SlcECTagElementViewManager.Companion.LJIIIZ("etag_runtime_error", function0);
                throw th;
            }
        }
        SlcDebug.assertNotPossible(null, AFLambdaS335S0000000_37.get$arr$(40));
    }

    public final List<Map<String, Object>> LJIJ(List<? extends Map<String, ? extends Object>> list, List<String> list2) {
        boolean z;
        Object obj;
        Object obj2;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : list) {
            Map map = (Map) obj3;
            if (map != null) {
                obj = map.get("data_type");
            } else {
                obj = null;
            }
            SlcDebug.LIZ(Intrinsics.areEqual(obj, "slice"), null, new ALambdaS532S0200000_7(this, list2, 23));
            if (map != null) {
                obj2 = map.get("etag_data");
            } else {
                obj2 = null;
            }
            if (!(obj2 instanceof Map)) {
                obj2 = null;
            }
            SlcECTagElementViewManager.c5.getClass();
            Map mapLJII = SlcECTagElementViewManager.Companion.LJII((Map) obj2);
            if (mapLJII != null && !mapLJII.isEmpty() && SlcECTagElementViewManager.Companion.LJ(mapLJII) > 0.0f) {
                Object obj4 = mapLJII.get("etag_log_extra");
                if (!(obj4 instanceof Map)) {
                    obj4 = null;
                }
                Map map2 = (Map) obj4;
                if (map2 != null) {
                    Object obj5 = map2.get("tag_info");
                    if (!(obj5 instanceof Map)) {
                        obj5 = null;
                    }
                    Map map3 = (Map) obj5;
                    if (map3 != null) {
                        Object obj6 = map3.get("tag_code");
                        if (!(obj6 instanceof String)) {
                            obj6 = null;
                        }
                        String str = (String) obj6;
                        if (str != null && str.length() != 0 && (list2 == null || !list2.contains(str))) {
                            arrayList.add(obj3);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onSelfLayout(int i, int i2, int i3, int i4) {
        final int size;
        List<? extends Map<String, ? extends Object>> list;
        super.onSelfLayout(i, i2, i3, i4);
        if (this.S4) {
            final int size2 = 0;
            this.S4 = false;
            final String str = this.P4;
            final String str2 = this.Q4;
            final long j = this.R4;
            List<? extends Map<String, ? extends Object>> list2 = this.M4;
            if (list2 != null) {
                size = list2.size();
            } else {
                size = 0;
            }
            SlcECTagGroupLayoutBuilder slcECTagGroupLayoutBuilderLJIIZILJ = LJIIZILJ();
            if (slcECTagGroupLayoutBuilderLJIIZILJ != null && (list = slcECTagGroupLayoutBuilderLJIIZILJ.LJJI) != null) {
                size2 = list.size();
            }
            SlcECTagElementViewManager.Companion companion = SlcECTagElementViewManager.c5;
            Function0<HashMap<String, Object>> function0 = new Function0<HashMap<String, Object>>() { // from class: com.bytedance.android.ecom.arch.slice.render.elements.xelements.ectaggroup.SlcECTagGroupElementViewManager$reportPerfEvent$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ HashMap<String, Object> invoke() {
                    HashMap<String, Object> map = new HashMap<>();
                    map.put("tag_show_scene", str);
                    map.put("tag_show_page_position", str2);
                    map.put("etag_render_duration", Long.valueOf(j));
                    map.put("tag_info_list_length", Integer.valueOf(size));
                    map.put("render_tag_info_list_length", Integer.valueOf(size2));
                    SlcECTagElementViewManager.c5.getClass();
                    SlcECTagElementViewManager.Companion.LIZ(map);
                    map.put("component_type", "etag_group");
                    return map;
                }
            };
            companion.getClass();
            SlcECTagElementViewManager.Companion.LJIIIZ("etag_performance_log", function0);
        }
    }
}
