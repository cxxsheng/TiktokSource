package X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendFeedNewEntryExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendNewEntryLongPressDragExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendPreRenderAb;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.pendant.config.FloatStaySide;
import com.ss.android.ugc.pendant.pendant_optimize.block.BlockType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fQE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1130750fQE extends FrameLayout implements InterfaceC1130900fQT {
    public boolean A;
    public boolean B;
    public float a;
    public float b;
    public float c;
    public float d;
    public int e;
    public float f;
    public float g;
    public float h;
    public float i;
    public InterfaceC1130790fQI j;
    public InterfaceC1130790fQI k;
    public InterfaceC1130770fQG l;

    /* renamed from: m, reason: collision with root package name */
    public long f2946m;
    public boolean n;
    public InterfaceC303530BoK o;
    public boolean p;
    public boolean q;
    public float r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f2947t;
    public float u;
    public float v;
    public boolean w;
    public FloatStaySide x;
    public boolean y;
    public boolean z;

    public <T extends InterfaceC1133400fUV> T LJIILIIL(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return null;
    }

    public <T extends InterfaceC1133400fUV> T LJJ(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return null;
    }

    public <T extends AbstractC1130440fPj> T LJJLIIJ(String tag, BlockType blockType, Function2<? super ViewGroup, ? super InterfaceC1136760fZv, ? extends T> function2, boolean z) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(blockType, "blockType");
        return null;
    }

    public void LLZLLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public boolean LLZZ(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return false;
    }

    public final int getAdditionalHeight() {
        return 0;
    }

    public View getView() {
        return this;
    }

    public void release() {
    }

    public void setOnContentClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    public boolean getAutoAdsorption() {
        return this.y;
    }

    public float getBottomMargin() {
        return this.i;
    }

    public boolean getCanDrag() {
        return this.w;
    }

    public final float getDownRawX() {
        return this.c;
    }

    public final float getDownRawY() {
        return this.d;
    }

    public boolean getEnableDragX() {
        return this.z;
    }

    public boolean getEnableVibrate() {
        return this.A;
    }

    public final float getFinalX() {
        return this.u;
    }

    public final float getFinalY() {
        return this.v;
    }

    public boolean getFreeDragX() {
        return this.B;
    }

    public final boolean getInterceptDownEvent() {
        return this.f2947t;
    }

    public final InterfaceC1130770fQG getMOnActionMoveListener() {
        return this.l;
    }

    public final InterfaceC1130790fQI getMOnDragUpListener() {
        return this.j;
    }

    public final InterfaceC1130790fQI getMOnManualDragUpListener() {
        return this.k;
    }

    public final int getMTouchSlop() {
        return this.e;
    }

    public final boolean getStayOnRight() {
        return this.s;
    }

    public FloatStaySide getStaySide() {
        return this.x;
    }

    public final float getStaySideAutoXOffset() {
        return this.r;
    }

    public float getTopMargin() {
        return this.g;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC303530BoK interfaceC303530BoK = this.o;
        if (interfaceC303530BoK != null) {
            interfaceC303530BoK.LIZIZ(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC303530BoK interfaceC303530BoK = this.o;
        if (interfaceC303530BoK != null) {
            interfaceC303530BoK.LIZ(this);
        }
    }

    public boolean LLZZJLIL() {
        String strCurrentShowTab;
        C2RecommendPreRenderAb.LIZ.getClass();
        if (C2RecommendPreRenderAb.LIZ() && C2RecommendFeedNewEntryExp.LJFF() && C2RecommendNewEntryLongPressDragExp.LIZJ() && C1516505pw.LIZ()) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                strCurrentShowTab = topTabAbility.currentShowTab();
            } else {
                strCurrentShowTab = null;
            }
            if (Intrinsics.areEqual(strCurrentShowTab, "homepage_hot_container")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void setAutoAdsorption(boolean z) {
        this.y = z;
    }

    public void setCanDrag(boolean z) {
        this.w = z;
    }

    public final void setDownRawX(float f) {
        this.c = f;
    }

    public final void setDownRawY(float f) {
        this.d = f;
    }

    public final void setDrag(boolean z) {
        this.n = z;
    }

    public void setEnableDragX(boolean z) {
        this.z = z;
    }

    public void setEnableVibrate(boolean z) {
        this.A = z;
    }

    public final void setFinalX(float f) {
        this.u = f;
    }

    public final void setFinalY(float f) {
        this.v = f;
    }

    public void setFreeDragX(boolean z) {
        this.B = z;
    }

    public final void setInterceptDownEvent(boolean z) {
        this.f2947t = z;
    }

    public final void setMOnActionMoveListener(InterfaceC1130770fQG interfaceC1130770fQG) {
        this.l = interfaceC1130770fQG;
    }

    public final void setMOnDragUpListener(InterfaceC1130790fQI interfaceC1130790fQI) {
        this.j = interfaceC1130790fQI;
    }

    public final void setMOnManualDragUpListener(InterfaceC1130790fQI interfaceC1130790fQI) {
        this.k = interfaceC1130790fQI;
    }

    public final void setMTouchSlop(int i) {
        this.e = i;
    }

    @Override // X.InterfaceC1130900fQT
    public void setOnMoveListener(InterfaceC1130770fQG interfaceC1130770fQG) {
        this.l = interfaceC1130770fQG;
    }

    public final void setStayOnRight(boolean z) {
        this.s = z;
    }

    public final void setStaySideAutoXOffset(float f) {
        this.r = f;
    }

    public final void setUserDrag(boolean z) {
        this.p = z;
    }

    @Override // android.view.View
    public void setX(float f) {
        super.setX(f);
    }

    @Override // android.view.View
    public void setY(float f) {
        super.setY(f);
    }

    public final void LLLIIL(C1130840fQN listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.o = listener;
    }

    @Override // X.InterfaceC1130900fQT
    public void setOnDragUpListener(InterfaceC1130790fQI listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.j = listener;
    }

    @Override // X.InterfaceC1130900fQT
    public void setOnManaulDragUpListener(InterfaceC1130790fQI listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.k = listener;
    }

    public void setStaySide(FloatStaySide floatStaySide) {
        Intrinsics.checkNotNullParameter(floatStaySide, "<set-?>");
        this.x = floatStaySide;
    }

    public void LLZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = ViewConfiguration.get(context).getScaledTouchSlop();
        LLZLLLL(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1130750fQE(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.x = FloatStaySide.SideLeft;
        this.y = true;
        this.z = true;
        this.A = true;
        LLZ(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0043  */
    @Override // X.InterfaceC1130900fQT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJLJ(boolean r7) {
        /*
            r6 = this;
            android.view.ViewParent r0 = r6.getParent()
            if (r0 == 0) goto L45
            if (r7 == 0) goto L45
            android.view.ViewParent r1 = r6.getParent()
            java.lang.String r0 = "null cannot be cast to non-null type android.view.View"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            android.view.View r1 = (android.view.View) r1
            int r5 = r1.getWidth()
        L17:
            float r4 = r6.getX()
            com.ss.android.ugc.pendant.config.FloatStaySide r0 = r6.getStaySide()
            int[] r1 = X.C1129810fOi.LIZ
            int r0 = r0.ordinal()
            r3 = r1[r0]
            r2 = 1
            if (r3 == r2) goto L43
            r1 = 2
            if (r3 == r1) goto L40
            r0 = 3
            if (r3 != r0) goto L4e
            int r0 = r6.getWidth()
            int r0 = r0 / r1
            float r0 = (float) r0
            float r4 = r4 + r0
            float r0 = r6.r
            float r4 = r4 - r0
            int r5 = r5 / r1
            float r0 = (float) r5
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 <= 0) goto L43
        L40:
            r6.s = r2
            return r2
        L43:
            r2 = 0
            goto L40
        L45:
            android.content.Context r0 = r6.getContext()
            int r5 = com.bytedance.common.utility.UIUtils.getScreenWidth(r0)
            goto L17
        L4e:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1130750fQE.LJJLJ(boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0099  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r1 = r7.getActionMasked()
            r3 = 1
            if (r1 == r3) goto L99
            r0 = 2
            if (r1 == r0) goto L22
            r0 = 3
            if (r1 == r0) goto L99
        L12:
            boolean r3 = super.onTouchEvent(r7)
        L16:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            if (r0 == 0) goto Ld8
            boolean r5 = r0.booleanValue()
            goto Lb9
        L22:
            boolean r0 = r6.getCanDrag()
            if (r0 == 0) goto L16
            boolean r0 = r6.f2947t
            if (r0 != 0) goto L16
            android.view.ViewParent r2 = r6.getParent()
            java.lang.String r0 = "null cannot be cast to non-null type android.view.View"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            android.view.View r2 = (android.view.View) r2
            int r1 = r2.getWidth()
            int r4 = r2.getHeight()
            float r3 = r7.getRawX()
            float r0 = r6.a
            float r3 = r3 + r0
            boolean r0 = r6.getFreeDragX()
            if (r0 != 0) goto L5f
            float r0 = r6.f
            float r2 = java.lang.Math.max(r3, r0)
            int r0 = r6.getWidth()
            int r1 = r1 - r0
            float r1 = (float) r1
            float r0 = r6.h
            float r1 = r1 - r0
            float r3 = java.lang.Math.min(r2, r1)
        L5f:
            float r1 = r7.getRawY()
            float r0 = r6.b
            float r1 = r1 + r0
            float r0 = r6.g
            float r1 = java.lang.Math.max(r1, r0)
            r0 = 0
            float r2 = java.lang.Math.max(r0, r1)
            int r0 = r6.getHeight()
            int r4 = r4 - r0
            float r1 = (float) r4
            int r0 = r6.getAdditionalHeight()
            float r0 = (float) r0
            float r1 = r1 - r0
            float r0 = r6.i
            float r1 = r1 - r0
            float r1 = java.lang.Math.min(r2, r1)
            boolean r0 = r6.n
            if (r0 == 0) goto L94
            boolean r0 = r6.getEnableDragX()
            if (r0 == 0) goto L91
            r6.setX(r3)
        L91:
            r6.setY(r1)
        L94:
            r6.LLLLL(r3, r1, r7, r6)
            goto L12
        L99:
            boolean r0 = r6.f2947t
            if (r0 != 0) goto L16
            android.view.ViewParent r0 = r6.getParent()
            r1 = 0
            r0.requestDisallowInterceptTouchEvent(r1)
            boolean r0 = r6.n
            if (r0 == 0) goto L12
            r6.LLLLLIL(r1, r6, r7)
            X.0fQI r2 = r6.k
            if (r2 == 0) goto L16
            float r1 = r6.u
            float r0 = r6.v
            r2.LIZLLL(r1, r0, r6)
            goto L16
        Lb9:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lcb
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lcb
            if (r0 == 0) goto Ld7
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lcb
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lcb
            if (r0 == 0) goto Ld7
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> Lcb
            return r5
        Lcb:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.pen.v.ba.FloatViewLinearLayout"
            java.lang.String r0 = "com_ss_android_ugc_pendant_base_view_base_FloatViewLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Ld7:
            return r5
        Ld8:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1130750fQE.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x009c  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1130750fQE.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    public void LIZLLL(float f, float f2) {
        LLZZZZ(f, f2);
    }

    @Override // X.InterfaceC1130900fQT
    public final void LLLFF(float f, float f2) {
        LLZZZZ(f, f2);
    }

    @Override // X.InterfaceC1130900fQT
    public final void LJJJZ(float f, float f2) {
        LLLLJ(f, f2, CameraPositionSearchWaitTime.DEFAULT);
    }

    public final void LLZZZZ(float f, float f2) {
        setX(f);
        setY(f2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1130750fQE(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.x = FloatStaySide.SideLeft;
        this.y = true;
        this.z = true;
        this.A = true;
        LLZ(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1130750fQE(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.x = FloatStaySide.SideLeft;
        this.y = true;
        this.z = true;
        this.A = true;
        LLZ(context);
    }

    public final void LLLLJ(float f, float f2, int i) {
        View view;
        float width;
        float height;
        Object parent = getParent();
        if ((parent instanceof View) && (view = (View) parent) != null) {
            if ((view.getWidth() - getWidth()) - f < this.h) {
                width = (view.getWidth() - this.h) - getWidth();
            } else {
                width = f;
            }
            float f3 = this.f;
            if (f < f3) {
                width = f3;
            }
            if (((view.getHeight() - getHeight()) - getAdditionalHeight()) - f2 < this.i) {
                height = ((view.getHeight() - this.i) - getHeight()) - getAdditionalHeight();
            } else {
                height = f2;
            }
            float f4 = this.g;
            if (f2 < f4) {
                height = f4;
            }
            if (i <= 0) {
                if (getEnableDragX()) {
                    setX(width);
                }
                setY(height);
                return;
            }
            LLZZLLIL(this, width, height, i, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0191  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean LLLLLIL(final boolean r10, final android.view.View r11, final android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 443
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1130750fQE.LLLLLIL(boolean, android.view.View, android.view.MotionEvent):boolean");
    }

    public final void LLZZZIL(float f, float f2, float f3, float f4) {
        this.f = f;
        this.g = f2;
        this.h = f3;
        this.i = f4;
        LLLLJ(getX(), getY(), 0);
    }

    public final void LLLLL(float f, float f2, MotionEvent event, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(event, "event");
        if (Math.abs(this.c - event.getRawX()) <= this.e && Math.abs(this.d - event.getRawY()) <= this.e) {
            return;
        }
        if (!this.n) {
            if (getEnableVibrate()) {
                Object systemService = AppContextManager.INSTANCE.getApplicationContext().getSystemService("vibrator");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
                ((Vibrator) systemService).vibrate(50L);
            }
            this.n = true;
            this.p = true;
            setAlpha(0.5f);
        }
        InterfaceC1130770fQG interfaceC1130770fQG = this.l;
        if (interfaceC1130770fQG != null) {
            interfaceC1130770fQG.LJJIJL(f, view);
        }
    }

    public static void LLZZLLIL(final View view, float f, float f2, int i, final Function0 function0) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.animate().x(f).y(f2).setInterpolator(new DecelerateInterpolator()).setDuration(i).setUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0fQH
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }
        }).setListener(new Animator.AnimatorListener() { // from class: X.03ZG
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
                view.animate().setListener(null);
            }
        }).start();
    }
}
