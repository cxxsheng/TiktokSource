package com.bytedance.android.ec.hybrid.tools;

import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;

/* loaded from: classes7.dex */
public final class UIToolsKt {
    public static final int LIZ(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return (int) TypedValue.applyDimension(1, number.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    }

    public static final void LIZIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ALambdaS898S0100000_14 aLambdaS898S0100000_14 = new ALambdaS898S0100000_14(view, 27);
        ViewParent parent = view.getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            aLambdaS898S0100000_14.invoke(parent);
        }
    }

    public static void LIZJ(View view, int i, int i2) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        final ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && layoutParams != null) {
            if (LIZLLL(1.0f, 0, null, new MutablePropertyReference0Impl(layoutParams) { // from class: com.bytedance.android.ec.hybrid.tools.UIToolsKt$setCusScale$1$6
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return Integer.valueOf(((ViewGroup.MarginLayoutParams) this.receiver).bottomMargin);
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    ((ViewGroup.MarginLayoutParams) this.receiver).bottomMargin = ((Number) obj).intValue();
                }
            }, LIZLLL(1.0f, 0, null, new MutablePropertyReference0Impl(layoutParams) { // from class: com.bytedance.android.ec.hybrid.tools.UIToolsKt$setCusScale$1$5
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return Integer.valueOf(((ViewGroup.MarginLayoutParams) this.receiver).rightMargin);
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    ((ViewGroup.MarginLayoutParams) this.receiver).rightMargin = ((Number) obj).intValue();
                }
            }, LIZLLL(1.0f, i2, null, new MutablePropertyReference0Impl(layoutParams) { // from class: com.bytedance.android.ec.hybrid.tools.UIToolsKt$setCusScale$1$4
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return Integer.valueOf(((ViewGroup.MarginLayoutParams) this.receiver).topMargin);
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    ((ViewGroup.MarginLayoutParams) this.receiver).topMargin = ((Number) obj).intValue();
                }
            }, LIZLLL(1.0f, i, null, new MutablePropertyReference0Impl(layoutParams) { // from class: com.bytedance.android.ec.hybrid.tools.UIToolsKt$setCusScale$1$3
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return Integer.valueOf(((ViewGroup.MarginLayoutParams) this.receiver).leftMargin);
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    ((ViewGroup.MarginLayoutParams) this.receiver).leftMargin = ((Number) obj).intValue();
                }
            }, LIZLLL(1.0f, 0, null, new MutablePropertyReference0Impl(layoutParams) { // from class: com.bytedance.android.ec.hybrid.tools.UIToolsKt$setCusScale$1$2
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return Integer.valueOf(((ViewGroup.MarginLayoutParams) this.receiver).height);
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    ((ViewGroup.MarginLayoutParams) this.receiver).height = ((Number) obj).intValue();
                }
            }, LIZLLL(1.0f, 0, null, new MutablePropertyReference0Impl(layoutParams) { // from class: com.bytedance.android.ec.hybrid.tools.UIToolsKt$setCusScale$1$1
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return Integer.valueOf(((ViewGroup.MarginLayoutParams) this.receiver).width);
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    ((ViewGroup.MarginLayoutParams) this.receiver).width = ((Number) obj).intValue();
                }
            }, false))))))) {
                view.requestLayout();
            }
        }
    }

    public static final boolean LIZLLL(float f, int i, Integer num, MutablePropertyReference0Impl mutablePropertyReference0Impl, boolean z) {
        int iIntValue;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = i;
        }
        int i2 = (int) (iIntValue * f);
        if (i > 0 && i2 != ((Number) mutablePropertyReference0Impl.get()).intValue()) {
            mutablePropertyReference0Impl.set(Integer.valueOf(i2));
            return true;
        }
        return z;
    }
}
