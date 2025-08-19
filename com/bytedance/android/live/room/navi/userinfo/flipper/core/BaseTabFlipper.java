package com.bytedance.android.live.room.navi.userinfo.flipper.core;

import X.C0XNL;
import X.C2272261Dq1;
import X.C2280111E6k;
import X.C2280121E6l;
import X.InterfaceC1613490ryq;
import X.InterfaceC2276471Dwo;
import X.InterfaceC2280141E6n;
import X.InterfaceC2280151E6o;
import X.InterfaceC2280181E6r;
import X.InterfaceC2280201E6t;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class BaseTabFlipper extends FrameLayout {
    public int a;
    public boolean b;
    public final C2272261Dq1<InterfaceC2280151E6o> c;
    public WeakReference<View> d;
    public Disposable e;
    public final Lazy f;
    public final Lazy g;
    public int h;

    public final boolean LIZLLL() {
        return false;
    }

    public InterfaceC2276471Dwo<? extends Object, ? extends InterfaceC2280151E6o> getAdapter() {
        return null;
    }

    public final InterfaceC2280181E6r getExecutorCallback() {
        return null;
    }

    public final InterfaceC2280141E6n getNextTabExecutor() {
        return null;
    }

    public final void setExecutorCallback(InterfaceC2280181E6r interfaceC2280181E6r) {
    }

    public final void setNextTabExecutor(InterfaceC2280141E6n interfaceC2280141E6n) {
    }

    public final void LJFF() {
        getAdapter();
    }

    public final int getCurShowPos() {
        return this.a;
    }

    public final WeakReference<View> getDisplayView() {
        return this.d;
    }

    public final int getExpectAdapterCount() {
        return this.h;
    }

    public final boolean getFlipping() {
        return this.b;
    }

    public final Disposable getNextTabDisposable() {
        return this.e;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new C2280111E6k();
    }

    public InterfaceC2280201E6t getAnimController() {
        return (InterfaceC2280201E6t) this.f.getValue();
    }

    public View getCurDisplayView() {
        WeakReference<View> weakReference = this.d;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final InterfaceC1613490ryq<Object> getDataObserver() {
        return (InterfaceC1613490ryq) this.g.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LIZIZ();
        LIZ();
    }

    public final void LIZIZ() {
        Disposable disposable = this.e;
        if (disposable != null && (true ^ disposable.isDisposed())) {
            disposable.dispose();
        }
        this.e = null;
    }

    public final void LJ() {
        for (View view : UtilityKotlinExtentionsKt.LJII(this)) {
            LJI(view);
            view.clearAnimation();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
    }

    public final void LIZ() {
        Iterator<View> it = UtilityKotlinExtentionsKt.LJII(this).iterator();
        while (it.hasNext()) {
            try {
                it.next().clearAnimation();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.r.nav.use7.fli.co.bas104", "clealvieani1", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("BaseTabFlipper", e);
            }
        }
    }

    public void LIZJ() {
        View view;
        C2280111E6k c2280111E6kLIZ;
        WeakReference<View> weakReference = this.d;
        if (weakReference != null) {
            view = weakReference.get();
        } else {
            view = null;
        }
        getAdapter();
        this.h = 0;
        if (view == null || (c2280111E6kLIZ = C2280121E6l.LIZ(view)) == null || c2280111E6kLIZ.LIZIZ == null) {
            return;
        }
        LIZIZ();
        this.d = null;
        this.a = -1;
        LIZ();
        LJ();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C2280111E6k;
    }

    public final void setCurShowPos(int i) {
        this.a = i;
    }

    public final void setDisplayView(WeakReference<View> weakReference) {
        this.d = weakReference;
    }

    public final void setExpectAdapterCount(int i) {
        this.h = i;
    }

    public final void setFlipping(boolean z) {
        this.b = z;
    }

    public final void setNextTabDisposable(Disposable disposable) {
        this.e = disposable;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C2280111E6k(context, attributeSet);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C2280111E6k) {
            return new C2280111E6k((ViewGroup.MarginLayoutParams) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new C2280111E6k((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new ViewGroup.LayoutParams(layoutParams);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.r.nav.use7.fli.co.bas104", "com_bytedance_android_live_room_navi_userinfo_flipper_core_BaseTabFlipper_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(android.view.View r9) {
        /*
            r8 = this;
            X.1E6k r0 = X.C2280121E6l.LIZ(r9)
            if (r0 == 0) goto L57
            X.1E6o r6 = r0.LIZ
            if (r6 == 0) goto L57
            X.1Dq1<X.1E6o> r5 = r8.c
            r5.getClass()
            int r7 = r6.LIZIZ()
            android.view.View r0 = r6.getItemView()
            android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
            boolean r1 = r2 instanceof X.C2280111E6k
            r0 = 0
            if (r1 == 0) goto L28
            X.1E6k r2 = (X.C2280111E6k) r2
            if (r2 == 0) goto L28
            r2.LIZ = r0
            r2.LIZIZ = r0
        L28:
            int r0 = r5.LIZIZ
            r4 = 8
            r3 = 0
            if (r0 <= 0) goto L3c
            r1 = 0
        L30:
            kotlin.Pair<java.lang.Integer, T extends X.1E6o>[] r0 = r5.LIZ
            r0 = r0[r1]
            if (r0 == 0) goto L5d
            java.lang.Object r0 = r0.getSecond()
            if (r0 != r6) goto L5d
        L3c:
            int r0 = r5.LIZIZ
            if (r0 != 0) goto L57
        L40:
            kotlin.Pair<java.lang.Integer, T extends X.1E6o>[] r2 = r5.LIZ
            r0 = r2[r3]
            if (r0 != 0) goto L58
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            r1.<init>(r0, r6)
            r2[r3] = r1
            int r0 = r5.LIZIZ
            int r0 = r0 + 1
            r5.LIZIZ = r0
        L57:
            return
        L58:
            int r3 = r3 + 1
            if (r3 >= r4) goto L57
            goto L40
        L5d:
            int r1 = r1 + 1
            if (r1 >= r4) goto L40
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.room.navi.userinfo.flipper.core.BaseTabFlipper.LJI(android.view.View):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setAdapter(InterfaceC2276471Dwo<? extends Object, ? extends InterfaceC2280151E6o> interfaceC2276471Dwo) {
        if (!Intrinsics.areEqual((Object) null, interfaceC2276471Dwo)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
            C2272261Dq1<InterfaceC2280151E6o> c2272261Dq1 = this.c;
            c2272261Dq1.getClass();
            int i = 0;
            do {
                c2272261Dq1.LIZ[i] = 0;
                i++;
            } while (i < 8);
            c2272261Dq1.LIZIZ = 0;
            LIZIZ();
            this.d = null;
            this.a = -1;
            this.h = 0;
            if (interfaceC2276471Dwo == null) {
                return;
            }
            this.h = interfaceC2276471Dwo.getItemSize();
            if (this.b) {
                this.a = -1;
                this.b = true;
                if (!LIZLLL()) {
                    LJFF();
                    return;
                }
                return;
            }
            LJFF();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseTabFlipper(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTabFlipper(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = -1;
        this.b = true;
        this.c = new C2272261Dq1<>();
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(37));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 79));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0405d7});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.b = typedArrayObtainStyledAttributes.getBoolean(0, true);
    }
}
