package com.bytedance.android.ecom.arch.slice.render.elements.text;

import X.C0E3K;
import X.C0E3M;
import X.C0XNL;
import X.C1885880z4B;
import X.C1895560zJn;
import X.C1895570zJo;
import X.InterfaceC1877730yr2;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.bindinfo.SlcBindForConfig;
import com.bytedance.android.ecom.arch.slice.render.bindinfo.SlcBindInfo;
import com.bytedance.android.ecom.arch.slice.render.bindinfo.SlcBindInfoKt;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.text.SlcTextElementView;
import com.bytedance.android.ecom.arch.slice.render.util.SlcTextUtilKt;
import com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt;
import com.bytedance.android.ecom.arch.slice.render.util.text.SlcTextLayoutBuilder;
import com.bytedance.android.ecom.arch.slice.render.widget.span.SlcClickableSpan;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public class SlcTextElementView extends ViewGroup implements ISlcTextView {
    public List<? extends InterfaceC1877730yr2> a;
    public boolean b;
    public boolean c;
    public CharSequence d;
    public C0E3K e;
    public boolean f;
    public C1885880z4B g;
    public C1885880z4B h;
    public String i;
    public float j;
    public final SlcTextLayoutBuilder k;
    public final C0E3M l;

    /* renamed from: m, reason: collision with root package name */
    public GestureDetector f5351m;

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "android.widget.TextView";
    }

    @Override // android.view.ViewGroup
    public final void measureChild(View view, int i, int i2) {
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.ViewGroup
    public final void measureChildren(int i, int i2) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.text.ISlcTextView
    public CharSequence getSlcText() {
        return this.k.LIZ;
    }

    public final CharSequence getText() {
        return this.k.LIZ;
    }

    private final C1885880z4B getShowTextWithTail() {
        C1885880z4B c1885880z4B = this.h;
        if (c1885880z4B == null) {
            C1885880z4B c1885880z4B2 = new C1885880z4B(0);
            this.h = c1885880z4B2;
            return c1885880z4B2;
        }
        return c1885880z4B;
    }

    private final C1885880z4B getTailWithEllipse() {
        C1885880z4B c1885880z4B = this.g;
        if (c1885880z4B == null) {
            C1885880z4B c1885880z4B2 = new C1885880z4B(0);
            this.g = c1885880z4B2;
            return c1885880z4B2;
        }
        return c1885880z4B;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.text.ISlcTextView
    public Typeface getSlcTypeface() {
        return this.k.LIZIZ.getTypeface();
    }

    public final float getTextSize() {
        return this.k.LIZIZ.getTextSize();
    }

    private final GestureDetector getGestureHandler() {
        GestureDetector gestureDetector = this.f5351m;
        if (gestureDetector == null) {
            GestureDetector gestureDetector2 = new GestureDetector(getContext(), this.l);
            this.f5351m = gestureDetector2;
            return gestureDetector2;
        }
        return gestureDetector;
    }

    public final void LIZ() {
        List<InterfaceC1877730yr2> list;
        C0E3K c0e3k = this.e;
        if (c0e3k != null && (list = c0e3k.LIZLLL) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC1877730yr2) it.next()).LIZIZ();
            }
        }
    }

    @Override // android.view.View
    public int getBaseline() {
        Layout layoutLIZIZ = this.k.LIZIZ();
        if (layoutLIZIZ != null) {
            return layoutLIZIZ.getLineBaseline(0) + getVerticalOffset();
        }
        return super.getBaseline();
    }

    @Override // android.view.View
    public CharSequence getContentDescription() {
        CharSequence contentDescription = super.getContentDescription();
        if (contentDescription == null || StringsKt__StringsKt.isBlank(contentDescription)) {
            return getTextForAccessibility$slice_render_release();
        }
        return contentDescription;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.text.ISlcTextView
    public int getSlcLineCount() {
        int lineCount;
        Layout layout = this.k.LJIIJ;
        if (layout != null) {
            lineCount = layout.getLineCount();
        } else {
            lineCount = 0;
        }
        int i = this.k.LJ;
        if (lineCount > i) {
            return i;
        }
        return lineCount;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        List<? extends InterfaceC1877730yr2> list = this.a;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC1877730yr2) it.next()).LIZIZ();
            }
        }
        LIZ();
    }

    @Override // android.view.View
    public final void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        List<? extends InterfaceC1877730yr2> list = this.a;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC1877730yr2) it.next()).LIZIZ();
            }
        }
    }

    @Override // android.view.View
    public final void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        List<? extends InterfaceC1877730yr2> list = this.a;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC1877730yr2) it.next()).LIZJ();
            }
        }
    }

    public final CharSequence getTextForAccessibility$slice_render_release() {
        CharSequence text = getText();
        if (text != null && !StringsKt__StringsKt.isBlank(text)) {
            int i = 100000;
            if (text.length() > 100000) {
                if (Character.isHighSurrogate(text.charAt(99999)) && Character.isLowSurrogate(text.charAt(100000))) {
                    i = 99999;
                }
                return text.subSequence(0, i);
            }
            return text;
        }
        return "";
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        List<InterfaceC1877730yr2> list;
        super.onDetachedFromWindow();
        List<? extends InterfaceC1877730yr2> list2 = this.a;
        if (list2 != null) {
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                ((InterfaceC1877730yr2) it.next()).LIZJ();
            }
        }
        C0E3K c0e3k = this.e;
        if (c0e3k != null && (list = c0e3k.LIZLLL) != null) {
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                ((InterfaceC1877730yr2) it2.next()).LIZJ();
            }
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        List<? extends InterfaceC1877730yr2> list;
        if (!isLayoutRequested()) {
            super.requestLayout();
            if (getChildCount() > 0 || ((list = this.a) != null && !list.isEmpty())) {
                this.k.LIZLLL();
            }
        }
        invalidate();
    }

    private final int getVerticalOffset() {
        int iLJFF;
        TextUtils.TruncateAt truncateAt;
        String str = this.i;
        int paddingTop = getPaddingTop();
        int measuredHeight = (getMeasuredHeight() - paddingTop) - getPaddingBottom();
        SlcTextLayoutBuilder slcTextLayoutBuilder = this.k;
        int i = slcTextLayoutBuilder.LJ;
        Layout layoutLIZIZ = slcTextLayoutBuilder.LIZIZ();
        if (layoutLIZIZ != null) {
            SlcTextLayoutBuilder slcTextLayoutBuilder2 = this.k;
            if (!slcTextLayoutBuilder2.LJIIIIZZ) {
                truncateAt = slcTextLayoutBuilder2.LIZLLL;
            } else {
                truncateAt = null;
            }
            iLJFF = LJFF(layoutLIZIZ, i, truncateAt);
        } else {
            iLJFF = 0;
        }
        if (iLJFF >= measuredHeight) {
            iLJFF = measuredHeight;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -1364013995) {
            if (iHashCode != -46581362) {
                if (iHashCode == 1742952711 && str.equals("flex-end")) {
                    return (paddingTop + measuredHeight) - iLJFF;
                }
                return paddingTop;
            }
            str.equals("flex-start");
            return paddingTop;
        }
        if (!str.equals("center")) {
            return paddingTop;
        }
        return paddingTop + ((measuredHeight - iLJFF) / 2);
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() == 4096) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public final void setHasLineHeightSpan(boolean z) {
        SlcTextLayoutBuilder slcTextLayoutBuilder = this.k;
        if (z != slcTextLayoutBuilder.LJII) {
            slcTextLayoutBuilder.LJII = z;
            slcTextLayoutBuilder.LJIIJ = null;
        }
    }

    public final void setMaxLine(int i) {
        SlcTextLayoutBuilder slcTextLayoutBuilder = this.k;
        slcTextLayoutBuilder.LJ = i;
        slcTextLayoutBuilder.LJIIJ = null;
        requestLayout();
    }

    public final void setSlcAlignItems(String str) {
        if (str == null) {
            str = "flex-start";
        }
        this.i = str;
        requestLayout();
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        List<CharSequence> text;
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        if (!TextUtils.isEmpty(getText()) && accessibilityEvent != null && (text = accessibilityEvent.getText()) != null) {
            text.add(getTextForAccessibility$slice_render_release());
        }
    }

    public final void setDrawableSpans(List<? extends InterfaceC1877730yr2> list) {
        if (list != null) {
            for (InterfaceC1877730yr2 interfaceC1877730yr2 : list) {
                interfaceC1877730yr2.LIZ(this);
                interfaceC1877730yr2.LIZIZ();
            }
        }
        this.a = list;
    }

    public final void setMinFontSize(float f) {
        if (f > 0) {
            this.j = f;
        } else {
            this.j = 0.0f;
        }
        this.k.LIZLLL();
        requestLayout();
    }

    public final void setSlcEndEllipse(boolean z) {
        TextUtils.TruncateAt truncateAt;
        SlcTextLayoutBuilder slcTextLayoutBuilder = this.k;
        if (z) {
            truncateAt = TextUtils.TruncateAt.END;
        } else {
            truncateAt = null;
        }
        slcTextLayoutBuilder.LIZLLL = truncateAt;
        slcTextLayoutBuilder.LJIIJ = null;
        requestLayout();
    }

    public final void setSlcFontColor(Integer num) {
        int iIntValue;
        SlcTextLayoutBuilder slcTextLayoutBuilder = this.k;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -15329245;
        }
        slcTextLayoutBuilder.LJ();
        slcTextLayoutBuilder.LIZIZ.setColor(iIntValue);
        slcTextLayoutBuilder.LJIIJ = null;
        invalidate();
    }

    public final void setSlcFontSize(float f) {
        SlcTextLayoutBuilder slcTextLayoutBuilder = this.k;
        slcTextLayoutBuilder.LJ();
        slcTextLayoutBuilder.LIZIZ.setTextSize(f);
        slcTextLayoutBuilder.LIZLLL();
        requestLayout();
    }

    public final void setSlcFontWeight(Integer num) {
        SlcTextLayoutBuilder slcTextLayoutBuilder = this.k;
        slcTextLayoutBuilder.LJ();
        SlcTextUtilKt.LJFF(slcTextLayoutBuilder.LIZIZ, num, 400);
        slcTextLayoutBuilder.LIZLLL();
        requestLayout();
    }

    public final void setTypeface(Typeface typeface) {
        if (!Intrinsics.areEqual(getSlcTypeface(), typeface)) {
            SlcTextLayoutBuilder slcTextLayoutBuilder = this.k;
            slcTextLayoutBuilder.LIZIZ.setTypeface(typeface);
            slcTextLayoutBuilder.LJIIJ = null;
            requestLayout();
        }
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        List<? extends InterfaceC1877730yr2> list = this.a;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((InterfaceC1877730yr2) it.next()).getDrawable() == drawable) {
                    invalidate();
                    return;
                }
            }
        }
        super.invalidateDrawable(drawable);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZIZ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.ren.ele.tex.SlcTextElementView", "com_bytedance_android_ecom_arch_slice_render_elements_text_SlcTextElementView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setSlcText(CharSequence charSequence) {
        CharSequence charSequence2;
        this.d = charSequence;
        C0E3K c0e3k = this.e;
        if (c0e3k != null) {
            charSequence2 = c0e3k.LIZIZ;
        } else {
            charSequence2 = null;
        }
        if (charSequence2 != null && c0e3k.LIZ == 1) {
            this.f = true;
            getShowTextWithTail().clear();
            C1885880z4B showTextWithTail = getShowTextWithTail();
            if (charSequence == null) {
                charSequence = "";
            }
            charSequence = showTextWithTail.append(charSequence).append(c0e3k.LIZIZ);
        } else {
            this.f = false;
            if (charSequence == null) {
                charSequence = "";
            }
        }
        SlcTextLayoutBuilder slcTextLayoutBuilder = this.k;
        slcTextLayoutBuilder.LIZ = charSequence;
        slcTextLayoutBuilder.LIZLLL();
        requestLayout();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        List<InterfaceC1877730yr2> list;
        List<? extends InterfaceC1877730yr2> list2 = this.a;
        if (list2 != null) {
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                if (((InterfaceC1877730yr2) it.next()).getDrawable() == drawable) {
                    return true;
                }
            }
        }
        C0E3K c0e3k = this.e;
        if (c0e3k != null && (list = c0e3k.LIZLLL) != null) {
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                if (((InterfaceC1877730yr2) it2.next()).getDrawable() == drawable) {
                    return true;
                }
            }
        }
        return super.verifyDrawable(drawable);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        C1895560zJn c1895560zJn;
        if (C1895570zJo.LJIILJJIL) {
            Drawable background = getBackground();
            if (!(background instanceof C1895570zJo)) {
                background = null;
            }
            C1895570zJo c1895570zJo = (C1895570zJo) background;
            if (c1895570zJo != null && (c1895560zJn = c1895570zJo.LJI) != null && c1895560zJn.LJ) {
                c1895560zJn.LIZJ(this);
                Path pathLIZIZ = c1895560zJn.LIZIZ();
                int iSave = canvas.save();
                canvas.clipPath(pathLIZIZ);
                try {
                    LIZJ(canvas);
                    return;
                } finally {
                    canvas.restoreToCount(iSave);
                }
            }
            LIZJ(canvas);
            return;
        }
        SlcViewExtensionsKt.LIZIZ(this, canvas, new ALambdaS562S0200000_37(this, canvas, 14));
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        CharSequence textForAccessibility$slice_render_release = getTextForAccessibility$slice_render_release();
        if (!TextUtils.isEmpty(textForAccessibility$slice_render_release) && accessibilityNodeInfo != null) {
            accessibilityNodeInfo.setText(textForAccessibility$slice_render_release);
            accessibilityNodeInfo.addAction(256);
            accessibilityNodeInfo.addAction(512);
            accessibilityNodeInfo.setMovementGranularities(31);
            accessibilityNodeInfo.addAction(131072);
        }
        if (this.k.LJ != 1) {
            if (accessibilityNodeInfo != null) {
                accessibilityNodeInfo.setMultiLine(true);
            } else {
                return;
            }
        } else if (accessibilityNodeInfo == null) {
            return;
        }
        if ((accessibilityNodeInfo.isClickable() || accessibilityNodeInfo.isLongClickable()) && this.b) {
            if (!hasOnClickListeners()) {
                accessibilityNodeInfo.setClickable(false);
                accessibilityNodeInfo.removeAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK);
            }
            if (Build.VERSION.SDK_INT >= 30 && !hasOnLongClickListeners()) {
                accessibilityNodeInfo.setLongClickable(false);
                accessibilityNodeInfo.removeAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_LONG_CLICK);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        C0E3K c0e3k;
        try {
            if (this.b || (this.f && (c0e3k = this.e) != null && c0e3k.LIZJ)) {
                zOnTouchEvent = getGestureHandler().onTouchEvent(motionEvent);
            } else {
                zOnTouchEvent = super.onTouchEvent(motionEvent);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.ren.ele.tex.SlcTextElementView", "com_bytedance_android_ecom_arch_slice_render_elements_text_SlcTextElementView__onTouchEvent$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            SlcDebug.ensureNotReachHere(th, "slice text onTouchEvent method happen exception");
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.ren.ele.tex.SlcTextElementView", "com_bytedance_android_ecom_arch_slice_render_elements_text_SlcTextElementView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setSlcFontStyle(java.lang.String r11) {
        /*
            r10 = this;
            com.bytedance.android.ecom.arch.slice.render.util.text.SlcTextLayoutBuilder r4 = r10.k
            r4.LJ()
            android.text.TextPaint r5 = r4.LIZIZ
            android.graphics.Typeface r8 = r5.getTypeface()
            java.lang.String r0 = "italic"
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r0)
            r7 = 0
            r6 = 1
            if (r8 == 0) goto L69
            boolean r0 = r8.isBold()
            if (r0 != r6) goto L69
            r0 = 1
        L1c:
            int r3 = com.bytedance.android.ecom.arch.slice.render.util.SlcTextUtilKt.LIZJ(r0, r9)
            if (r8 == 0) goto L67
            boolean r0 = r8.isBold()
            if (r0 != r6) goto L67
            r2 = 1
        L29:
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 28
            if (r1 < r0) goto L5f
            if (r8 == 0) goto L64
            int r1 = r8.getWeight()
        L35:
            int r0 = com.bytedance.android.ecom.arch.slice.render.util.SlcTextUtilKt.LIZJ(r2, r9)
            android.graphics.Typeface r0 = com.bytedance.android.ecom.arch.slice.render.util.SlcTextUtilKt.LJ(r8, r1, r0)
            r5.setTypeface(r0)
            r1 = 0
            if (r3 <= r6) goto L5b
            if (r0 == 0) goto L49
            int r7 = r0.getStyle()
        L49:
            int r0 = ~r7
            r0 = r0 & r3
            r0 = r0 & 2
            if (r0 == 0) goto L51
            r1 = -1098907648(0xffffffffbe800000, float:-0.25)
        L51:
            r5.setTextSkewX(r1)
        L54:
            r0 = 0
            r4.LJIIJ = r0
            r10.invalidate()
            return
        L5b:
            r5.setTextSkewX(r1)
            goto L54
        L5f:
            if (r2 == 0) goto L64
            r1 = 700(0x2bc, float:9.81E-43)
            goto L35
        L64:
            r1 = 400(0x190, float:5.6E-43)
            goto L35
        L67:
            r2 = 0
            goto L29
        L69:
            r0 = 0
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.arch.slice.render.elements.text.SlcTextElementView.setSlcFontStyle(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003f  */
    @kotlin.Deprecated(message = "please use [setSlcTextAlign]")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setSlcJustifyContent(java.lang.String r4) {
        /*
            r3 = this;
            android.text.Layout$Alignment r2 = android.text.Layout.Alignment.ALIGN_NORMAL
            if (r4 == 0) goto L3f
            int r1 = r4.hashCode()
            r0 = -1364013995(0xffffffffaeb2cc55, float:-8.1307995E-11)
            if (r1 == r0) goto L2c
            r0 = -46581362(0xfffffffffd39398e, float:-1.5387876E37)
            if (r1 == r0) goto L37
            r0 = 1742952711(0x67e35907, float:2.1472389E24)
            if (r1 != r0) goto L21
            java.lang.String r0 = "flex-end"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L21
            android.text.Layout$Alignment r2 = android.text.Layout.Alignment.ALIGN_OPPOSITE
        L21:
            com.bytedance.android.ecom.arch.slice.render.util.text.SlcTextLayoutBuilder r1 = r3.k
            r1.LJFF = r2
            r0 = 0
            r1.LJIIJ = r0
            r3.invalidate()
            return
        L2c:
            java.lang.String r0 = "center"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L21
            android.text.Layout$Alignment r2 = android.text.Layout.Alignment.ALIGN_CENTER
            goto L21
        L37:
            java.lang.String r0 = "flex-start"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L21
        L3f:
            android.text.Layout$Alignment r2 = android.text.Layout.Alignment.ALIGN_NORMAL
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.arch.slice.render.elements.text.SlcTextElementView.setSlcJustifyContent(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setSlcTextAlign(java.lang.String r4) {
        /*
            r3 = this;
            android.text.Layout$Alignment r2 = android.text.Layout.Alignment.ALIGN_NORMAL
            if (r4 == 0) goto L3f
            int r1 = r4.hashCode()
            r0 = -1364013995(0xffffffffaeb2cc55, float:-8.1307995E-11)
            if (r1 == r0) goto L2c
            r0 = 3317767(0x32a007, float:4.649182E-39)
            if (r1 == r0) goto L37
            r0 = 108511772(0x677c21c, float:4.6598146E-35)
            if (r1 != r0) goto L21
            java.lang.String r0 = "right"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L21
            android.text.Layout$Alignment r2 = android.text.Layout.Alignment.ALIGN_OPPOSITE
        L21:
            com.bytedance.android.ecom.arch.slice.render.util.text.SlcTextLayoutBuilder r1 = r3.k
            r1.LJFF = r2
            r0 = 0
            r1.LJIIJ = r0
            r3.invalidate()
            return
        L2c:
            java.lang.String r0 = "center"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L21
            android.text.Layout$Alignment r2 = android.text.Layout.Alignment.ALIGN_CENTER
            goto L21
        L37:
            java.lang.String r0 = "left"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L21
        L3f:
            android.text.Layout$Alignment r2 = android.text.Layout.Alignment.ALIGN_NORMAL
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.arch.slice.render.elements.text.SlcTextElementView.setSlcTextAlign(java.lang.String):void");
    }

    public final void setTailInfo(C0E3K c0e3k) {
        boolean z;
        CharSequence charSequence;
        this.e = c0e3k;
        SlcTextLayoutBuilder slcTextLayoutBuilder = this.k;
        if (c0e3k != null && c0e3k.LIZ != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z != slcTextLayoutBuilder.LJIIIIZZ) {
            slcTextLayoutBuilder.LJIIIIZZ = z;
            slcTextLayoutBuilder.LJIIJ = null;
        }
        if (c0e3k != null) {
            List<InterfaceC1877730yr2> list = c0e3k.LIZLLL;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1877730yr2) it.next()).LIZ(this);
                }
            }
            LIZ();
            if (c0e3k.LIZ != 0 && (charSequence = c0e3k.LIZIZ) != null && charSequence.length() != 0) {
                getTailWithEllipse().clear();
                getTailWithEllipse().append("...").append(c0e3k.LIZIZ);
            }
        }
    }

    public final void LIZJ(Canvas canvas) {
        int iLJFF;
        TextUtils.TruncateAt truncateAt;
        canvas.save();
        int height = getHeight();
        float width = getWidth();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingTop2 = height - (getPaddingTop() + getPaddingBottom());
        SlcTextLayoutBuilder slcTextLayoutBuilder = this.k;
        int i = slcTextLayoutBuilder.LJ;
        Layout layoutLIZIZ = slcTextLayoutBuilder.LIZIZ();
        int i2 = 0;
        if (layoutLIZIZ != null) {
            SlcTextLayoutBuilder slcTextLayoutBuilder2 = this.k;
            if (!slcTextLayoutBuilder2.LJIIIIZZ) {
                truncateAt = slcTextLayoutBuilder2.LIZLLL;
            } else {
                truncateAt = null;
            }
            iLJFF = LJFF(layoutLIZIZ, i, truncateAt);
        } else {
            iLJFF = 0;
        }
        if (iLJFF >= paddingTop2) {
            iLJFF = paddingTop2;
        }
        String str = this.i;
        int iHashCode = str.hashCode();
        if (iHashCode != -1364013995) {
            if (iHashCode != -46581362) {
                if (iHashCode == 1742952711 && str.equals("flex-end")) {
                    i2 = paddingTop2 - iLJFF;
                }
            } else {
                str.equals("flex-start");
            }
        } else if (str.equals("center")) {
            i2 = (paddingTop2 - iLJFF) / 2;
        }
        int i3 = i2 + paddingTop;
        float f = iLJFF + i3;
        if (paddingRight != 0 || f < height) {
            canvas.clipRect(0.0f, 0.0f, width - paddingRight, f);
        }
        float f2 = paddingLeft;
        float f3 = i3;
        if (f2 != 0.0f || f3 != 0.0f) {
            canvas.translate(f2, f3);
        }
        Layout layoutLIZIZ2 = this.k.LIZIZ();
        if (layoutLIZIZ2 != null) {
            layoutLIZIZ2.draw(canvas);
        }
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        invalidate();
    }

    public final void LIZLLL(Canvas canvas, View view) {
        drawChild(canvas, view, getDrawingTime());
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        if (rect != null) {
            rect.set(getLeft(), getTop(), getRight(), getBottom());
        }
        return super.invalidateChildInParent(iArr, rect);
    }

    public final int LIZIZ(int i, int i2) {
        int iLJFF;
        TextUtils.TruncateAt truncateAt;
        SlcTextLayoutBuilder slcTextLayoutBuilder = this.k;
        int i3 = slcTextLayoutBuilder.LJ;
        if (i2 == 1073741824) {
            return i;
        }
        Layout layoutLIZIZ = slcTextLayoutBuilder.LIZIZ();
        if (layoutLIZIZ != null) {
            SlcTextLayoutBuilder slcTextLayoutBuilder2 = this.k;
            if (!slcTextLayoutBuilder2.LJIIIIZZ) {
                truncateAt = slcTextLayoutBuilder2.LIZLLL;
            } else {
                truncateAt = null;
            }
            iLJFF = LJFF(layoutLIZIZ, i3, truncateAt);
        } else {
            iLJFF = 0;
        }
        int paddingTop = iLJFF + getPaddingTop() + getPaddingBottom();
        if (i2 == Integer.MIN_VALUE) {
            return Math.min(i, paddingTop);
        }
        return paddingTop;
    }

    public final SlcClickableSpan LJ(MotionEvent motionEvent, Spannable spannable) {
        if (spannable != null) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int paddingLeft = x - getPaddingLeft();
            int paddingTop = y - getPaddingTop();
            int scrollX = paddingLeft + getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = paddingTop + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            Layout layout = this.k.LJIIJ;
            if (layout != null) {
                int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY), scrollX);
                return (SlcClickableSpan) ArraysKt___ArraysKt.getOrNull(spannable.getSpans(offsetForHorizontal, offsetForHorizontal, SlcClickableSpan.class), 0);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0180  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r24, int r25) {
        /*
            Method dump skipped, instructions count: 523
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.arch.slice.render.elements.text.SlcTextElementView.onMeasure(int, int):void");
    }

    public static int LJFF(Layout layout, int i, TextUtils.TruncateAt truncateAt) {
        if (truncateAt != TextUtils.TruncateAt.END) {
            if (i < layout.getLineCount()) {
                return layout.getLineBottom(i - 1);
            }
            return layout.getHeight();
        }
        return layout.getHeight();
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i, i2, i3, i4);
        SlcTextLayoutBuilder slcTextLayoutBuilder = this.k;
        slcTextLayoutBuilder.LJIIL = i;
        slcTextLayoutBuilder.LJIIIZ = null;
        slcTextLayoutBuilder.LJIILIIL = i3;
        slcTextLayoutBuilder.LJIIIZ = null;
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i, int i2, int i3, int i4) {
        super.setPaddingRelative(i, i2, i3, i4);
        SlcTextLayoutBuilder slcTextLayoutBuilder = this.k;
        slcTextLayoutBuilder.LJIIL = getPaddingLeft();
        slcTextLayoutBuilder.LJIIIZ = null;
        SlcTextLayoutBuilder slcTextLayoutBuilder2 = this.k;
        slcTextLayoutBuilder2.LJIILIIL = getPaddingRight();
        slcTextLayoutBuilder2.LJIIIZ = null;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0E3M] */
    public SlcTextElementView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        super(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
        this.i = "flex-start";
        SlcTextLayoutBuilder slcTextLayoutBuilder = new SlcTextLayoutBuilder();
        float f = getResources().getDisplayMetrics().density;
        slcTextLayoutBuilder.LJ();
        slcTextLayoutBuilder.LIZIZ.density = f;
        slcTextLayoutBuilder.LIZLLL();
        this.k = slcTextLayoutBuilder;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            if (getImportantForAutofill() == 0) {
                setImportantForAutofill(1);
            }
            if (i3 >= 30 && getImportantForContentCapture() == 0) {
                setImportantForContentCapture(1);
            }
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.l = new GestureDetector.SimpleOnGestureListener() { // from class: X.0E3M
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent motionEvent) {
                SlcTextElementView slcTextElementView = this.a;
                if (slcTextElementView.c) {
                    return true;
                }
                CharSequence text = slcTextElementView.getText();
                if (!(text instanceof Spannable)) {
                    text = null;
                }
                SlcClickableSpan slcClickableSpanLJ = slcTextElementView.LJ(motionEvent, (Spannable) text);
                if (slcClickableSpanLJ != null) {
                    if (slcClickableSpanLJ.b != null || slcClickableSpanLJ.e != null) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                SlcTextElementView slcTextElementView = this.a;
                CharSequence text = slcTextElementView.getText();
                IAction iAction = null;
                if (!(text instanceof Spannable)) {
                    text = null;
                }
                SlcClickableSpan slcClickableSpanLJ = slcTextElementView.LJ(motionEvent, (Spannable) text);
                if (slcClickableSpanLJ != null) {
                    iAction = slcClickableSpanLJ.b;
                }
                if (iAction != null) {
                    slcClickableSpanLJ.onClick(this.a);
                    return true;
                }
                if (this.a.hasOnClickListeners()) {
                    this.a.performClick();
                    return true;
                }
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent motionEvent) {
                SlcBindForConfig slcBindForConfig;
                SlcTextElementView slcTextElementView = this.a;
                CharSequence text = slcTextElementView.getText();
                if (!(text instanceof Spannable)) {
                    text = null;
                }
                SlcClickableSpan slcClickableSpanLJ = slcTextElementView.LJ(motionEvent, (Spannable) text);
                if (slcClickableSpanLJ != null && slcClickableSpanLJ.e != null) {
                    this.a.performHapticFeedback(0);
                    if (slcClickableSpanLJ.e != null) {
                        SlcTemplateContext templateContext = slcClickableSpanLJ.a.getTemplateContext();
                        IAction iAction = slcClickableSpanLJ.e;
                        View view = slcClickableSpanLJ.a.getView();
                        SlcBindInfo slcBindInfo = slcClickableSpanLJ.c;
                        C321030CbS c321030CbS = slcClickableSpanLJ.d;
                        Map<String, ? extends Object> mapLIZJ = slcClickableSpanLJ.f;
                        if (slcBindInfo != null && (slcBindForConfig = slcBindInfo.LIZLLL) != null) {
                            mapLIZJ = SlcBindInfoKt.LIZJ(mapLIZJ, slcBindForConfig, c321030CbS);
                        }
                        templateContext.dispatchAction(iAction, view, mapLIZJ, null);
                        return;
                    }
                    return;
                }
                if (Build.VERSION.SDK_INT >= 24) {
                    this.a.performLongClick(motionEvent.getX(), motionEvent.getY());
                } else {
                    this.a.performLongClick();
                }
            }
        };
    }
}
