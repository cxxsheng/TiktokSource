package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.SpannableString;
import android.view.MotionEvent;
import androidx.core.view.ViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.tempo2.view.text.TempoTextViewV2;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0yrW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1878030yrW extends TempoTextViewV2 implements InterfaceC1871030ygE {
    public static final /* synthetic */ KProperty<Object>[] z;
    public boolean k;
    public final C1878240yrr l;

    /* renamed from: m, reason: collision with root package name */
    public final C1878140yrh f3850m;
    public final C1878150yri n;
    public final C1878250yrs o;
    public final C1878270yru p;
    public final C1878100yrd q;
    public final C1878200yrn r;
    public final C1878110yre s;

    /* renamed from: t, reason: collision with root package name */
    public final C1878220yrp f3851t;
    public final C1878230yrq u;
    public final C1878080yrb v;
    public int[] w;
    public final C1878090yrc x;
    public final Paint y;

    public final int[] getFontSizeList$locallife_impl_release() {
        return this.w;
    }

    public final Integer getFirstLineFontSize$locallife_impl_release() {
        return getValue(this, z[9]);
    }

    public final String getNameFontColor$locallife_impl_release() {
        return getValue(this, z[2]);
    }

    public final Integer getNameFontSize$locallife_impl_release() {
        return getValue(this, z[0]);
    }

    public final Integer getNameFontWeight$locallife_impl_release() {
        return getValue(this, z[3]);
    }

    public final String getPoiName$locallife_impl_release() {
        return getValue(this, z[1]);
    }

    public final String getTypeBgColor$locallife_impl_release() {
        return getValue(this, z[8]);
    }

    public final String getTypeFontColor$locallife_impl_release() {
        return getValue(this, z[6]);
    }

    public final SpannableString getTypeString$locallife_impl_release() {
        return getValue(this, z[4]);
    }

    public final int getCalcuLines$locallife_impl_release() {
        return getValue(this, z[10]).intValue();
    }

    public final int getNameMaxLines$locallife_impl_release() {
        return getValue(this, z[11]).intValue();
    }

    public final int getTypeFontSize$locallife_impl_release() {
        return getValue(this, z[5]).intValue();
    }

    public final int getTypeFontWeight$locallife_impl_release() {
        return getValue(this, z[7]).intValue();
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C1878030yrW.class, "nameFontSize", "getNameFontSize$locallife_impl_release()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C1878030yrW.class, "poiName", "getPoiName$locallife_impl_release()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(C1878030yrW.class, "nameFontColor", "getNameFontColor$locallife_impl_release()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(C1878030yrW.class, "nameFontWeight", "getNameFontWeight$locallife_impl_release()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(C1878030yrW.class, "typeString", "getTypeString$locallife_impl_release()Landroid/text/SpannableString;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(C1878030yrW.class, "typeFontSize", "getTypeFontSize$locallife_impl_release()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        MutablePropertyReference1Impl mutablePropertyReference1Impl7 = new MutablePropertyReference1Impl(C1878030yrW.class, "typeFontColor", "getTypeFontColor$locallife_impl_release()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl7);
        MutablePropertyReference1Impl mutablePropertyReference1Impl8 = new MutablePropertyReference1Impl(C1878030yrW.class, "typeFontWeight", "getTypeFontWeight$locallife_impl_release()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl8);
        MutablePropertyReference1Impl mutablePropertyReference1Impl9 = new MutablePropertyReference1Impl(C1878030yrW.class, "typeBgColor", "getTypeBgColor$locallife_impl_release()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl9);
        MutablePropertyReference1Impl mutablePropertyReference1Impl10 = new MutablePropertyReference1Impl(C1878030yrW.class, "firstLineFontSize", "getFirstLineFontSize$locallife_impl_release()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl10);
        MutablePropertyReference1Impl mutablePropertyReference1Impl11 = new MutablePropertyReference1Impl(C1878030yrW.class, "calcuLines", "getCalcuLines$locallife_impl_release()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl11);
        MutablePropertyReference1Impl mutablePropertyReference1Impl12 = new MutablePropertyReference1Impl(C1878030yrW.class, "nameMaxLines", "getNameMaxLines$locallife_impl_release()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl12);
        z = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6, mutablePropertyReference1Impl7, mutablePropertyReference1Impl8, mutablePropertyReference1Impl9, mutablePropertyReference1Impl10, mutablePropertyReference1Impl11, mutablePropertyReference1Impl12};
    }

    public final void setFontSizeList$locallife_impl_release(int[] iArr) {
        this.w = iArr;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
    }

    public final void setCalcuLines$locallife_impl_release(int i) {
        setValue(this, z[10], Integer.valueOf(i));
    }

    public final void setFirstLineFontSize$locallife_impl_release(Integer num) {
        setValue(this, z[9], num);
    }

    public final void setNameFontColor$locallife_impl_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        setValue(this, z[2], str);
    }

    public final void setNameFontSize$locallife_impl_release(Integer num) {
        setValue(this, z[0], num);
    }

    public final void setNameFontWeight$locallife_impl_release(Integer num) {
        setValue(this, z[3], num);
    }

    public final void setNameMaxLines$locallife_impl_release(int i) {
        setValue(this, z[11], Integer.valueOf(i));
    }

    public final void setPoiName$locallife_impl_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        setValue(this, z[1], str);
    }

    public final void setTypeFontColor$locallife_impl_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        setValue(this, z[6], str);
    }

    public final void setTypeFontSize$locallife_impl_release(int i) {
        setValue(this, z[5], Integer.valueOf(i));
    }

    public final void setTypeFontWeight$locallife_impl_release(int i) {
        setValue(this, z[7], Integer.valueOf(i));
    }

    public final void setTypeString$locallife_impl_release(SpannableString spannableString) {
        setValue(this, z[4], spannableString);
    }

    public final void setTypeBgColor$locallife_impl_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        setValue(this, z[8], str);
    }

    @Override // com.bytedance.locallife.tempo2.view.text.TempoTextViewV2, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.hos.p.v.tem1.w.PoiNameTempoViewV2", "com_bytedance_locallife_host_poi_view_tempo_widget_PoiNameTempoViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0yrr] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0yre] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0yrp] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0yrq] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0yrb] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0yrc] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0yrh] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0yri] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0yrs] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0yru] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0yrd] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0yrn] */
    public C1878030yrW(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = new ObservableProperty<Integer>() { // from class: X.0yrr
            {
                super(null);
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                Intrinsics.checkNotNullParameter(property, "property");
                this.a.k = true;
            }
        };
        this.f3850m = new ObservableProperty<String>() { // from class: X.0yrh
            {
                super("");
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, String str, String str2) {
                Intrinsics.checkNotNullParameter(property, "property");
                this.a.k = true;
            }
        };
        this.n = new ObservableProperty<String>() { // from class: X.0yri
            {
                super("#161823");
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, String str, String str2) {
                Intrinsics.checkNotNullParameter(property, "property");
                this.a.k = true;
            }
        };
        final int i = 600;
        this.o = new ObservableProperty<Integer>(i) { // from class: X.0yrs
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                Intrinsics.checkNotNullParameter(property, "property");
                this.k = true;
            }
        };
        this.p = new ObservableProperty<SpannableString>() { // from class: X.0yru
            {
                super(null);
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, SpannableString spannableString, SpannableString spannableString2) {
                Intrinsics.checkNotNullParameter(property, "property");
                this.a.k = true;
            }
        };
        final int i2 = 10;
        this.q = new ObservableProperty<Integer>(i2) { // from class: X.0yrd
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                Intrinsics.checkNotNullParameter(property, "property");
                num2.intValue();
                num.intValue();
                this.k = true;
            }
        };
        this.r = new ObservableProperty<String>() { // from class: X.0yrn
            {
                super("#161823c0");
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, String str, String str2) {
                Intrinsics.checkNotNullParameter(property, "property");
                this.a.k = true;
            }
        };
        final int i3 = 400;
        this.s = new ObservableProperty<Integer>(i3) { // from class: X.0yre
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                Intrinsics.checkNotNullParameter(property, "property");
                num2.intValue();
                num.intValue();
                this.k = true;
            }
        };
        this.f3851t = new ObservableProperty<String>() { // from class: X.0yrp
            {
                super("#1618230c");
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, String str, String str2) {
                Intrinsics.checkNotNullParameter(property, "property");
                this.a.k = true;
            }
        };
        this.u = new ObservableProperty<Integer>() { // from class: X.0yrq
            {
                super(null);
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                Intrinsics.checkNotNullParameter(property, "property");
                this.a.k = true;
            }
        };
        final int i4 = 1;
        this.v = new ObservableProperty<Integer>(i4) { // from class: X.0yrb
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                Intrinsics.checkNotNullParameter(property, "property");
                num2.intValue();
                num.intValue();
                this.k = true;
            }
        };
        this.x = new ObservableProperty<Integer>(i4) { // from class: X.0yrc
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                Intrinsics.checkNotNullParameter(property, "property");
                num2.intValue();
                num.intValue();
                this.k = true;
            }
        };
        Paint paint = new Paint(1);
        this.y = paint;
        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        paint.setTextAlign(Paint.Align.CENTER);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0273  */
    @Override // com.bytedance.locallife.tempo2.view.text.TempoTextViewV2, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r28, int r29) {
        /*
            Method dump skipped, instructions count: 634
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1878030yrW.onMeasure(int, int):void");
    }
}
