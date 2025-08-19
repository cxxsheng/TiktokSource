package X;

import android.content.Context;
import android.text.InputFilter;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.bytedance.android.ecom.arch.slice.render.elements.image.SlcImageElementView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0z39, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1885240z39 extends ViewGroup {
    public static final /* synthetic */ KProperty[] g;
    public final EditText a;
    public int b;
    public int c;
    public int d;
    public int e;
    public final Lazy f;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C1885240z39.class), "suffixIcon", "getSuffixIcon()Lcom/bytedance/android/ecom/arch/slice/render/elements/image/SlcImageElementView;");
        Reflection.property1(propertyReference1Impl);
        g = new KProperty[]{propertyReference1Impl};
    }

    public final SlcImageElementView getSuffixIcon() {
        Lazy lazy = this.f;
        KProperty[] kPropertyArr = g;
        return (SlcImageElementView) lazy.getValue();
    }

    public final EditText getTextInput() {
        return this.a;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.LayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return super.dispatchHoverEvent(motionEvent);
    }

    public final void setSuffixIconSrc(String str) {
        getSuffixIcon().LJIILIIL(str);
    }

    public final void setSuffixDisplay(String str) {
        if (Intrinsics.areEqual(str, "none")) {
            getSuffixIcon().setVisibility(8);
        } else {
            getSuffixIcon().setVisibility(0);
        }
    }

    public C1885240z39(Context context) {
        super(context, null, 0);
        EditText editText = new EditText(context, null, 0);
        this.a = editText;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS562S0200000_37(this, context, 12));
        addView(editText, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.ren.ele.inp.SlcInputElementView", "com_bytedance_android_ecom_arch_slice_render_elements_input_SlcInputElementView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setSlcConfirmType(String str) {
        EditText editText = this.a;
        int i = 6;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -906336856) {
                if (iHashCode != 3304) {
                    if (iHashCode != 3089282) {
                        if (iHashCode == 3526536 && str.equals("send")) {
                            i = 4;
                        }
                    } else {
                        str.equals("done");
                    }
                } else if (str.equals("go")) {
                    i = 2;
                }
            } else if (str.equals("search")) {
                i = 3;
            }
        }
        editText.setImeOptions(i);
    }

    public final void setSlcMaxLength(Integer num) {
        if (num == null) {
            InputFilter[] filters = this.a.getFilters();
            ArrayList arrayList = new ArrayList();
            for (InputFilter inputFilter : filters) {
                if (!(inputFilter instanceof InputFilter.LengthFilter)) {
                    arrayList.add(inputFilter);
                }
            }
            EditText editText = this.a;
            Object[] array = arrayList.toArray(new InputFilter[0]);
            if (array != null) {
                editText.setFilters((InputFilter[]) array);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        InputFilter[] filters2 = this.a.getFilters();
        ArrayList arrayList2 = new ArrayList();
        for (InputFilter inputFilter2 : filters2) {
            if (!(inputFilter2 instanceof InputFilter.LengthFilter)) {
                arrayList2.add(inputFilter2);
            }
        }
        EditText editText2 = this.a;
        Object[] array2 = CollectionsKt___CollectionsKt.plus((Collection<? extends InputFilter.LengthFilter>) arrayList2, new InputFilter.LengthFilter(num.intValue())).toArray(new InputFilter[0]);
        if (array2 != null) {
            editText2.setFilters((InputFilter[]) array2);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setTextAlign(java.lang.String r4) {
        /*
            r3 = this;
            android.widget.EditText r0 = r3.a
            int r0 = r0.getGravity()
            r2 = r0 & 112(0x70, float:1.57E-43)
            if (r4 == 0) goto L40
            int r1 = r4.hashCode()
            r0 = -1364013995(0xffffffffaeb2cc55, float:-8.1307995E-11)
            if (r1 == r0) goto L2d
            r0 = 3317767(0x32a007, float:4.649182E-39)
            if (r1 == r0) goto L38
            r0 = 108511772(0x677c21c, float:4.6598146E-35)
            if (r1 != r0) goto L27
            java.lang.String r0 = "right"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L27
            r2 = r2 | 5
        L27:
            android.widget.EditText r0 = r3.a
            r0.setGravity(r2)
            return
        L2d:
            java.lang.String r0 = "center"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L27
            r2 = r2 | 1
            goto L27
        L38:
            java.lang.String r0 = "left"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L27
        L40:
            r2 = r2 | 3
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1885240z39.setTextAlign(java.lang.String):void");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        View childAt;
        boolean z = true;
        if (getChildCount() <= 1 || (childAt = getChildAt(1)) == null || childAt.getVisibility() != 0) {
            z = false;
        }
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        if (z) {
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            if (mode == Integer.MIN_VALUE || mode == 1073741824) {
                size = Math.max(0, size - ((this.b + this.d) + this.e));
            }
            measureChild(this.a, View.MeasureSpec.makeMeasureSpec(size, mode), i2);
            getSuffixIcon().measure(View.MeasureSpec.makeMeasureSpec(this.b, 1073741824), View.MeasureSpec.makeMeasureSpec(this.c, 1073741824));
            setMeasuredDimension(this.a.getMeasuredWidth() + getSuffixIcon().getMeasuredWidth() + this.d + this.e + paddingLeft, this.a.getMeasuredHeight() + paddingBottom);
            return;
        }
        measureChild(this.a, i, i2);
        setMeasuredDimension(this.a.getMeasuredWidth() + paddingLeft, this.a.getMeasuredHeight() + paddingBottom);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View childAt;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int measuredHeight = this.a.getMeasuredHeight();
        int measuredWidth = this.a.getMeasuredWidth() + paddingLeft;
        this.a.layout(paddingLeft, paddingTop, measuredWidth, paddingTop + measuredHeight);
        if (getChildCount() > 1 && (childAt = getChildAt(1)) != null && childAt.getVisibility() == 0) {
            int i5 = (measuredHeight - this.c) / 2;
            int i6 = measuredWidth + this.d;
            int i7 = paddingTop + i5;
            getSuffixIcon().layout(i6, i7, this.b + i6, this.c + i7);
        }
    }
}
