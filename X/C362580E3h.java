package X;

import Y.ASListenerS3S0100000_7;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.elements.flexbox.SlcFlexElementViewManager;
import com.bytedance.android.ecom.arch.slice.render.elements.list.SlcListElementView;
import com.bytedance.android.ecom.arch.slice.render.elements.scroll.SlcScrollElementView;
import com.bytedance.android.ecom.arch.slice.render.elements.scroll.SlcScrollElementViewManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.yoga.YogaEdge;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0E3h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C362580E3h extends SlcFlexElementViewManager {
    public Object M4;
    public BaseSlcViewManager<?> N4;
    public boolean O4;
    public boolean P4;
    public boolean Q4;
    public ASListenerS3S0100000_7 R4;
    public C362590E3i S4;

    /* JADX WARN: Type inference failed for: r2v2, types: [X.0E3i] */
    public final boolean LJJ() {
        C362590E3i c362590E3i;
        BaseSlcViewManager<?> baseSlcViewManagerFindViewManagerBySliceKey = getTemplateContext().findViewManagerBySliceKey(C0DZ4.LJIILL(this.M4));
        if (baseSlcViewManagerFindViewManagerBySliceKey == null) {
            return false;
        }
        BaseSlcViewManager<?> baseSlcViewManager = this.N4;
        if (Intrinsics.areEqual(baseSlcViewManager, baseSlcViewManagerFindViewManagerBySliceKey)) {
            return true;
        }
        if (baseSlcViewManager != null) {
            if (baseSlcViewManager instanceof C359550DwU) {
                RecyclerView recyclerView = (RecyclerView) baseSlcViewManager.getView();
                ASListenerS3S0100000_7 aSListenerS3S0100000_7 = this.R4;
                if (aSListenerS3S0100000_7 != null) {
                    recyclerView.removeOnScrollListener(aSListenerS3S0100000_7);
                    this.R4 = null;
                }
            } else if ((baseSlcViewManager instanceof SlcScrollElementViewManager) && (c362590E3i = this.S4) != null) {
                ArrayList<Function4<Integer, Integer, Integer, Integer, Unit>> arrayList = ((SlcScrollElementView) baseSlcViewManager.getView()).d;
                if (arrayList != null) {
                    arrayList.remove(c362590E3i);
                }
                this.S4 = null;
            }
        }
        this.N4 = baseSlcViewManagerFindViewManagerBySliceKey;
        if (baseSlcViewManagerFindViewManagerBySliceKey instanceof C359550DwU) {
            RecyclerView recyclerView2 = (RecyclerView) baseSlcViewManagerFindViewManagerBySliceKey.getView();
            ASListenerS3S0100000_7 aSListenerS3S0100000_72 = this.R4;
            if (aSListenerS3S0100000_72 != null) {
                recyclerView2.removeOnScrollListener(aSListenerS3S0100000_72);
            }
            RecyclerView recyclerView3 = (RecyclerView) baseSlcViewManagerFindViewManagerBySliceKey.getView();
            ASListenerS3S0100000_7 aSListenerS3S0100000_73 = this.R4;
            if (aSListenerS3S0100000_73 == null) {
                aSListenerS3S0100000_73 = new ASListenerS3S0100000_7(this, 1);
                this.R4 = aSListenerS3S0100000_73;
            }
            recyclerView3.addOnScrollListener(aSListenerS3S0100000_73);
        } else if (baseSlcViewManagerFindViewManagerBySliceKey instanceof SlcScrollElementViewManager) {
            SlcScrollElementView slcScrollElementView = (SlcScrollElementView) baseSlcViewManagerFindViewManagerBySliceKey.getView();
            C362590E3i c362590E3i2 = this.S4;
            C362590E3i c362590E3i3 = c362590E3i2;
            if (c362590E3i2 == null) {
                ?? r2 = new Function4<Integer, Integer, Integer, Integer, Unit>() { // from class: X.0E3i
                    @Override // kotlin.jvm.functions.Function4
                    public final Unit invoke(Integer num, Integer num2, Integer num3, Integer num4) {
                        num.intValue();
                        num2.intValue();
                        num3.intValue();
                        num4.intValue();
                        C362580E3h c362580E3h = this.a;
                        c362580E3h.P4 = true;
                        c362580E3h.getTemplateContext().blockLayoutLogOnce$slice_render_release();
                        c362580E3h.bindData(c362580E3h.getDataCtx());
                        c362580E3h.P4 = false;
                        return Unit.INSTANCE;
                    }
                };
                this.S4 = r2;
                c362590E3i3 = r2;
            }
            ArrayList<Function4<Integer, Integer, Integer, Integer, Unit>> arrayList2 = slcScrollElementView.d;
            ArrayList<Function4<Integer, Integer, Integer, Integer, Unit>> arrayList3 = arrayList2;
            if (arrayList2 == null) {
                ArrayList<Function4<Integer, Integer, Integer, Integer, Unit>> arrayList4 = new ArrayList<>();
                slcScrollElementView.d = arrayList4;
                arrayList3 = arrayList4;
            }
            if (!arrayList3.contains(c362590E3i3)) {
                arrayList3.add(c362590E3i3);
            }
        }
        this.O4 = baseSlcViewManagerFindViewManagerBySliceKey instanceof SlcScrollElementViewManager;
        return true;
    }

    public C362580E3h(SlcTemplateContext slcTemplateContext) {
        super(slcTemplateContext);
        setEnableBeforeBindData(true);
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.flexbox.SlcFlexElementViewManager, com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final /* bridge */ /* synthetic */ View onCreateView(Context context) {
        return onCreateView(context);
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.flexbox.SlcFlexElementViewManager, com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final C283300Awn onCreateView(final Context context) {
        return new C283300Awn(context) { // from class: X.0Awj
            @Override // X.C283300Awn, com.bytedance.android.ecom.arch.slice.render.widget.yoga.SlcYogaLayout, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.ren.ele.scrollbar.SlcScrollBarElementView", "com_bytedance_android_ecom_arch_slice_render_elements_scrollbar_SlcScrollBarElementView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewGroupManager, com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onAfterBindSelf(Map<String, ? extends Object> map) {
        boolean z;
        super.onAfterBindSelf(map);
        if (this.M4 != null && this.N4 == null && !LJJ()) {
            getTemplateContext().runOnceOnAfterBind$slice_render_release(new Runnable() { // from class: X.0E3j
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (!this.a.LJJ()) {
                        Context context = this.a.getContext();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ScrollBar cannot find depend: ");
                        sb.append(this.a.M4);
                        SlcDebug.LIZJ(context, StringBuilderCache.release(sb));
                    }
                }
            });
        }
        if (!this.P4) {
            BaseSlcViewManager<?> baseSlcViewManager = this.N4;
            if (baseSlcViewManager != null && (baseSlcViewManager instanceof SlcScrollElementViewManager)) {
                z = true;
            } else {
                z = false;
            }
            this.O4 = z;
        }
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.flexbox.SlcFlexElementViewManager, com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onUpdateProp(Map<String, ? extends Object> map) {
        super.onUpdateProp(map);
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            Object value = entry.getValue();
            String key = entry.getKey();
            int iHashCode = key.hashCode();
            if (iHashCode != -1335339412) {
                if (iHashCode == -52544889 && key.equals("vertical_orientation")) {
                    this.Q4 = C0DZ4.LIZ(value);
                }
            } else if (key.equals("depend") && (!Intrinsics.areEqual(this.M4, value))) {
                this.M4 = value;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v4, types: [android.view.View] */
    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final Map<String, Object> onBeforeBindData(Map<String, ? extends Object> map) {
        String type;
        SlcElement element;
        int iComputeHorizontalScrollRange;
        int iComputeHorizontalScrollExtent;
        int iComputeHorizontalScrollOffset;
        float measuredWidth;
        float layoutPadding;
        BaseSlcViewManager<?> baseSlcViewManager = this.N4;
        if (baseSlcViewManager != null && baseSlcViewManager.getView().isLaidOut()) {
            View view = baseSlcViewManager.getView();
            if (baseSlcViewManager instanceof C359550DwU) {
                C359550DwU c359550DwU = (C359550DwU) baseSlcViewManager;
                boolean zLIZ = C0DZ4.LIZ(c359550DwU.J4);
                SlcListElementView view2 = c359550DwU.getView();
                if (zLIZ) {
                    iComputeHorizontalScrollRange = view2.computeVerticalScrollRange();
                    iComputeHorizontalScrollExtent = view2.computeVerticalScrollExtent();
                    iComputeHorizontalScrollOffset = view2.computeVerticalScrollOffset();
                } else {
                    iComputeHorizontalScrollRange = view2.computeHorizontalScrollRange();
                    iComputeHorizontalScrollExtent = view2.computeHorizontalScrollExtent();
                    iComputeHorizontalScrollOffset = view2.computeHorizontalScrollOffset();
                }
            } else if (view instanceof SlcScrollElementView) {
                SlcScrollElementView slcScrollElementView = (SlcScrollElementView) view;
                iComputeHorizontalScrollRange = slcScrollElementView.computeHorizontalScrollRange();
                iComputeHorizontalScrollExtent = slcScrollElementView.computeHorizontalScrollExtent();
                iComputeHorizontalScrollOffset = slcScrollElementView.computeHorizontalScrollOffset();
            } else {
                Context context = getContext();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ScrollBar 不支持的depend类型: ");
                BaseSlcViewManager<?> baseSlcViewManager2 = this.N4;
                if (baseSlcViewManager2 != null && (element = baseSlcViewManager2.getElement()) != null) {
                    type = element.getType();
                } else {
                    type = null;
                }
                sb.append(type);
                SlcDebug.LIZJ(context, StringBuilderCache.release(sb));
                super.onBeforeBindData(map);
                return map;
            }
            if (this.Q4) {
                measuredWidth = getView().getMeasuredHeight() - this.f.getLayoutPadding(YogaEdge.TOP);
                layoutPadding = this.f.getLayoutPadding(YogaEdge.BOTTOM);
            } else {
                measuredWidth = getView().getMeasuredWidth() - this.f.getLayoutPadding(YogaEdge.LEFT);
                layoutPadding = this.f.getLayoutPadding(YogaEdge.RIGHT);
            }
            float f = measuredWidth - layoutPadding;
            float f2 = iComputeHorizontalScrollOffset / (iComputeHorizontalScrollRange - iComputeHorizontalScrollExtent);
            float f3 = (iComputeHorizontalScrollExtent * f) / iComputeHorizontalScrollRange;
            float f4 = getTemplateContext().getTemplateDisplayMetrics().viewScaledDensity;
            HashMap map2 = new HashMap();
            map2.putAll(map);
            map2.put("slc_percent", Float.valueOf(f2));
            map2.put("slc_thumb_length", Float.valueOf(f3 / f4));
            map2.put("slc_thumb_offset", Float.valueOf(((f - f3) * f2) / f4));
            return map2;
        }
        super.onBeforeBindData(map);
        return map;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View] */
    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onSelfLayout(int i, int i2, int i3, int i4) {
        super.onSelfLayout(i, i2, i3, i4);
        if (!this.O4) {
            return;
        }
        this.O4 = false;
        TimonTransmit.android_view_View_post(getView(), new Runnable() { // from class: X.0E3l
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C362580E3h c362580E3h = this.a;
                c362580E3h.P4 = true;
                c362580E3h.getTemplateContext().blockLayoutLogOnce$slice_render_release();
                c362580E3h.bindData(c362580E3h.getDataCtx());
                c362580E3h.P4 = false;
            }
        });
    }
}
