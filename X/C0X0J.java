package X;

import Y.AComparatorS799S0100000_16;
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

/* renamed from: X.0X0J, reason: invalid class name */
/* loaded from: classes14.dex */
public class C0X0J extends AppCompatSeekBar {
    public AbstractC677700QbN a;
    public float b;
    public float c;
    public int d;
    public int e;
    public boolean f;
    public final TreeSet<C0X0K> g;
    public Function2<? super MotionEvent, ? super Float, Integer> h;
    public boolean i;
    public boolean j;
    public float k;

    public final void setStory(boolean z) {
    }

    public final boolean getAnchor() {
        return this.i;
    }

    public final TreeSet<C0X0K> getDrawers() {
        return this.g;
    }

    public final Function2<MotionEvent, Float, Integer> getMapper() {
        return this.h;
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
        this.i = z;
    }

    public final void setMapper(Function2<? super MotionEvent, ? super Float, Integer> function2) {
        this.h = function2;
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

    public final void setOnSeekBarChangeListener(AbstractC677700QbN l) {
        Intrinsics.checkNotNullParameter(l, "l");
        super.setOnSeekBarChangeListener((SeekBar.OnSeekBarChangeListener) l);
        this.a = l;
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        Iterator<C0X0K> it = this.g.iterator();
        while (it.hasNext()) {
            C0X0K next = it.next();
            if (next.LIZ()) {
                canvas.save();
                next.LIZIZ();
                canvas.restore();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.view.MotionEvent r4) {
        /*
            r3 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            float r0 = r4.getX()
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L81
            float r0 = r4.getY()
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L81
            float r0 = r4.getX()
            int r1 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            float r0 = r4.getY()
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            float r2 = (float) r1
            float r1 = (float) r0
            android.graphics.drawable.Drawable r0 = r3.getBackground()
            if (r0 == 0) goto L34
            r0.setHotspot(r2, r1)
        L34:
            kotlin.jvm.functions.Function2<? super android.view.MotionEvent, ? super java.lang.Float, java.lang.Integer> r1 = r3.h
            if (r1 == 0) goto L82
            float r0 = r3.c
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Object r0 = r1.invoke(r4, r0)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r1.intValue()
            if (r0 < 0) goto L82
            int r0 = r1.intValue()
        L56:
            r3.setProgress(r0)
            int r0 = r3.getMax()
            if (r0 <= 0) goto L71
            X.0QbN r2 = r3.a
            if (r2 == 0) goto L71
            int r0 = r3.getProgress()
            float r1 = (float) r0
            int r0 = r3.getMax()
            float r0 = (float) r0
            float r1 = r1 / r0
            r2.LIZ(r1)
        L71:
            int r0 = r3.getMax()
            if (r0 <= 0) goto L81
            X.0QbN r0 = r3.a
            if (r0 == 0) goto L81
            r3.getProgress()
            r3.getMax()
        L81:
            return
        L82:
            int r2 = r3.getWidth()
            int r0 = r3.getPaddingLeft()
            int r2 = r2 - r0
            int r0 = r3.getPaddingRight()
            int r2 = r2 - r0
            float r1 = r3.c
            float r0 = (float) r2
            float r1 = r1 / r0
            int r0 = r3.getMax()
            float r0 = (float) r0
            float r1 = r1 * r0
            int r0 = r3.getProgress()
            float r0 = (float) r0
            float r1 = r1 + r0
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r1)
            goto L56
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0X0J.LIZIZ(android.view.MotionEvent):void");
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
        if (this.i) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } else if (isEnabled() && motionEvent != null) {
            this.c = motionEvent.getX() - this.b;
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action == 3) {
                            if (this.j) {
                                this.j = false;
                                AbstractC677700QbN abstractC677700QbN = this.a;
                                if (abstractC677700QbN != null) {
                                    abstractC677700QbN.LIZIZ(this, getEndOutOfArea());
                                }
                                setPressed(false);
                            }
                            invalidate();
                        }
                    } else if (this.j) {
                        LIZIZ(motionEvent);
                    } else if (Math.abs(motionEvent.getX() - this.k) > this.d) {
                        setPressed(true);
                        if (getThumb() != null) {
                            invalidate(getThumb().getBounds());
                        }
                        this.j = true;
                        AbstractC677700QbN abstractC677700QbN2 = this.a;
                        if (abstractC677700QbN2 != null) {
                            abstractC677700QbN2.onStartTrackingTouch(this);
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
                        AbstractC677700QbN abstractC677700QbN3 = this.a;
                        if (abstractC677700QbN3 != null) {
                            abstractC677700QbN3.LIZIZ(this, getEndOutOfArea());
                        }
                        setPressed(false);
                    }
                    invalidate();
                }
            } else {
                this.k = motionEvent.getX();
            }
            this.b = motionEvent.getX();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.see.ToolsNoAnchorSeekBar", "com_ss_android_ugc_aweme_tools_seekbar_ToolsNoAnchorSeekBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0X0J(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNull(context);
        this.e = -1;
        this.g = new TreeSet<>(new AComparatorS799S0100000_16((Function2) AFLambdaS433S0000000_20.get$arr$(17), 2));
        this.d = ViewConfiguration.get(getContext()).getScaledTouchSlop();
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
        if (this.a != null) {
            setProgress(getProgress() + iMax);
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0X0J(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNull(context);
        this.e = -1;
        this.g = new TreeSet<>(new AComparatorS799S0100000_16((Function2) AFLambdaS433S0000000_20.get$arr$(17), 2));
        this.d = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}
