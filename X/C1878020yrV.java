package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.SpannableString;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.tempo2.node.StretchNode;
import com.bytedance.locallife.tempo2.view.DrawDecorator;
import com.bytedance.locallife.tempo2.view.holder.NodeViewHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0yrV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1878020yrV extends AppCompatTextView implements InterfaceC1871030ygE {
    public static final /* synthetic */ KProperty<Object>[] q;
    public boolean a;
    public final C1878170yrk b;
    public final C1878120yrf c;
    public final C1878130yrg d;
    public final C1878180yrl e;
    public final C1878260yrt f;
    public final C1878060yrZ g;
    public final C1878190yrm h;
    public final C1878070yra i;
    public final C1878210yro j;
    public final C1878160yrj k;
    public final C1878040yrX l;

    /* renamed from: m, reason: collision with root package name */
    public int[] f3849m;
    public final C1878050yrY n;
    public final Paint o;
    public float p;

    public final float getFontScale$locallife_impl_release() {
        return this.p;
    }

    public final int[] getFontSizeList$locallife_impl_release() {
        return this.f3849m;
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

    public final Integer getFirstLineFontSize$locallife_impl_release() {
        return getValue(this, q[9]);
    }

    public final String getNameFontColor$locallife_impl_release() {
        return getValue(this, q[2]);
    }

    public final Integer getNameFontSize$locallife_impl_release() {
        return getValue(this, q[0]);
    }

    public final Integer getNameFontWeight$locallife_impl_release() {
        return getValue(this, q[3]);
    }

    public final String getPoiName$locallife_impl_release() {
        return getValue(this, q[1]);
    }

    public final String getTypeBgColor$locallife_impl_release() {
        return getValue(this, q[8]);
    }

    public final String getTypeFontColor$locallife_impl_release() {
        return getValue(this, q[6]);
    }

    public final SpannableString getTypeString$locallife_impl_release() {
        return getValue(this, q[4]);
    }

    public final int getCalcuLines$locallife_impl_release() {
        return getValue(this, q[10]).intValue();
    }

    public final int getNameMaxLines$locallife_impl_release() {
        return getValue(this, q[11]).intValue();
    }

    public final int getTypeFontSize$locallife_impl_release() {
        return getValue(this, q[5]).intValue();
    }

    public final int getTypeFontWeight$locallife_impl_release() {
        return getValue(this, q[7]).intValue();
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C1878020yrV.class, "nameFontSize", "getNameFontSize$locallife_impl_release()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C1878020yrV.class, "poiName", "getPoiName$locallife_impl_release()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(C1878020yrV.class, "nameFontColor", "getNameFontColor$locallife_impl_release()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(C1878020yrV.class, "nameFontWeight", "getNameFontWeight$locallife_impl_release()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(C1878020yrV.class, "typeString", "getTypeString$locallife_impl_release()Landroid/text/SpannableString;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(C1878020yrV.class, "typeFontSize", "getTypeFontSize$locallife_impl_release()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        MutablePropertyReference1Impl mutablePropertyReference1Impl7 = new MutablePropertyReference1Impl(C1878020yrV.class, "typeFontColor", "getTypeFontColor$locallife_impl_release()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl7);
        MutablePropertyReference1Impl mutablePropertyReference1Impl8 = new MutablePropertyReference1Impl(C1878020yrV.class, "typeFontWeight", "getTypeFontWeight$locallife_impl_release()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl8);
        MutablePropertyReference1Impl mutablePropertyReference1Impl9 = new MutablePropertyReference1Impl(C1878020yrV.class, "typeBgColor", "getTypeBgColor$locallife_impl_release()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl9);
        MutablePropertyReference1Impl mutablePropertyReference1Impl10 = new MutablePropertyReference1Impl(C1878020yrV.class, "firstLineFontSize", "getFirstLineFontSize$locallife_impl_release()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl10);
        MutablePropertyReference1Impl mutablePropertyReference1Impl11 = new MutablePropertyReference1Impl(C1878020yrV.class, "calcuLines", "getCalcuLines$locallife_impl_release()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl11);
        MutablePropertyReference1Impl mutablePropertyReference1Impl12 = new MutablePropertyReference1Impl(C1878020yrV.class, "nameMaxLines", "getNameMaxLines$locallife_impl_release()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl12);
        q = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6, mutablePropertyReference1Impl7, mutablePropertyReference1Impl8, mutablePropertyReference1Impl9, mutablePropertyReference1Impl10, mutablePropertyReference1Impl11, mutablePropertyReference1Impl12};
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
        this.p = f;
    }

    public final void setFontSizeList$locallife_impl_release(int[] iArr) {
        this.f3849m = iArr;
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

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
    }

    public final void setCalcuLines$locallife_impl_release(int i) {
        setValue(this, q[10], Integer.valueOf(i));
    }

    public final void setFirstLineFontSize$locallife_impl_release(Integer num) {
        setValue(this, q[9], num);
    }

    public final void setNameFontColor$locallife_impl_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        setValue(this, q[2], str);
    }

    public final void setNameFontSize$locallife_impl_release(Integer num) {
        setValue(this, q[0], num);
    }

    public final void setNameFontWeight$locallife_impl_release(Integer num) {
        setValue(this, q[3], num);
    }

    public final void setNameMaxLines$locallife_impl_release(int i) {
        setValue(this, q[11], Integer.valueOf(i));
    }

    public final void setPoiName$locallife_impl_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        setValue(this, q[1], str);
    }

    public final void setTypeFontColor$locallife_impl_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        setValue(this, q[6], str);
    }

    public final void setTypeFontSize$locallife_impl_release(int i) {
        setValue(this, q[5], Integer.valueOf(i));
    }

    public final void setTypeFontWeight$locallife_impl_release(int i) {
        setValue(this, q[7], Integer.valueOf(i));
    }

    public final void setTypeString$locallife_impl_release(SpannableString spannableString) {
        setValue(this, q[4], spannableString);
    }

    public final void setTypeBgColor$locallife_impl_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        setValue(this, q[8], str);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.hos.p.v.tem1.w.PoiNameTempoView", "com_bytedance_locallife_host_poi_view_tempo_widget_PoiNameTempoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0yrk] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0yra] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0yro] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0yrj] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0yrX] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0yrY] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0yrf] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0yrg] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0yrl] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0yrt] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0yrZ] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0yrm] */
    public C1878020yrV(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new ObservableProperty<Integer>() { // from class: X.0yrk
            {
                super(null);
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                Intrinsics.checkNotNullParameter(property, "property");
                this.a.a = true;
            }
        };
        this.c = new ObservableProperty<String>() { // from class: X.0yrf
            {
                super("");
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, String str, String str2) {
                Intrinsics.checkNotNullParameter(property, "property");
                this.a.a = true;
            }
        };
        this.d = new ObservableProperty<String>() { // from class: X.0yrg
            {
                super("#161823");
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, String str, String str2) {
                Intrinsics.checkNotNullParameter(property, "property");
                this.a.a = true;
            }
        };
        final int i = 600;
        this.e = new ObservableProperty<Integer>(i) { // from class: X.0yrl
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                Intrinsics.checkNotNullParameter(property, "property");
                this.a = true;
            }
        };
        this.f = new ObservableProperty<SpannableString>() { // from class: X.0yrt
            {
                super(null);
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, SpannableString spannableString, SpannableString spannableString2) {
                Intrinsics.checkNotNullParameter(property, "property");
                this.a.a = true;
            }
        };
        final int i2 = 10;
        this.g = new ObservableProperty<Integer>(i2) { // from class: X.0yrZ
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                Intrinsics.checkNotNullParameter(property, "property");
                num2.intValue();
                num.intValue();
                this.a = true;
            }
        };
        this.h = new ObservableProperty<String>() { // from class: X.0yrm
            {
                super("#161823c0");
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, String str, String str2) {
                Intrinsics.checkNotNullParameter(property, "property");
                this.a.a = true;
            }
        };
        final int i3 = 400;
        this.i = new ObservableProperty<Integer>(i3) { // from class: X.0yra
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                Intrinsics.checkNotNullParameter(property, "property");
                num2.intValue();
                num.intValue();
                this.a = true;
            }
        };
        this.j = new ObservableProperty<String>() { // from class: X.0yro
            {
                super("#1618230c");
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, String str, String str2) {
                Intrinsics.checkNotNullParameter(property, "property");
                this.a.a = true;
            }
        };
        this.k = new ObservableProperty<Integer>() { // from class: X.0yrj
            {
                super(null);
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                Intrinsics.checkNotNullParameter(property, "property");
                this.a.a = true;
            }
        };
        final int i4 = 1;
        this.l = new ObservableProperty<Integer>(i4) { // from class: X.0yrX
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                Intrinsics.checkNotNullParameter(property, "property");
                num2.intValue();
                num.intValue();
                this.a = true;
            }
        };
        this.n = new ObservableProperty<Integer>(i4) { // from class: X.0yrY
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                Intrinsics.checkNotNullParameter(property, "property");
                num2.intValue();
                num.intValue();
                this.a = true;
            }
        };
        Paint paint = new Paint(1);
        this.o = paint;
        this.p = 1.0f;
        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        paint.setTextAlign(Paint.Align.CENTER);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0277  */
    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r28, int r29) {
        /*
            Method dump skipped, instructions count: 638
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1878020yrV.onMeasure(int, int):void");
    }
}
