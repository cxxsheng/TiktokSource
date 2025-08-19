package X;

import Y.ACListenerS17S0200000_3;
import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.locallife.host.poi.view.tempo.widget.PoiHonorTag;
import com.bytedance.locallife.host.poi.view.tempo.widget.PoiRank;
import com.bytedance.locallife.host.poi.view.tempo.widget.WidgetUtils;
import com.bytedance.locallife.tempo2.node.StretchNode;
import com.bytedance.locallife.tempo2.view.DrawDecorator;
import com.bytedance.locallife.tempo2.view.holder.NodeViewHolder;
import com.bytedance.locallife.tempo2.view.text.TempoTextViewV2;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0ys0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1878330ys0 extends HorizontalScrollView implements InterfaceC1871030ygE {
    public static final /* synthetic */ KProperty<Object>[] q;
    public final LinearLayout a;
    public final LinearLayout b;
    public final List<C1878440ysB> c;
    public final List<C1878440ysB> d;
    public float e;
    public final C1878370ys4 f;
    public final C1878380ys5 g;
    public final C1878390ys6 h;
    public final C1878400ys7 i;
    public final C1878410ys8 j;
    public final C1878420ys9 k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Set<C1878440ysB> f3852m;
    public Function2<? super String, ? super Integer, Unit> n;
    public Function2<? super String, ? super Integer, Unit> o;
    public Function0<Unit> p;

    public final float getFontScale$locallife_impl_release() {
        return this.e;
    }

    @Override // X.InterfaceC1871030ygE
    public boolean getClipsToBounds() {
        return C1872930yjI.LIZIZ(this);
    }

    @Override // X.InterfaceC1871030ygE
    public DrawDecorator getDrawDecorator() {
        return C1872930yjI.LIZJ(this);
    }

    @Override // X.InterfaceC1871030ygE
    public boolean getEnableInterceptRequestLayoutFlag() {
        return C1872930yjI.LIZLLL(this);
    }

    @Override // X.InterfaceC1871030ygE
    public StretchNode getNodeData() {
        return C1872930yjI.LJ(this);
    }

    @Override // X.InterfaceC1871030ygE
    public InterfaceC1872950yjK getShaderIDrawer() {
        return C1872930yjI.LJFF(this);
    }

    public String getSlot() {
        return C1872930yjI.LJI(this);
    }

    @Override // X.InterfaceC1871030ygE
    public NodeViewHolder getViewHolder() {
        return C1872930yjI.LJII(this);
    }

    public final List<PoiHonorTag> getHonorTags$locallife_impl_release() {
        return (List) getValue(this, q[1]);
    }

    public final List<PoiRank> getPoiRanks$locallife_impl_release() {
        return (List) getValue(this, q[0]);
    }

    public final int getItemMargin$locallife_impl_release() {
        return getValue(this, q[2]).intValue();
    }

    public final int getMaxLines$locallife_impl_release() {
        return getValue(this, q[4]).intValue();
    }

    public final int getRowsMargin$locallife_impl_release() {
        return getValue(this, q[3]).intValue();
    }

    public final int getTagRowHeight$locallife_impl_release() {
        return getValue(this, q[5]).intValue();
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C1878330ys0.class, "poiRanks", "getPoiRanks$locallife_impl_release()Ljava/util/List;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C1878330ys0.class, "honorTags", "getHonorTags$locallife_impl_release()Ljava/util/List;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(C1878330ys0.class, "itemMargin", "getItemMargin$locallife_impl_release()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(C1878330ys0.class, "rowsMargin", "getRowsMargin$locallife_impl_release()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(C1878330ys0.class, "maxLines", "getMaxLines$locallife_impl_release()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(C1878330ys0.class, "tagRowHeight", "getTagRowHeight$locallife_impl_release()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        q = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ() {
        Rect rect = new Rect();
        getGlobalVisibleRect(rect);
        int childCount = this.a.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.a.getChildAt(i);
            Rect rect2 = new Rect();
            childAt.getGlobalVisibleRect(rect2);
            if (Rect.intersects(rect, rect2) && ((ArrayList) this.c).size() > i && !this.f3852m.contains(((ArrayList) this.c).get(i))) {
                Intrinsics.checkNotNull(childAt);
                LJ((C1878440ysB) ((ArrayList) this.c).get(i));
                this.f3852m.add(((ArrayList) this.c).get(i));
            }
        }
        int childCount2 = this.b.getChildCount();
        for (int i2 = 0; i2 < childCount2; i2++) {
            View childAt2 = this.b.getChildAt(i2);
            Rect rect3 = new Rect();
            childAt2.getGlobalVisibleRect(rect3);
            if (Rect.intersects(rect, rect3) && ((ArrayList) this.d).size() > i2 && !this.f3852m.contains(((ArrayList) this.d).get(i2))) {
                Intrinsics.checkNotNull(childAt2);
                LJ((C1878440ysB) ((ArrayList) this.d).get(i2));
                this.f3852m.add(((ArrayList) this.d).get(i2));
            }
        }
    }

    @Override // X.InterfaceC1871030ygE
    public void setClipsToBounds(boolean z) {
        C1872930yjI.LJIIJJI(this, z);
    }

    @Override // X.InterfaceC1871030ygE
    public void setEnableInterceptRequestLayoutFlag(boolean z) {
        C1872930yjI.LJIIL(this, z);
    }

    public final void setFontScale$locallife_impl_release(float f) {
        this.e = f;
    }

    @Override // X.InterfaceC1871030ygE
    public void setNodeData(StretchNode stretchNode) {
        C1872930yjI.LJIILIIL(this, stretchNode);
    }

    @Override // X.InterfaceC1871030ygE
    public void setShaderIDrawer(InterfaceC1872950yjK interfaceC1872950yjK) {
        C1872930yjI.LJIILJJIL(this, interfaceC1872950yjK);
    }

    @Override // X.InterfaceC1871030ygE
    public void setSlot(String str) {
        C1872930yjI.LJIILL(this, str);
    }

    @Override // X.InterfaceC1871030ygE
    public void setViewHolder(NodeViewHolder nodeViewHolder) {
        C1872930yjI.LJIILLIIL(this, nodeViewHolder);
    }

    public final void setOnTagClickListener(Function2<? super String, ? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.o = listener;
    }

    public final void setOnTagExposureListener(Function2<? super String, ? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.n = listener;
    }

    public final void setOnTagViewScrollListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.p = listener;
    }

    public final void setHonorTags$locallife_impl_release(List<PoiHonorTag> list) {
        setValue(this, q[1], list);
    }

    public final void setItemMargin$locallife_impl_release(int i) {
        setValue(this, q[2], Integer.valueOf(i));
    }

    public final void setMaxLines$locallife_impl_release(int i) {
        setValue(this, q[4], Integer.valueOf(i));
    }

    public final void setPoiRanks$locallife_impl_release(List<PoiRank> list) {
        setValue(this, q[0], list);
    }

    public final void setRowsMargin$locallife_impl_release(int i) {
        setValue(this, q[3], Integer.valueOf(i));
    }

    public final void setTagRowHeight$locallife_impl_release(int i) {
        setValue(this, q[5], Integer.valueOf(i));
    }

    public final int LIZJ(String str) {
        if (str == null || str.length() == 0) {
            return 0;
        }
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(WidgetUtils.LJI(11));
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return WidgetUtils.LJ((int) textPaint.measureText(str), context);
    }

    public final void LJ(C1878440ysB c1878440ysB) {
        Function2<? super String, ? super Integer, Unit> function2;
        if (c1878440ysB instanceof PoiRank) {
            Function2<? super String, ? super Integer, Unit> function22 = this.n;
            if (function22 != null) {
                function22.invoke("poi_ranks", Integer.valueOf(c1878440ysB.getTagIndex()));
                return;
            }
            return;
        }
        if (!(c1878440ysB instanceof PoiHonorTag) || (function2 = this.n) == null) {
            return;
        }
        function2.invoke("honor_tags", Integer.valueOf(c1878440ysB.getTagIndex()));
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.hos.p.v.tem1.w.PoiHeadTagsTempoView", "com_bytedance_locallife_host_poi_view_tempo_widget_PoiHeadTagsTempoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0ys4] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0ys5] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0ys6] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0ys7] */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0ys8] */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.0ys9] */
    public C1878330ys0(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setHorizontalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new FrameLayout.LayoutParams(-2, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, new FrameLayout.LayoutParams(-2, -2));
        this.a = linearLayout2;
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout3, new FrameLayout.LayoutParams(-2, -2));
        this.b = linearLayout3;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = 1.0f;
        linearLayout.addView(linearLayout2);
        linearLayout.addView(linearLayout3);
        linearLayout3.setVisibility(8);
        addView(linearLayout);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0ysA
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getViewTreeObserver(), this);
                this.a.LIZIZ();
            }
        });
        this.f = new ObservableProperty<List<? extends PoiRank>>() { // from class: X.0ys4
            {
                super(null);
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, List<? extends PoiRank> list, List<? extends PoiRank> list2) {
                Intrinsics.checkNotNullParameter(property, "property");
                this.a.l = true;
            }
        };
        this.g = new ObservableProperty<List<? extends PoiHonorTag>>() { // from class: X.0ys5
            {
                super(null);
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, List<? extends PoiHonorTag> list, List<? extends PoiHonorTag> list2) {
                Intrinsics.checkNotNullParameter(property, "property");
                this.a.l = true;
            }
        };
        final int i = 6;
        this.h = new ObservableProperty<Integer>(i) { // from class: X.0ys6
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                Intrinsics.checkNotNullParameter(property, "property");
                num2.intValue();
                num.intValue();
                this.l = true;
            }
        };
        this.i = new ObservableProperty<Integer>(i) { // from class: X.0ys7
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                Intrinsics.checkNotNullParameter(property, "property");
                num2.intValue();
                num.intValue();
                this.l = true;
            }
        };
        final int i2 = 2;
        this.j = new ObservableProperty<Integer>(i2) { // from class: X.0ys8
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                Intrinsics.checkNotNullParameter(property, "property");
                num2.intValue();
                num.intValue();
                this.l = true;
            }
        };
        final int i3 = 20;
        this.k = new ObservableProperty<Integer>(i3) { // from class: X.0ys9
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                Intrinsics.checkNotNullParameter(property, "property");
                num2.intValue();
                num.intValue();
                this.l = true;
            }
        };
        this.f3852m = new LinkedHashSet();
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x013a A[PHI: r7 r15 r16
      0x013a: PHI (r7v4 int) = (r7v3 int), (r7v13 int) binds: [B:74:0x0137, B:62:0x010e] A[DONT_GENERATE, DONT_INLINE]
      0x013a: PHI (r15v7 java.lang.String) = (r15v6 java.lang.String), (r15v12 java.lang.String) binds: [B:74:0x0137, B:62:0x010e] A[DONT_GENERATE, DONT_INLINE]
      0x013a: PHI (r16v6 int) = (r16v5 int), (r16v11 int) binds: [B:74:0x0137, B:62:0x010e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x013e A[PHI: r7 r14 r15 r16
      0x013e: PHI (r7v5 int) = (r7v4 int), (r7v12 int) binds: [B:77:0x013b, B:65:0x0118] A[DONT_GENERATE, DONT_INLINE]
      0x013e: PHI (r14v3 int) = (r14v2 int), (r14v6 int) binds: [B:77:0x013b, B:65:0x0118] A[DONT_GENERATE, DONT_INLINE]
      0x013e: PHI (r15v8 java.lang.String) = (r15v7 java.lang.String), (r15v11 java.lang.String) binds: [B:77:0x013b, B:65:0x0118] A[DONT_GENERATE, DONT_INLINE]
      0x013e: PHI (r16v7 int) = (r16v6 int), (r16v10 int) binds: [B:77:0x013b, B:65:0x0118] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v14, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v15, types: [T, java.util.ArrayList] */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r22, int r23) {
        /*
            Method dump skipped, instructions count: 913
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1878330ys0.onMeasure(int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(ViewGroup viewGroup, C1878440ysB c1878440ysB, int i) {
        C040F c040f;
        int iIntValue;
        String strLIZIZ;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        LinearLayout.LayoutParams layoutParams;
        String strLIZLLL;
        int iIntValue5;
        String strLIZ;
        String strLIZIZ2;
        int iIntValue6;
        String strLIZJ;
        String strLIZLLL2;
        int iIntValue7;
        String strLIZ2;
        int iIntValue8;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        String strLJIIJJI;
        int iIntValue9;
        int iIntValue10;
        Integer numLIZLLL;
        Integer numLJFF;
        String strLJIIJJI2;
        String strLJIIJJI3;
        String strLJIIIZ;
        C040F c040f2;
        String strLJIIIIZZ;
        int iIntValue11;
        int iIntValue12;
        String strLJIIJJI4;
        String strLJ;
        int iIntValue13;
        int iIntValue14;
        Integer numLIZLLL2;
        Integer numLJFF2;
        String strLJIIJJI5;
        Integer numLIZIZ;
        Integer numLIZ;
        Integer numLIZJ;
        String strLJIIIZ2;
        if (c1878440ysB instanceof PoiRank) {
            PoiRank poiRank = (PoiRank) c1878440ysB;
            Integer rankType = poiRank.getRankType();
            int iIntValue15 = 20;
            String str = "#a66237";
            if (rankType != null && rankType.intValue() == 1) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C1878320yrz c1878320yrz = new C1878320yrz(this.e, context);
                C1878340ys1 rankStyle = poiRank.getRankStyle();
                if (rankStyle != null && (strLJIIIZ2 = rankStyle.LJIIIZ()) != null) {
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setColor(WidgetUtils.LIZJ(strLJIIIZ2));
                    Intrinsics.checkNotNullExpressionValue(c1878320yrz.getContext(), "getContext(...)");
                    gradientDrawable.setCornerRadius(WidgetUtils.LIZIZ(4, r0));
                    c1878320yrz.setBackground(gradientDrawable);
                }
                C1878340ys1 rankStyle2 = poiRank.getRankStyle();
                if (rankStyle2 == null || (strLJIIIIZZ = rankStyle2.LJIIIIZZ()) == null) {
                    strLJIIIIZZ = "https://lf3-static.bytednsdoc.com/obj/eden-cn/nulojubfbvs/rank_icon_light.png";
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strLJIIIIZZ);
                ScaleType scaleType = ScaleType.FIT_XY;
                lightenImageRequestBuilderLoad.actualImageScaleType(scaleType);
                lightenImageRequestBuilderLoad.with(c1878320yrz.a.getContext());
                lightenImageRequestBuilderLoad.into(c1878320yrz.a);
                lightenImageRequestBuilderLoad.display();
                Context context2 = c1878320yrz.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                C1878340ys1 rankStyle3 = poiRank.getRankStyle();
                if (rankStyle3 != null && (numLIZJ = rankStyle3.LIZJ()) != null) {
                    iIntValue11 = numLIZJ.intValue();
                } else {
                    iIntValue11 = 20;
                }
                int iLIZIZ = WidgetUtils.LIZIZ(iIntValue11, context2);
                Context context3 = c1878320yrz.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                C1878340ys1 rankStyle4 = poiRank.getRankStyle();
                if (rankStyle4 != null && (numLIZ = rankStyle4.LIZ()) != null) {
                    iIntValue15 = numLIZ.intValue();
                }
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iLIZIZ, WidgetUtils.LIZIZ(iIntValue15, context3));
                Context context4 = c1878320yrz.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                C1878340ys1 rankStyle5 = poiRank.getRankStyle();
                if (rankStyle5 != null && (numLIZIZ = rankStyle5.LIZIZ()) != null) {
                    iIntValue12 = numLIZIZ.intValue();
                } else {
                    iIntValue12 = 5;
                }
                layoutParams2.setMargins(0, 0, WidgetUtils.LIZIZ(iIntValue12, context4), 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1878320yrz.a, layoutParams2);
                View view = c1878320yrz.b;
                if (view instanceof TempoTextViewV2) {
                    ((TempoTextViewV2) view).setText(poiRank.getRankDesc());
                    ((TempoTextViewV2) c1878320yrz.b).setFontSize(11.0f);
                    ((TempoTextViewV2) c1878320yrz.b).setFontWeight("500");
                    TempoTextViewV2 tempoTextViewV2 = (TempoTextViewV2) c1878320yrz.b;
                    C1878340ys1 rankStyle6 = poiRank.getRankStyle();
                    if (rankStyle6 != null && (strLJIIJJI5 = rankStyle6.LJIIJJI()) != null) {
                        str = strLJIIJJI5;
                    }
                    tempoTextViewV2.setTextColor(WidgetUtils.LIZJ(str));
                } else if (view instanceof TextView) {
                    ((TextView) view).setText(poiRank.getRankDesc());
                    ((TextView) c1878320yrz.b).setTextSize(0, WidgetUtils.LJI(11.0f));
                    if (Build.VERSION.SDK_INT >= 28) {
                        ((TextView) c1878320yrz.b).getPaint().setTypeface(Typeface.create(((TextView) c1878320yrz.b).getPaint().getTypeface(), LivePhotoEditExperiments.DEFAULT, false));
                    }
                    TextView textView = (TextView) c1878320yrz.b;
                    C1878340ys1 rankStyle7 = poiRank.getRankStyle();
                    if (rankStyle7 != null && (strLJIIJJI4 = rankStyle7.LJIIJJI()) != null) {
                        str = strLJIIJJI4;
                    }
                    textView.setTextColor(WidgetUtils.LIZJ(str));
                }
                C1878340ys1 rankStyle8 = poiRank.getRankStyle();
                if (rankStyle8 == null || (strLJ = rankStyle8.LJ()) == null) {
                    strLJ = "https://lf3-static.bytednsdoc.com/obj/eden-cn/6991eh7vbozuhoz/icon_rank_next.png";
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(strLJ);
                lightenImageRequestBuilderLoad2.actualImageScaleType(scaleType);
                lightenImageRequestBuilderLoad2.with(c1878320yrz.c.getContext());
                lightenImageRequestBuilderLoad2.into(c1878320yrz.c);
                lightenImageRequestBuilderLoad2.display();
                Context context5 = c1878320yrz.getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                C1878340ys1 rankStyle9 = poiRank.getRankStyle();
                if (rankStyle9 != null && (numLJFF2 = rankStyle9.LJFF()) != null) {
                    iIntValue13 = numLJFF2.intValue();
                } else {
                    iIntValue13 = 10;
                }
                int iLIZIZ2 = WidgetUtils.LIZIZ(iIntValue13, context5);
                Context context6 = c1878320yrz.getContext();
                Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                C1878340ys1 rankStyle10 = poiRank.getRankStyle();
                if (rankStyle10 != null && (numLIZLLL2 = rankStyle10.LIZLLL()) != null) {
                    iIntValue14 = numLIZLLL2.intValue();
                } else {
                    iIntValue14 = 10;
                }
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(iLIZIZ2, WidgetUtils.LIZIZ(iIntValue14, context6));
                Context context7 = c1878320yrz.getContext();
                Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                layoutParams3.setMargins(0, 0, WidgetUtils.LIZIZ(2, context7), 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1878320yrz.c, layoutParams3);
                c040f2 = c1878320yrz;
            } else {
                Context context8 = getContext();
                Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
                C1878310yry c1878310yry = new C1878310yry(this.e, context8);
                C1878340ys1 rankStyle11 = poiRank.getRankStyle();
                if (rankStyle11 != null && (strLJIIIZ = rankStyle11.LJIIIZ()) != null) {
                    GradientDrawable gradientDrawable2 = new GradientDrawable();
                    gradientDrawable2.setColor(WidgetUtils.LIZJ(strLJIIIZ));
                    Intrinsics.checkNotNullExpressionValue(c1878310yry.getContext(), "getContext(...)");
                    gradientDrawable2.setCornerRadius(WidgetUtils.LIZIZ(4, r0));
                    c1878310yry.setBackground(gradientDrawable2);
                }
                C1878340ys1 rankStyle12 = poiRank.getRankStyle();
                if (rankStyle12 != null && rankStyle12.LJIIIIZZ() != null && rankStyle12.LJI() != null && rankStyle12.LJII() != null) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load((Object) rankStyle12.LJIIIIZZ());
                    lightenImageRequestBuilderLoad3.actualImageScaleType(ScaleType.FIT_XY);
                    lightenImageRequestBuilderLoad3.with(c1878310yry.a.getContext());
                    lightenImageRequestBuilderLoad3.into(c1878310yry.a);
                    lightenImageRequestBuilderLoad3.display();
                    Context context9 = c1878310yry.getContext();
                    Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
                    Integer numLJII = rankStyle12.LJII();
                    Intrinsics.checkNotNull(numLJII);
                    int iIntValue16 = numLJII.intValue() * 20;
                    Integer numLJI = rankStyle12.LJI();
                    Intrinsics.checkNotNull(numLJI);
                    int iLIZIZ3 = WidgetUtils.LIZIZ(iIntValue16 / numLJI.intValue(), context9);
                    Context context10 = c1878310yry.getContext();
                    Intrinsics.checkNotNullExpressionValue(context10, "getContext(...)");
                    Integer numLIZ2 = rankStyle12.LIZ();
                    if (numLIZ2 != null) {
                        iIntValue15 = numLIZ2.intValue();
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1878310yry.a, new LinearLayout.LayoutParams(iLIZIZ3, WidgetUtils.LIZIZ(iIntValue15, context10)));
                }
                View view2 = c1878310yry.b;
                if (view2 instanceof TempoTextViewV2) {
                    ((TempoTextViewV2) view2).setText(poiRank.getRankDesc());
                    ((TempoTextViewV2) c1878310yry.b).setFontSize(11.0f);
                    ((TempoTextViewV2) c1878310yry.b).setFontWeight("500");
                    TempoTextViewV2 tempoTextViewV22 = (TempoTextViewV2) c1878310yry.b;
                    C1878340ys1 rankStyle13 = poiRank.getRankStyle();
                    if (rankStyle13 == null || (strLJIIJJI3 = rankStyle13.LJIIJJI()) == null) {
                        strLJIIJJI3 = "#a66237";
                    }
                    tempoTextViewV22.setTextColor(WidgetUtils.LIZJ(strLJIIJJI3));
                } else if (view2 instanceof TextView) {
                    ((TextView) view2).setText(poiRank.getRankDesc());
                    ((TextView) c1878310yry.b).setTextSize(0, WidgetUtils.LJI(11.0f));
                    if (Build.VERSION.SDK_INT >= 28) {
                        ((TextView) c1878310yry.b).getPaint().setTypeface(Typeface.create(((TextView) c1878310yry.b).getPaint().getTypeface(), LivePhotoEditExperiments.DEFAULT, false));
                    }
                    TextView textView2 = (TextView) c1878310yry.b;
                    C1878340ys1 rankStyle14 = poiRank.getRankStyle();
                    if (rankStyle14 == null || (strLJIIJJI = rankStyle14.LJIIJJI()) == null) {
                        strLJIIJJI = "#a66237";
                    }
                    textView2.setTextColor(WidgetUtils.LIZJ(strLJIIJJI));
                }
                Drawable drawable = ContextCompat.getDrawable(c1878310yry.getContext(), R.drawable.__res_0x7f084d1f);
                if (drawable != null) {
                    DrawableCompat.wrap(drawable);
                    C1878340ys1 rankStyle15 = poiRank.getRankStyle();
                    if (rankStyle15 != null && (strLJIIJJI2 = rankStyle15.LJIIJJI()) != null) {
                        str = strLJIIJJI2;
                    }
                    DrawableCompat.setTint(drawable, WidgetUtils.LIZJ(str));
                    c1878310yry.c.setBackground(drawable);
                }
                Context context11 = c1878310yry.getContext();
                Intrinsics.checkNotNullExpressionValue(context11, "getContext(...)");
                C1878340ys1 rankStyle16 = poiRank.getRankStyle();
                if (rankStyle16 != null && (numLJFF = rankStyle16.LJFF()) != null) {
                    iIntValue9 = numLJFF.intValue();
                } else {
                    iIntValue9 = 10;
                }
                int iLIZIZ4 = WidgetUtils.LIZIZ(iIntValue9, context11);
                Context context12 = c1878310yry.getContext();
                Intrinsics.checkNotNullExpressionValue(context12, "getContext(...)");
                C1878340ys1 rankStyle17 = poiRank.getRankStyle();
                if (rankStyle17 != null && (numLIZLLL = rankStyle17.LIZLLL()) != null) {
                    iIntValue10 = numLIZLLL.intValue();
                } else {
                    iIntValue10 = 10;
                }
                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(iLIZIZ4, WidgetUtils.LIZIZ(iIntValue10, context12));
                Context context13 = c1878310yry.getContext();
                Intrinsics.checkNotNullExpressionValue(context13, "getContext(...)");
                layoutParams4.setMargins(0, 0, WidgetUtils.LIZIZ(2, context13), 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1878310yry.c, layoutParams4);
                c040f2 = c1878310yry;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c040f2, new ACListenerS17S0200000_3(this, c1878440ysB, 54));
            c040f = c040f2;
        } else if (c1878440ysB instanceof PoiHonorTag) {
            Context context14 = getContext();
            Intrinsics.checkNotNullExpressionValue(context14, "getContext(...)");
            C040F c040f3 = new C040F(context14);
            PoiHonorTag tag = (PoiHonorTag) c1878440ysB;
            Intrinsics.checkNotNullParameter(tag, "tag");
            List<String> backgroundColor = tag.getBackgroundColor();
            if (backgroundColor != null) {
                if (backgroundColor.size() == 1) {
                    GradientDrawable gradientDrawable3 = new GradientDrawable();
                    gradientDrawable3.setColor(WidgetUtils.LIZJ(backgroundColor.get(0)));
                    Intrinsics.checkNotNullExpressionValue(c040f3.getContext(), "getContext(...)");
                    gradientDrawable3.setCornerRadius(WidgetUtils.LIZIZ(4, r1));
                    c040f3.setBackground(gradientDrawable3);
                } else {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(backgroundColor, 10));
                    Iterator<T> it = backgroundColor.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Integer.valueOf(WidgetUtils.LIZJ((String) it.next())));
                    }
                    GradientDrawable gradientDrawable4 = new GradientDrawable(GradientDrawable.Orientation.TL_BR, CollectionsKt___CollectionsKt.toIntArray(arrayList));
                    Intrinsics.checkNotNullExpressionValue(c040f3.getContext(), "getContext(...)");
                    gradientDrawable4.setCornerRadius(WidgetUtils.LIZIZ(4, r1));
                    c040f3.setBackground(gradientDrawable4);
                }
            }
            c040f3.b.setText(tag.getContent());
            c040f3.b.setVisibility(0);
            c040f3.b.setTextSize(0, WidgetUtils.LJI(11.0f));
            if (Build.VERSION.SDK_INT >= 28) {
                c040f3.b.getPaint().setTypeface(Typeface.create(c040f3.b.getPaint().getTypeface(), LivePhotoEditExperiments.DEFAULT, false));
            }
            List<String> contentColor = tag.getContentColor();
            if (contentColor != null) {
                iIntValue = 1;
                if (contentColor.size() == 1) {
                    c040f3.b.setTextColor(WidgetUtils.LIZJ(contentColor.get(0)));
                } else {
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(contentColor, 10));
                    Iterator<T> it2 = contentColor.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(Integer.valueOf(WidgetUtils.LIZJ((String) it2.next())));
                    }
                    int[] intArray = CollectionsKt___CollectionsKt.toIntArray(arrayList2);
                    float fMeasureText = c040f3.b.getPaint().measureText(tag.getContent());
                    Context context15 = c040f3.getContext();
                    Intrinsics.checkNotNullExpressionValue(context15, "getContext(...)");
                    c040f3.b.getPaint().setShader(new LinearGradient(0.0f, 0.0f, fMeasureText, WidgetUtils.LIZ(20.0f, context15), intArray, (float[]) null, Shader.TileMode.CLAMP));
                }
            } else {
                iIntValue = 1;
            }
            String imageUrl = tag.getImageUrl();
            int iIntValue17 = -2;
            if (imageUrl != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad4 = Lighten.load(imageUrl);
                lightenImageRequestBuilderLoad4.actualImageScaleType(ScaleType.FIT_XY);
                lightenImageRequestBuilderLoad4.with(c040f3.a.getContext());
                lightenImageRequestBuilderLoad4.into(c040f3.a);
                lightenImageRequestBuilderLoad4.display();
                c040f3.a.setVisibility(0);
                Integer type = tag.getType();
                if (type != null && type.intValue() == 3) {
                    Context context16 = c040f3.getContext();
                    Intrinsics.checkNotNullExpressionValue(context16, "getContext(...)");
                    C1878350ys2 iconInfo = tag.getIconInfo();
                    if (iconInfo != null) {
                        strLIZLLL2 = iconInfo.LIZLLL();
                    } else {
                        strLIZLLL2 = null;
                    }
                    Integer numLIZLLL3 = WidgetUtils.LIZLLL(strLIZLLL2);
                    if (numLIZLLL3 != null) {
                        iIntValue7 = numLIZLLL3.intValue();
                    } else {
                        iIntValue7 = 60;
                    }
                    int iLIZIZ5 = WidgetUtils.LIZIZ(iIntValue7, context16);
                    Context context17 = c040f3.getContext();
                    Intrinsics.checkNotNullExpressionValue(context17, "getContext(...)");
                    C1878350ys2 iconInfo2 = tag.getIconInfo();
                    if (iconInfo2 != null) {
                        strLIZ2 = iconInfo2.LIZ();
                    } else {
                        strLIZ2 = null;
                    }
                    Integer numLIZLLL4 = WidgetUtils.LIZLLL(strLIZ2);
                    if (numLIZLLL4 != null) {
                        iIntValue8 = numLIZLLL4.intValue();
                    } else {
                        iIntValue8 = 14;
                    }
                    layoutParams = new LinearLayout.LayoutParams(iLIZIZ5, WidgetUtils.LIZIZ(iIntValue8, context17));
                } else {
                    Context context18 = c040f3.getContext();
                    Intrinsics.checkNotNullExpressionValue(context18, "getContext(...)");
                    C1878350ys2 iconInfo3 = tag.getIconInfo();
                    if (iconInfo3 != null) {
                        strLIZLLL = iconInfo3.LIZLLL();
                    } else {
                        strLIZLLL = null;
                    }
                    Integer numLIZLLL5 = WidgetUtils.LIZLLL(strLIZLLL);
                    int iIntValue18 = 16;
                    if (numLIZLLL5 != null) {
                        iIntValue5 = numLIZLLL5.intValue();
                    } else {
                        iIntValue5 = 16;
                    }
                    int iLIZIZ6 = WidgetUtils.LIZIZ(iIntValue5, context18);
                    Context context19 = c040f3.getContext();
                    Intrinsics.checkNotNullExpressionValue(context19, "getContext(...)");
                    C1878350ys2 iconInfo4 = tag.getIconInfo();
                    if (iconInfo4 != null) {
                        strLIZ = iconInfo4.LIZ();
                    } else {
                        strLIZ = null;
                    }
                    Integer numLIZLLL6 = WidgetUtils.LIZLLL(strLIZ);
                    if (numLIZLLL6 != null) {
                        iIntValue18 = numLIZLLL6.intValue();
                    }
                    layoutParams = new LinearLayout.LayoutParams(iLIZIZ6, WidgetUtils.LIZIZ(iIntValue18, context19));
                }
                Integer type2 = tag.getType();
                if (type2 == null || type2.intValue() != 3) {
                    Context context20 = c040f3.getContext();
                    Intrinsics.checkNotNullExpressionValue(context20, "getContext(...)");
                    C1878350ys2 iconInfo5 = tag.getIconInfo();
                    if (iconInfo5 != null) {
                        strLIZIZ2 = iconInfo5.LIZIZ();
                    } else {
                        strLIZIZ2 = null;
                    }
                    Integer numLIZLLL7 = WidgetUtils.LIZLLL(strLIZIZ2);
                    if (numLIZLLL7 != null) {
                        iIntValue6 = numLIZLLL7.intValue();
                    } else {
                        iIntValue6 = -2;
                    }
                    int iLIZIZ7 = WidgetUtils.LIZIZ(iIntValue6, context20);
                    Context context21 = c040f3.getContext();
                    Intrinsics.checkNotNullExpressionValue(context21, "getContext(...)");
                    C1878350ys2 iconInfo6 = tag.getIconInfo();
                    if (iconInfo6 != null) {
                        strLIZJ = iconInfo6.LIZJ();
                    } else {
                        strLIZJ = null;
                    }
                    Integer numLIZLLL8 = WidgetUtils.LIZLLL(strLIZJ);
                    if (numLIZLLL8 != null) {
                        iIntValue = numLIZLLL8.intValue();
                    }
                    layoutParams.setMargins(iLIZIZ7, 0, WidgetUtils.LIZIZ(iIntValue, context21), 0);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c040f3.a, layoutParams);
            }
            C1878360ys3 suffixImage = tag.getSuffixImage();
            if (suffixImage != null && (strLIZIZ = suffixImage.LIZIZ()) != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad5 = Lighten.load(strLIZIZ);
                lightenImageRequestBuilderLoad5.actualImageScaleType(ScaleType.FIT_XY);
                lightenImageRequestBuilderLoad5.with(c040f3.c.getContext());
                lightenImageRequestBuilderLoad5.into(c040f3.c);
                lightenImageRequestBuilderLoad5.display();
                c040f3.c.setVisibility(0);
                Context context22 = c040f3.getContext();
                Intrinsics.checkNotNullExpressionValue(context22, "getContext(...)");
                Integer numLJ = tag.getSuffixImage().LJ();
                if (numLJ != null) {
                    iIntValue2 = numLJ.intValue();
                } else {
                    iIntValue2 = 10;
                }
                int iLIZIZ8 = WidgetUtils.LIZIZ(iIntValue2, context22);
                Context context23 = c040f3.getContext();
                Intrinsics.checkNotNullExpressionValue(context23, "getContext(...)");
                Integer numLIZ3 = tag.getSuffixImage().LIZ();
                if (numLIZ3 != null) {
                    iIntValue3 = numLIZ3.intValue();
                } else {
                    iIntValue3 = 10;
                }
                LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(iLIZIZ8, WidgetUtils.LIZIZ(iIntValue3, context23));
                Context context24 = c040f3.getContext();
                Intrinsics.checkNotNullExpressionValue(context24, "getContext(...)");
                Integer numLIZJ2 = tag.getSuffixImage().LIZJ();
                if (numLIZJ2 != null) {
                    iIntValue4 = numLIZJ2.intValue();
                } else {
                    iIntValue4 = 0;
                }
                int iLIZIZ9 = WidgetUtils.LIZIZ(iIntValue4, context24);
                Context context25 = c040f3.getContext();
                Intrinsics.checkNotNullExpressionValue(context25, "getContext(...)");
                Integer numLIZLLL9 = tag.getSuffixImage().LIZLLL();
                if (numLIZLLL9 != null) {
                    iIntValue17 = numLIZLLL9.intValue();
                }
                layoutParams5.setMargins(iLIZIZ9, 0, WidgetUtils.LIZIZ(iIntValue17, context25), 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c040f3.c, layoutParams5);
            }
            Integer type3 = tag.getType();
            if (type3 != null && type3.intValue() == 3) {
                c040f3.b.setVisibility(8);
                c040f3.a.setVisibility(0);
                c040f3.c.setVisibility(8);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c040f3, new ACListenerS17S0200000_3(this, c1878440ysB, 55));
            c040f = c040f3;
        } else {
            c040f = null;
            viewGroup.addView(c040f);
        }
        if (i != 0) {
            ViewGroup.LayoutParams layoutParams6 = c040f.getLayoutParams();
            if (layoutParams6 instanceof LinearLayout.LayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams6;
                if (marginLayoutParams != null) {
                    Context context26 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context26, "getContext(...)");
                    marginLayoutParams.setMargins(WidgetUtils.LIZIZ(getItemMargin$locallife_impl_release(), context26), 0, 0, 0);
                }
            } else {
                marginLayoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c040f, marginLayoutParams);
        }
        viewGroup.addView(c040f);
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        LIZIZ();
        Function0<Unit> function0 = this.p;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static void LIZ(List list, int i, int i2, int i3, List list2, List list3, C02IR c02ir) {
        ArrayList arrayList = (ArrayList) list;
        if (i3 == arrayList.size()) {
            Iterator it = list2.iterator();
            int width = 0;
            int width2 = 0;
            while (it.hasNext()) {
                width2 += ((C1878440ysB) it.next()).getWidth();
            }
            int size = i + width2 + (((ArrayList) list2).size() * 6);
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                width += ((C1878440ysB) it2.next()).getWidth();
            }
            c02ir.invoke(Integer.valueOf(Math.abs(size - ((i2 + width) + (((ArrayList) list3).size() * 6)))), list2, list3);
            return;
        }
        ArrayList arrayList2 = (ArrayList) list2;
        arrayList2.add(arrayList.get(i3));
        int i4 = i3 + 1;
        LIZ(list, i, i2, i4, list2, list3, c02ir);
        arrayList2.remove(arrayList2.size() - 1);
        ArrayList arrayList3 = (ArrayList) list3;
        arrayList3.add(arrayList.get(i3));
        LIZ(list, i, i2, i4, list2, list3, c02ir);
        arrayList3.remove(arrayList3.size() - 1);
    }
}
