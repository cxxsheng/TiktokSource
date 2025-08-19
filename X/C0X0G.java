package X;

import Y.AComparatorS803S0100000_20;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.SeekBar;
import androidx.appcompat.widget.AppCompatSeekBar;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Iterator;
import java.util.TreeSet;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS433S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0X0G, reason: invalid class name */
/* loaded from: classes14.dex */
public class C0X0G extends AppCompatSeekBar {
    public C0X0H a;
    public float b;
    public float c;
    public int d;
    public int e;
    public boolean f;
    public boolean g;
    public final TreeSet<C0X0I> h;
    public Function2<? super MotionEvent, ? super Float, Integer> i;
    public boolean j;
    public float k;

    public final boolean getAnchor() {
        return this.g;
    }

    public final TreeSet<C0X0I> getDrawers() {
        return this.h;
    }

    public final Function2<MotionEvent, Float, Integer> getMapper() {
        return this.i;
    }

    public final int getScaledTouchSlop() {
        return this.d;
    }

    public final int getTriggerCancellationMinHeight() {
        return this.e;
    }

    private final boolean getEndOutOfArea() {
        boolean z = this.f;
        this.f = false;
        return z;
    }

    private final float getScale() {
        int max = getMax();
        if (max > 0) {
            return getProgress() / max;
        }
        return 0.0f;
    }

    public final void setAnchor(boolean z) {
        this.g = z;
    }

    public final void setMapper(Function2<? super MotionEvent, ? super Float, Integer> function2) {
        this.i = function2;
    }

    public final void setScaledTouchSlop(int i) {
        this.d = i;
    }

    @Override // android.widget.AbsSeekBar
    public void setThumb(Drawable drawable) {
        super.setThumb(drawable);
    }

    public final void setTriggerCancellationMinHeight(int i) {
        this.e = i;
    }

    public final void setOnSeekBarChangeListener(C0X0H l) {
        Intrinsics.checkNotNullParameter(l, "l");
        super.setOnSeekBarChangeListener((SeekBar.OnSeekBarChangeListener) l);
        this.a = l;
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        Iterator<C0X0I> it = this.h.iterator();
        while (it.hasNext()) {
            C0X0I next = it.next();
            if (next.LIZ()) {
                canvas.save();
                next.LIZIZ();
                canvas.restore();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.view.MotionEvent r5) {
        /*
            r4 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            float r0 = r5.getX()
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L5a
            float r0 = r5.getY()
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L5a
            float r0 = r5.getX()
            int r1 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            float r0 = r5.getY()
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            float r2 = (float) r1
            float r1 = (float) r0
            android.graphics.drawable.Drawable r0 = r4.getBackground()
            if (r0 == 0) goto L34
            r0.setHotspot(r2, r1)
        L34:
            kotlin.jvm.functions.Function2<? super android.view.MotionEvent, ? super java.lang.Float, java.lang.Integer> r1 = r4.i
            r3 = 0
            if (r1 == 0) goto L5b
            float r0 = r4.c
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Object r0 = r1.invoke(r5, r0)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r1.intValue()
            if (r0 < 0) goto L5b
            int r3 = r1.intValue()
        L57:
            r4.setProgress(r3)
        L5a:
            return
        L5b:
            int r2 = r4.getWidth()
            int r0 = r4.getPaddingLeft()
            int r2 = r2 - r0
            int r0 = r4.getPaddingRight()
            int r2 = r2 - r0
            if (r2 == 0) goto L57
            float r1 = r4.c
            float r0 = (float) r2
            float r1 = r1 / r0
            int r0 = r4.getMax()
            float r0 = (float) r0
            float r1 = r1 * r0
            int r0 = r4.getProgress()
            float r0 = (float) r0
            float r1 = r1 + r0
            int r3 = kotlin.math.MathKt__MathJVMKt.roundToInt(r1)
            goto L57
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0X0G.LIZIZ(android.view.MotionEvent):void");
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = false;
        if (this.e > 0 && motionEvent != null && (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, new int[2]);
            if (this.j && r1[1] - motionEvent.getRawY() > this.e) {
                this.f = true;
            }
        }
        if (this.g) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } else if (isEnabled() && motionEvent != null) {
            this.c = motionEvent.getRawX() - this.b;
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action == 3) {
                            if (this.j) {
                                this.j = false;
                                C0X0H c0x0h = this.a;
                                if (c0x0h != null) {
                                    c0x0h.onStopTrackingTouch(this);
                                }
                                setPressed(false);
                            }
                            invalidate();
                        }
                    } else if (this.j) {
                        LIZIZ(motionEvent);
                    } else if (Math.abs(motionEvent.getRawX() - this.k) > this.d) {
                        setPressed(true);
                        if (getThumb() != null) {
                            invalidate(getThumb().getBounds());
                        }
                        this.j = true;
                        C0X0H c0x0h2 = this.a;
                        if (c0x0h2 != null) {
                            c0x0h2.onStartTrackingTouch(this);
                        }
                        LIZIZ(motionEvent);
                        if (getParent() != null) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                        }
                    }
                } else {
                    if (this.j) {
                        LIZIZ(motionEvent);
                        this.j = false;
                        C0X0H c0x0h3 = this.a;
                        if (c0x0h3 != null) {
                            c0x0h3.onStopTrackingTouch(this);
                        }
                        setPressed(false);
                    }
                    invalidate();
                }
            } else {
                this.k = motionEvent.getRawX();
            }
            this.b = motionEvent.getRawX();
            zOnTouchEvent = true;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.ui.see.TeenNoAnchorSeekBar", "com_ss_android_ugc_aweme_teen_commonfeed_ui_seekbar_TeenNoAnchorSeekBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        if (i != 8192 && i != 4096) {
            return super.performAccessibilityAction(i, bundle);
        }
        if (!isEnabled()) {
            return false;
        }
        int iMax = Math.max(1, MathKt__MathJVMKt.roundToInt(getMax() / 20.0f));
        if (i == 8192) {
            iMax = -iMax;
        }
        C0X0H c0x0h = this.a;
        if (c0x0h != null) {
            c0x0h.LJL(this, iMax);
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0X0G(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNull(context);
        this.e = -1;
        this.h = new TreeSet<>(new AComparatorS803S0100000_20(AFLambdaS433S0000000_20.get$arr$(16), 4));
        this.d = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0X0G(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNull(context);
        this.e = -1;
        this.h = new TreeSet<>(new AComparatorS803S0100000_20(AFLambdaS433S0000000_20.get$arr$(16), 4));
        this.d = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}
