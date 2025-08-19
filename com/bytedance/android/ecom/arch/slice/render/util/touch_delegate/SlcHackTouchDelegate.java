package com.bytedance.android.ecom.arch.slice.render.util.touch_delegate;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes32.dex */
public final class SlcHackTouchDelegate extends TouchDelegate {
    public static final /* synthetic */ KProperty[] LJFF;
    public final Rect LIZ;
    public boolean LIZIZ;
    public final Lazy LIZJ;
    public final Rect LIZLLL;
    public final View LJ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcHackTouchDelegate.class), "mSlop", "getMSlop()I");
        Reflection.property1(propertyReference1Impl);
        LJFF = new KProperty[]{propertyReference1Impl};
    }

    public final int LIZ() {
        Lazy lazy = this.LIZJ;
        KProperty[] kPropertyArr = LJFF;
        return ((Number) lazy.getValue()).intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006f  */
    @Override // android.view.TouchDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            r8 = this;
            android.view.View r0 = r8.LJ
            boolean r0 = r0.isShown()
            r7 = 0
            if (r0 == 0) goto L89
            android.view.View r0 = r8.LJ
            boolean r0 = r0.isAttachedToWindow()
            if (r0 == 0) goto L89
            float r0 = r9.getX()
            int r6 = (int) r0
            float r0 = r9.getY()
            int r5 = (int) r0
            kotlin.jvm.internal.Ref$BooleanRef r3 = new kotlin.jvm.internal.Ref$BooleanRef
            r3.<init>()
            r3.element = r7
            int r2 = r9.getAction()
            r4 = 2
            r1 = 1
            if (r2 == 0) goto L7b
            if (r2 == r1) goto L63
            if (r2 == r4) goto L63
            r0 = 3
            if (r2 != r0) goto L55
            boolean r0 = r8.LIZIZ
            r8.LIZIZ = r7
            if (r0 == 0) goto L55
            if (r1 == 0) goto L6f
        L39:
            android.view.View r0 = r8.LJ
            int r0 = r0.getWidth()
            float r2 = (float) r0
            float r1 = (float) r4
            float r2 = r2 / r1
            android.view.View r0 = r8.LJ
            int r0 = r0.getHeight()
            float r0 = (float) r0
            float r0 = r0 / r1
            r9.setLocation(r2, r0)
        L4d:
            android.view.View r0 = r8.LJ
            boolean r0 = r0.dispatchTouchEvent(r9)
            r3.element = r0
        L55:
            com.bytedance.android.ecom.arch.slice.utils.SlcLogUtil r2 = com.bytedance.android.ecom.arch.slice.utils.SlcLogUtil.INSTANCE
            kotlin.jvm.internal.ALambdaS510S0200000_37 r1 = new kotlin.jvm.internal.ALambdaS510S0200000_37
            r0 = 2
            r1.<init>(r8, r3, r0)
            r2.d(r1)
            boolean r0 = r3.element
            return r0
        L63:
            boolean r0 = r8.LIZIZ
            if (r0 == 0) goto L55
            android.graphics.Rect r0 = r8.LIZ
            boolean r0 = r0.contains(r6, r5)
            if (r0 != 0) goto L39
        L6f:
            int r0 = r8.LIZ()
            int r0 = r0 * 2
            float r0 = (float) r0
            float r0 = -r0
            r9.setLocation(r0, r0)
            goto L4d
        L7b:
            android.graphics.Rect r0 = r8.LIZLLL
            boolean r0 = r0.contains(r6, r5)
            if (r0 == 0) goto L86
            r8.LIZIZ = r1
            goto L39
        L86:
            r8.LIZIZ = r7
            goto L55
        L89:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.arch.slice.render.util.touch_delegate.SlcHackTouchDelegate.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public SlcHackTouchDelegate(Rect rect, View view) {
        super(rect, view);
        this.LIZLLL = rect;
        this.LJ = view;
        Rect rect2 = new Rect(rect);
        this.LIZ = rect2;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS868S0100000_37(this, 24));
        rect2.inset(-LIZ(), -LIZ());
    }
}
