package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.SimpleOnGestureListenerProxy;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pinch.ui.ImageCanvasView;
import com.ss.android.ugc.aweme.pinch.util.AnimationViewWrapper;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import t.TimonTransmit;

/* renamed from: X.0tTA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1670730tTA {
    public static final /* synthetic */ int LJJIIZ = 0;
    public final InterfaceC1670710tT8 LIZ;
    public Aweme LIZIZ;
    public View LIZJ;
    public View LIZLLL;
    public C1670740tTB LJ;
    public GestureDetector LJFF;
    public GestureDetector LJI;
    public VelocityTracker LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public float LJIIJ;
    public float LJIIJJI;
    public float LJIIL;
    public float LJIILIIL;
    public Float LJIILJJIL;
    public int LJIILL;
    public int LJIILLIIL;
    public boolean LJIIZILJ;
    public float LJIJ;
    public float LJIJI;
    public float LJIJJ;
    public float LJIJJLI;
    public boolean LJIL;
    public boolean LJJ;
    public boolean LJJI;
    public boolean LJJIFFI;
    public Function0<Integer> LJJII;
    public float LJJIII;
    public float LJJIIJ;
    public float LJJIIJZLJL;

    public InterfaceC1670710tT8 LJFF() {
        return this.LIZ;
    }

    public float LJI() {
        return this.LJIIJ;
    }

    public float LJII() {
        Float f = this.LJIILJJIL;
        if (f != null) {
            return f.floatValue();
        }
        return this.LJIIJJI;
    }

    public final void LIZJ() {
        C0ZR5 c0zr5;
        if (PlayerSettingCenter.isSurfaceViewEnableNewScrolling() && (this.LIZJ instanceof C0ZR5)) {
            if (PlayerLog.LIZ) {
                PlayerLog.LIZIZ("SurfaceView", "PinchScalePresenter.onPinchEnd, reclip the surfaceview within VideoPinchViewContainer");
            }
            View view = this.LIZJ;
            if ((view instanceof C0ZR5) && (c0zr5 = (C0ZR5) view) != null) {
                c0zr5.LIZIZ();
            }
        }
    }

    public final void LJIIJJI() {
        float xVelocity;
        float yVelocity;
        float xVelocity2;
        View view;
        if (!this.LJIIIIZZ && this.LJIL && !this.LJIIIZ) {
            VelocityTracker velocityTracker = this.LJII;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(1000);
            }
            VelocityTracker velocityTracker2 = this.LJII;
            float yVelocity2 = 0.0f;
            if (velocityTracker2 != null) {
                xVelocity = velocityTracker2.getXVelocity(0);
            } else {
                xVelocity = 0.0f;
            }
            VelocityTracker velocityTracker3 = this.LJII;
            if (velocityTracker3 != null) {
                yVelocity = velocityTracker3.getYVelocity(0);
            } else {
                yVelocity = 0.0f;
            }
            VelocityTracker velocityTracker4 = this.LJII;
            if (velocityTracker4 != null) {
                xVelocity2 = velocityTracker4.getXVelocity(1);
            } else {
                xVelocity2 = 0.0f;
            }
            VelocityTracker velocityTracker5 = this.LJII;
            if (velocityTracker5 != null) {
                yVelocity2 = velocityTracker5.getYVelocity(1);
            }
            LJFF().LJIIJJI(Math.max(Math.max(Math.abs(xVelocity), Math.abs(yVelocity)), Math.max(Math.abs(xVelocity2), Math.abs(yVelocity2))));
            this.LJIIIIZZ = true;
            if (!C1655760t51.LIZIZ.LIZIZ(this.LIZIZ) || !this.LJJI) {
                this.LJIJI = 1.0f;
                this.LJIJJ = 1.0f;
                this.LJIJJLI = 1.0f;
                this.LJIJ = 1.0f;
            }
            this.LJIIZILJ = false;
            if (this.LJJIFFI && (view = this.LIZJ) != null) {
                view.performHapticFeedback(0, 1);
            }
            if (PlayerSettingCenter.isSurfaceViewEnableNewScrolling() && (this.LIZJ instanceof C0ZR5)) {
                if (PlayerLog.LIZ) {
                    PlayerLog.LIZIZ("SurfaceView", "PinchScalePresenter.onPinchBegin, restore to clip the whole surfaceview");
                }
                View view2 = this.LIZJ;
                Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type com.ss.android.ugc.playerkit.videoview.DSurfaceView");
                ((C0ZR5) view2).LIZLLL();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIILL(View view) {
        if (view instanceof InterfaceC1670780tTF) {
            InterfaceC1670780tTF interfaceC1670780tTF = (InterfaceC1670780tTF) view;
            interfaceC1670780tTF.Qd(this.LJIIL, "PadPinchScalePresenter");
            interfaceC1670780tTF.Rd(this.LJIILIIL, "PadPinchScalePresenter");
        } else {
            if (view == 0) {
                return;
            }
            view.setTranslationX(this.LJIIL);
            view.setTranslationY(this.LJIILIIL);
        }
    }

    public C1670730tTA(InterfaceC1670710tT8 pinchScaleListener) {
        Intrinsics.checkNotNullParameter(pinchScaleListener, "pinchScaleListener");
        this.LIZ = pinchScaleListener;
        this.LJIILL = -1;
        this.LJIILLIIL = -1;
        this.LJIJ = 1.0f;
        this.LJIJI = 1.0f;
        this.LJIJJ = 1.0f;
        this.LJIJJLI = 1.0f;
        this.LJIL = true;
        this.LJJIFFI = true;
        this.LJJIII = 1.0f;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0tT9] */
    public final void LJIIIIZZ(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJFF = new GestureDetector(context, new SimpleOnGestureListenerProxy() { // from class: X.0tT6
            @Override // com.ss.android.SimpleOnGestureListenerProxy, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (motionEvent == null) {
                    return false;
                }
                return this.a.LJFF().LJIILIIL(motionEvent, e2, f2);
            }

            @Override // com.ss.android.SimpleOnGestureListenerProxy, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                float translationX;
                float translationX2;
                float translationY;
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (!this.a.LJIIIIZZ && e2.getPointerCount() == 2) {
                    this.a.LJIIJJI();
                }
                C1655760t51 c1655760t51 = C1655760t51.LIZIZ;
                if (c1655760t51.LIZIZ(this.a.LIZIZ)) {
                    if (e2.getPointerCount() > 2) {
                        return false;
                    }
                    C1670730tTA c1670730tTA = this.a;
                    if (!c1670730tTA.LJIIIIZZ && !c1670730tTA.LJJI) {
                        return false;
                    }
                    if (c1670730tTA.LJJI && e2.getPointerCount() == 2) {
                        return false;
                    }
                } else {
                    if (this.a.LJIIIIZZ && e2.getPointerCount() <= 2) {
                    }
                    return false;
                }
                if (Math.abs(f) <= 400.0f && Math.abs(f2) <= 400.0f) {
                    if (IPadCommonServiceDelegate.INSTANCE.isPad() && (Math.abs(f) > 150.0f || Math.abs(f2) > 150.0f)) {
                        return false;
                    }
                    boolean zLIZIZ = c1655760t51.LIZIZ(this.a.LIZIZ);
                    float translationY2 = 0.0f;
                    if (zLIZIZ) {
                        C1670730tTA c1670730tTA2 = this.a;
                        View view = c1670730tTA2.LIZJ;
                        if (view != null) {
                            translationX2 = view.getTranslationX();
                        } else {
                            translationX2 = 0.0f;
                        }
                        c1670730tTA2.LJIIL = translationX2 - f;
                        C1670730tTA c1670730tTA3 = this.a;
                        View view2 = c1670730tTA3.LIZJ;
                        if (view2 != null) {
                            translationY = view2.getTranslationY();
                        } else {
                            translationY = 0.0f;
                        }
                        c1670730tTA3.LJIILIIL = translationY - f2;
                    } else {
                        C1670730tTA c1670730tTA4 = this.a;
                        c1670730tTA4.LJIIL -= f;
                        c1670730tTA4.LJIILIIL -= f2;
                    }
                    this.a.getClass();
                    this.a.getClass();
                    View view3 = this.a.LIZJ;
                    if (view3 != null) {
                        translationX = view3.getTranslationX();
                    } else {
                        translationX = 0.0f;
                    }
                    View view4 = this.a.LIZJ;
                    if (view4 != null) {
                        translationY2 = view4.getTranslationY();
                    }
                    if (Math.abs(this.a.LJIIL - translationX) < 4.0f && Math.abs(this.a.LJIILIIL - translationY2) < 4.0f) {
                        return false;
                    }
                    C1670730tTA c1670730tTA5 = this.a;
                    c1670730tTA5.LJIILL(c1670730tTA5.LIZJ);
                    c1670730tTA5.LJIILL(c1670730tTA5.LIZLLL);
                    return true;
                }
                return false;
            }
        });
        this.LJI = new GestureDetector(context, new SimpleOnGestureListenerProxy() { // from class: X.0tT7
            @Override // com.ss.android.SimpleOnGestureListenerProxy, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (motionEvent == null) {
                    return false;
                }
                return this.a.LJFF().LJIILIIL(motionEvent, e2, f2);
            }
        });
        C1670740tTB c1670740tTB = new C1670740tTB(context, new InterfaceC1670770tTE() { // from class: X.0tT9
            @Override // X.InterfaceC1670770tTE
            public final void LIZIZ() {
                this.LIZ.LJFF().LIZIZ();
                this.LIZ.LJIIJJI();
            }

            @Override // X.InterfaceC1670770tTE
            public final void LIZJ() {
                float pivotX;
                View view;
                this.LIZ.LJFF().LIZJ();
                if (C1655760t51.LIZIZ.LIZIZ(this.LIZ.LIZIZ)) {
                    C1670730tTA c1670730tTA = this.LIZ;
                    if (c1670730tTA.LJJI && (view = c1670730tTA.LIZJ) != null) {
                        c1670730tTA.LIZIZ(view, c1670730tTA.LIZLLL);
                    }
                }
                C1670730tTA c1670730tTA2 = this.LIZ;
                c1670730tTA2.LJJIII = c1670730tTA2.LJIJ;
                View view2 = c1670730tTA2.LIZJ;
                float pivotY = 0.0f;
                if (view2 != null) {
                    pivotX = view2.getPivotX();
                } else {
                    pivotX = 0.0f;
                }
                c1670730tTA2.LJJIIJ = pivotX;
                C1670730tTA c1670730tTA3 = this.LIZ;
                View view3 = c1670730tTA3.LIZJ;
                if (view3 != null) {
                    pivotY = view3.getPivotY();
                }
                c1670730tTA3.LJJIIJZLJL = pivotY;
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x003f  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0048  */
            /* JADX WARN: Removed duplicated region for block: B:30:0x00a2  */
            @Override // X.InterfaceC1670770tTE
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LIZ(X.C1670740tTB r11) {
                /*
                    r10 = this;
                    X.0tTA r4 = r10.LIZ
                    android.view.View r0 = r4.LIZJ
                    r3 = 1
                    if (r0 == 0) goto L8a
                    float r5 = r4.LJIJI
                    boolean r0 = r11.LIZ()
                    r9 = 1065353216(0x3f800000, float:1.0)
                    r8 = 1056964608(0x3f000000, float:0.5)
                    r7 = 0
                    if (r0 == 0) goto L98
                    boolean r0 = r11.LJIILL
                    if (r0 == 0) goto L8e
                    float r1 = r11.LJFF
                    float r0 = r11.LJI
                    int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                    if (r0 < 0) goto L96
                L20:
                    r6 = 0
                L21:
                    float r1 = r11.LJFF
                    float r0 = r11.LJI
                    float r1 = r1 / r0
                    float r0 = r9 - r1
                    float r2 = java.lang.Math.abs(r0)
                    float r2 = r2 * r8
                    float r0 = r11.LJI
                    int r0 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
                    if (r0 <= 0) goto La2
                    if (r6 == 0) goto L8b
                    float r2 = r2 + r9
                L36:
                    float r5 = r5 * r2
                    r4.LJIJI = r5
                    float r0 = r4.LJIJ
                    int r0 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
                    if (r0 >= 0) goto L41
                    r4.LJIIZILJ = r3
                L41:
                    int r0 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
                    r2 = 1050253722(0x3e99999a, float:0.3)
                    if (r0 >= 0) goto L52
                    float r1 = r5 * r5
                    float r1 = r1 * r8
                    r0 = 1041865114(0x3e19999a, float:0.15)
                    float r5 = r5 * r0
                    float r1 = r1 + r5
                    float r5 = r1 + r2
                L52:
                    r4.LJIJ = r5
                    r0 = 1148829696(0x4479c000, float:999.0)
                    float r0 = java.lang.Math.min(r5, r0)
                    r4.LJIJ = r0
                    float r1 = java.lang.Math.max(r0, r2)
                    r4.LJIJ = r1
                    float r0 = r4.LJIJJ
                    float r0 = java.lang.Math.max(r0, r1)
                    r4.LJIJJ = r0
                    float r1 = r4.LJIJJLI
                    float r0 = r4.LJIJ
                    float r0 = java.lang.Math.min(r1, r0)
                    r4.LJIJJLI = r0
                    float r2 = r11.LIZIZ
                    float r1 = r11.LIZJ
                    android.view.View r0 = r4.LIZJ
                    r4.LJIILJJIL(r2, r1, r0)
                    android.view.View r0 = r4.LIZLLL
                    r4.LJIILJJIL(r2, r1, r0)
                    X.0tT8 r0 = r4.LJFF()
                    r0.LJ()
                L8a:
                    return r3
                L8b:
                    float r2 = r9 - r2
                    goto L36
                L8e:
                    float r1 = r11.LJFF
                    float r0 = r11.LJI
                    int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                    if (r0 <= 0) goto L20
                L96:
                    r6 = 1
                    goto L21
                L98:
                    float r1 = r11.LJI
                    int r0 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
                    if (r0 <= 0) goto La2
                    float r2 = r11.LJFF
                    float r2 = r2 / r1
                    goto L36
                La2:
                    r2 = 1065353216(0x3f800000, float:1.0)
                    goto L36
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1670720tT9.LIZ(X.0tTB):boolean");
            }
        });
        c1670740tTB.LIZLLL = false;
        this.LJ = c1670740tTB;
    }

    public final void LJIIIZ(View view) {
        float translationX;
        this.LIZJ = view;
        float translationY = 0.0f;
        if (view != null) {
            translationX = view.getTranslationX();
        } else {
            translationX = 0.0f;
        }
        this.LJIIL = translationX;
        View view2 = this.LIZJ;
        if (view2 != null) {
            translationY = view2.getTranslationY();
        }
        this.LJIILIIL = translationY;
        this.LJIIJ = this.LJIIL;
        this.LJIIJJI = translationY;
        this.LJIILJJIL = Float.valueOf(translationY);
        this.LJIILL = -1;
        this.LJIILLIIL = -1;
    }

    public final void LJIIL(boolean z) {
        if (!z) {
            View view = this.LIZJ;
            if (view != null) {
                view.setTranslationX(LJI());
                view.setTranslationY(LJII());
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
                view.setPivotX(view.getWidth() / 2.0f);
                view.setPivotY(view.getHeight() / 2.0f);
            }
            View view2 = this.LIZLLL;
            if (view2 != null) {
                view2.setTranslationX(0.0f);
                view2.setTranslationY(0.0f);
                view2.setScaleX(1.0f);
                view2.setScaleY(1.0f);
                view2.setPivotX(view2.getWidth() / 2.0f);
                view2.setPivotY(view2.getHeight() / 2.0f);
            }
        } else {
            View view3 = this.LIZJ;
            if (view3 != null) {
                ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view3, PropertyValuesHolder.ofFloat("translationX", LJI()), PropertyValuesHolder.ofFloat("translationY", LJII()), PropertyValuesHolder.ofFloat("scaleX", 1.0f), PropertyValuesHolder.ofFloat("scaleY", 1.0f), PropertyValuesHolder.ofFloat("pivotX", view3.getWidth() / 2.0f), PropertyValuesHolder.ofFloat("pivotY", view3.getHeight() / 2.0f));
                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "ofPropertyValuesHolder(...)");
                objectAnimatorOfPropertyValuesHolder.setDuration(200L);
                objectAnimatorOfPropertyValuesHolder.start();
            }
            View view4 = this.LIZLLL;
            if (view4 != null) {
                ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(view4, PropertyValuesHolder.ofFloat("translationX", 0.0f), PropertyValuesHolder.ofFloat("translationY", 0.0f), PropertyValuesHolder.ofFloat("scaleX", 1.0f), PropertyValuesHolder.ofFloat("scaleY", 1.0f), PropertyValuesHolder.ofFloat("pivotX", view4.getWidth() / 2.0f), PropertyValuesHolder.ofFloat("pivotY", view4.getHeight() / 2.0f));
                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder2, "ofPropertyValuesHolder(...)");
                objectAnimatorOfPropertyValuesHolder2.setDuration(200L);
                objectAnimatorOfPropertyValuesHolder2.start();
            }
        }
        if (C1655760t51.LIZIZ.LIZJ()) {
            this.LJIJI = 1.0f;
            this.LJIJ = 1.0f;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x016a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(android.view.MotionEvent r18) {
        /*
            Method dump skipped, instructions count: 638
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1670730tTA.LIZLLL(android.view.MotionEvent):void");
    }

    public final void LIZIZ(View view, View view2) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        if (view.getLeft() + ((view.getWidth() - view.getPivotX()) * view.getScaleX()) + view.getTranslationX() + view.getPivotX() < ScreenUtils.getScreenWidth(view.getContext())) {
            translationX = ScreenUtils.getScreenWidth(view.getContext()) - ((view.getLeft() + ((view.getWidth() - view.getPivotX()) * view.getScaleX())) + view.getPivotX());
        } else {
            float f = 0;
            if (view.getLeft() + ((f - view.getPivotX()) * view.getScaleX()) + view.getTranslationX() + view.getPivotX() > 0.0f) {
                translationX = 0.0f - ((view.getLeft() + ((f - view.getPivotX()) * view.getScaleX())) + view.getPivotX());
            }
        }
        if (view.getHeight() * view.getScaleY() < ScreenUtils.getScreenHeight(view.getContext()) && (rect.top > 0 || rect.bottom < ScreenUtils.getScreenHeight(view.getContext()))) {
            LJIILIIL(this.LJIJ, translationX, 0.0f, translationX, 0.0f);
        } else {
            float f2 = 0;
            if (view.getTop() + ((f2 - view.getPivotY()) * view.getScaleY()) + view.getTranslationY() + view.getPivotY() > 0.0f) {
                translationY = 0.0f - ((view.getTop() + ((f2 - view.getPivotY()) * view.getScaleY())) + view.getPivotY());
            } else if (view.getTop() + ((view.getHeight() - view.getPivotY()) * view.getScaleY()) + view.getTranslationY() + view.getPivotY() < ScreenUtils.getScreenHeight(view.getContext())) {
                translationY = ScreenUtils.getScreenHeight(view.getContext()) - ((view.getTop() + ((view.getHeight() - view.getPivotY()) * view.getScaleY())) + view.getPivotY());
            }
            if (translationX != view.getTranslationX() || translationY != view.getTranslationY()) {
                LIZ(view, view2, translationX, translationY);
            }
        }
        if (rect.right < 0 || rect.left > ScreenUtils.getScreenWidth(view.getContext()) || rect.bottom < 0 || rect.top > ScreenUtils.getScreenHeight(view.getContext())) {
            LJIILIIL(this.LJIJ, LJI(), LJII(), 0.0f, 0.0f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIILJJIL(float f, float f2, View view) {
        Integer numInvoke;
        if (view != 0) {
            if (view instanceof InterfaceC1670780tTF) {
                InterfaceC1670780tTF interfaceC1670780tTF = (InterfaceC1670780tTF) view;
                interfaceC1670780tTF.Md(this.LJIJ, "PadPinchScalePresenter");
                interfaceC1670780tTF.Ld(this.LJIJ, "PadPinchScalePresenter");
            } else {
                view.setScaleX(this.LJIJ);
                view.setScaleY(this.LJIJ);
            }
            if (C1655760t51.LIZIZ.LIZJ() && this.LJJI && this.LJIJ > 1.0f) {
                float f3 = 1;
                view.setPivotX(((((((((this.LJJIIJ * (this.LJJIII - f3)) + f) - view.getTranslationX()) - view.getLeft()) * (this.LJIJ / this.LJJIII)) - f) + view.getTranslationX()) + view.getLeft()) / (this.LJIJ - f3));
                view.setPivotY(((((((((this.LJJIIJZLJL * (this.LJJIII - f3)) + f2) - view.getTranslationY()) - view.getTop()) * (this.LJIJ / this.LJJIII)) - f2) + view.getTranslationY()) + view.getTop()) / (this.LJIJ - f3));
                this.LJJIII = this.LJIJ;
                this.LJJIIJ = view.getPivotX();
                this.LJJIIJZLJL = view.getPivotY();
                return;
            }
            view.setPivotX(((f - view.getTranslationX()) + this.LJIIJ) - view.getLeft());
            float translationY = ((f2 - view.getTranslationY()) + this.LJIIJJI) - view.getTop();
            Function0<Integer> function0 = this.LJJII;
            if (function0 != null) {
                numInvoke = function0.invoke();
            } else {
                numInvoke = null;
            }
            view.setPivotY(translationY + C0G0D.LJI(numInvoke));
        }
    }

    public final void LJIIJ(ImageCanvasView imageCanvasView, Integer num, Integer num2, Float f) {
        int iIntValue;
        LJIIIZ(imageCanvasView);
        if (f == null) {
            f = Float.valueOf(this.LJIIJJI);
        }
        this.LJIILJJIL = f;
        int iIntValue2 = -1;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        this.LJIILL = iIntValue;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        }
        this.LJIILLIIL = iIntValue2;
    }

    public static void LIZ(View view, View view2, float f, float f2) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", view.getTranslationX(), f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationY", view.getTranslationY(), f2);
        objectAnimatorOfFloat.setDuration(100L);
        objectAnimatorOfFloat2.setDuration(100L);
        objectAnimatorOfFloat.start();
        objectAnimatorOfFloat2.start();
        if (view2 != null) {
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view2, "translationX", view2.getTranslationX(), f);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view2, "translationY", view2.getTranslationY(), f2);
            objectAnimatorOfFloat3.setDuration(100L);
            objectAnimatorOfFloat4.setDuration(100L);
            objectAnimatorOfFloat3.start();
            objectAnimatorOfFloat4.start();
        }
    }

    public final Animator LJ(View view, float f, float f2, int i, int i2) {
        PropertyValuesHolder[] propertyValuesHolderArr = {PropertyValuesHolder.ofFloat("translationX", view.getTranslationX(), f), PropertyValuesHolder.ofFloat("translationY", view.getTranslationY(), f2), PropertyValuesHolder.ofFloat("scaleX", view.getScaleX(), 1.0f), PropertyValuesHolder.ofFloat("scaleY", view.getScaleY(), 1.0f), PropertyValuesHolder.ofFloat("pivotX", view.getPivotX(), view.getWidth() / 2.0f), PropertyValuesHolder.ofFloat("pivotY", view.getPivotY(), view.getHeight() / 2.0f)};
        if (i > 0 && i2 > 0) {
            PropertyValuesHolder propertyValuesHolderOfInt = PropertyValuesHolder.ofInt("width", view.getWidth(), this.LJIILL);
            PropertyValuesHolder propertyValuesHolderOfInt2 = PropertyValuesHolder.ofInt("height", view.getHeight(), this.LJIILLIIL);
            AnimationViewWrapper animationViewWrapper = new AnimationViewWrapper(view);
            SpreadBuilder spreadBuilder = new SpreadBuilder(3);
            spreadBuilder.addSpread(propertyValuesHolderArr);
            spreadBuilder.add(propertyValuesHolderOfInt);
            spreadBuilder.add(propertyValuesHolderOfInt2);
            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(animationViewWrapper, (PropertyValuesHolder[]) spreadBuilder.toArray(new PropertyValuesHolder[spreadBuilder.size()]));
            Intrinsics.checkNotNull(objectAnimatorOfPropertyValuesHolder);
            return objectAnimatorOfPropertyValuesHolder;
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(view, (PropertyValuesHolder[]) Arrays.copyOf(propertyValuesHolderArr, 6));
        Intrinsics.checkNotNull(objectAnimatorOfPropertyValuesHolder2);
        return objectAnimatorOfPropertyValuesHolder2;
    }

    public final void LJIILIIL(float f, float f2, float f3, float f4, float f5) {
        final View view = this.LIZJ;
        if (view != null) {
            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat("translationX", f2), PropertyValuesHolder.ofFloat("translationY", f3), PropertyValuesHolder.ofFloat("scaleX", f), PropertyValuesHolder.ofFloat("scaleY", f), PropertyValuesHolder.ofFloat("pivotX", view.getWidth() / 2.0f), PropertyValuesHolder.ofFloat("pivotY", view.getHeight() / 2.0f));
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "ofPropertyValuesHolder(...)");
            objectAnimatorOfPropertyValuesHolder.setDuration(100L);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfPropertyValuesHolder, new AnimatorListenerAdapter() { // from class: X.0tLh
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    C1670730tTA c1670730tTA = this.a;
                    View view2 = view;
                    View view3 = c1670730tTA.LIZLLL;
                    view2.getGlobalVisibleRect(new Rect());
                    float translationX = view2.getTranslationX();
                    float translationY = view2.getTranslationY();
                    if (view2.getLeft() + ((view2.getWidth() - view2.getPivotX()) * view2.getScaleX()) + view2.getTranslationX() + view2.getPivotX() < ScreenUtils.getScreenWidth(view2.getContext())) {
                        translationX = ScreenUtils.getScreenWidth(view2.getContext()) - ((view2.getLeft() + ((view2.getWidth() - view2.getPivotX()) * view2.getScaleX())) + view2.getPivotX());
                    } else {
                        float f6 = 0;
                        if (view2.getLeft() + ((f6 - view2.getPivotX()) * view2.getScaleX()) + view2.getTranslationX() + view2.getPivotX() > 0.0f) {
                            translationX = 0.0f - ((view2.getLeft() + ((f6 - view2.getPivotX()) * view2.getScaleX())) + view2.getPivotX());
                        }
                    }
                    if (translationX == view2.getTranslationX() && translationY == view2.getTranslationY()) {
                        return;
                    }
                    C1670730tTA.LIZ(view2, view3, translationX, translationY);
                }
            });
            objectAnimatorOfPropertyValuesHolder.start();
        }
        View view2 = this.LIZLLL;
        if (view2 != null) {
            ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(view2, PropertyValuesHolder.ofFloat("translationX", f4), PropertyValuesHolder.ofFloat("translationY", f5), PropertyValuesHolder.ofFloat("scaleX", f), PropertyValuesHolder.ofFloat("scaleY", f), PropertyValuesHolder.ofFloat("pivotX", view2.getWidth() / 2.0f), PropertyValuesHolder.ofFloat("pivotY", view2.getWidth() / 2.0f));
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder2, "ofPropertyValuesHolder(...)");
            objectAnimatorOfPropertyValuesHolder2.setDuration(100L);
            objectAnimatorOfPropertyValuesHolder2.start();
        }
        this.LJIJI = f;
        this.LJIJ = f;
        if (this.LIZJ != null) {
            this.LJJIII = f;
            this.LJJIIJ = r1.getWidth() / 2.0f;
            this.LJJIIJZLJL = r1.getHeight() / 2.0f;
        }
    }
}
