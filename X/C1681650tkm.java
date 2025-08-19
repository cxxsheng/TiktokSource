package X;

import Y.AComparatorS809S0100000_28;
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
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.utils.ScrollDetector;
import defpackage.v2;
import java.util.Iterator;
import java.util.TreeSet;
import kotlin.Lazy;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.AFLambdaS442S0000000_29;
import kotlin.jvm.internal.AFLambdaS446S0000000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0tkm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1681650tkm extends AppCompatSeekBar {
    public AbstractC1681660tkn a;
    public float b;
    public float c;
    public int d;
    public final Lazy e;
    public int f;
    public boolean g;
    public final TreeSet<AbstractC1681620tkj> h;
    public Function2<? super MotionEvent, ? super Float, Integer> i;
    public final TreeSet<AbstractC1366260lY5> j;
    public AbstractC1366260lY5 k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3636m;
    public boolean n;
    public boolean o;
    public boolean p;
    public float q;
    public float r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public float f3637t;
    public final int u;
    public final int v;
    public boolean w;

    public final boolean getAnchor() {
        return this.l;
    }

    public final TreeSet<AbstractC1681620tkj> getDrawers() {
        return this.h;
    }

    public final boolean getEnablePreciselyAdjust() {
        return this.n;
    }

    public final Function2<MotionEvent, Float, Integer> getMapper() {
        return this.i;
    }

    public final TreeSet<AbstractC1366260lY5> getMappers() {
        return this.j;
    }

    public final int getScaledTouchSlop() {
        return this.d;
    }

    public final boolean getThumbPreviewMode() {
        return this.p;
    }

    public final int getTriggerCancellationMinHeight() {
        return this.f;
    }

    private final boolean getEndOutOfArea() {
        boolean z = this.g;
        this.g = false;
        return z;
    }

    private final float getScale() {
        int max = getMax();
        if (max > 0) {
            return getProgress() / max;
        }
        return 0.0f;
    }

    public final ScrollDetector getAngleDetector() {
        return (ScrollDetector) this.e.getValue();
    }

    public final void setAd(boolean z) {
        this.f3636m = z;
    }

    public final void setAnchor(boolean z) {
        this.l = z;
    }

    public final void setEnablePreciselyAdjust(boolean z) {
        this.n = z;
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

    public final void setThumbPreviewMode(boolean z) {
        this.p = z;
    }

    public final void setTriggerCancellationMinHeight(int i) {
        this.f = i;
    }

    public final void setOnSeekBarChangeListener(AbstractC1681660tkn l) {
        Intrinsics.checkNotNullParameter(l, "l");
        super.setOnSeekBarChangeListener((SeekBar.OnSeekBarChangeListener) l);
        this.a = l;
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        Iterator<AbstractC1681620tkj> it = this.h.iterator();
        while (it.hasNext()) {
            AbstractC1681620tkj next = it.next();
            if (next.LIZIZ()) {
                canvas.save();
                next.LIZJ(canvas);
                canvas.restore();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LIZIZ(android.view.MotionEvent r5) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1681650tkm.LIZIZ(android.view.MotionEvent):void");
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = false;
        if (this.f > 0 && motionEvent != null && (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, new int[2]);
            if (this.w && r3[1] - motionEvent.getRawY() > this.f) {
                this.g = true;
            }
        }
        if (this.l) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } else if (isEnabled() && motionEvent != null) {
            getAngleDetector().onTouchEvent(motionEvent);
            this.c = motionEvent.getX() - this.b;
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action == 3) {
                            if (this.w) {
                                this.w = false;
                                AbstractC1681660tkn abstractC1681660tkn = this.a;
                                if (abstractC1681660tkn != null) {
                                    abstractC1681660tkn.LJ();
                                }
                                AbstractC1681660tkn abstractC1681660tkn2 = this.a;
                                if (abstractC1681660tkn2 != null) {
                                    abstractC1681660tkn2.LIZJ(this, getEndOutOfArea());
                                }
                                setPressed(false);
                            }
                            invalidate();
                            if (this.o) {
                                this.o = false;
                                AbstractC1681660tkn abstractC1681660tkn3 = this.a;
                                if (abstractC1681660tkn3 != null) {
                                    abstractC1681660tkn3.LJ();
                                }
                            }
                        }
                    } else if (this.w) {
                        if (this.n && !this.o && !this.p) {
                            float f = 2;
                            if (Math.abs(this.r - rawY) < Math.abs(this.q - rawX) * f || this.f3637t < rawY) {
                                this.q = rawX;
                                this.r = rawY;
                            }
                            this.s = rawX;
                            this.f3637t = rawY;
                            float fAbs = Math.abs(rawY - this.r);
                            float fAbs2 = Math.abs(this.s - this.q);
                            if (fAbs > this.u && fAbs > f * fAbs2 && !this.o) {
                                this.c = 0.0f;
                                this.o = true;
                                AbstractC1681660tkn abstractC1681660tkn4 = this.a;
                                if (abstractC1681660tkn4 != null) {
                                    abstractC1681660tkn4.LIZLLL();
                                }
                            }
                        }
                        LIZIZ(motionEvent);
                    } else {
                        motionEvent.getX();
                        setPressed(true);
                        if (getThumb() != null) {
                            invalidate(getThumb().getBounds());
                        }
                        this.w = true;
                        AbstractC1681660tkn abstractC1681660tkn5 = this.a;
                        if (abstractC1681660tkn5 != null) {
                            abstractC1681660tkn5.onStartTrackingTouch(this);
                        }
                        LIZIZ(motionEvent);
                        if (getParent() != null) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                        }
                    }
                } else {
                    if (this.w) {
                        LIZIZ(motionEvent);
                        this.w = false;
                        AbstractC1681660tkn abstractC1681660tkn6 = this.a;
                        if (abstractC1681660tkn6 != null) {
                            abstractC1681660tkn6.LJ();
                        }
                        AbstractC1681660tkn abstractC1681660tkn7 = this.a;
                        if (abstractC1681660tkn7 != null) {
                            abstractC1681660tkn7.LIZJ(this, getEndOutOfArea());
                        }
                        setPressed(false);
                    }
                    invalidate();
                    if (this.o) {
                        this.o = false;
                        AbstractC1681660tkn abstractC1681660tkn8 = this.a;
                        if (abstractC1681660tkn8 != null) {
                            abstractC1681660tkn8.LJ();
                        }
                    }
                }
            } else {
                this.q = rawX;
                this.s = rawX;
                this.r = rawY;
                this.f3637t = rawY;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.see.NoAnchorSeekBar", "com_ss_android_ugc_aweme_feed_ui_seekbar_NoAnchorSeekBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
        AbstractC1681660tkn abstractC1681660tkn = this.a;
        if (abstractC1681660tkn != null) {
            abstractC1681660tkn.LJL(this, iMax);
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1681650tkm(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNull(context);
        this.e = FeedDescExternalKt.LIZLLL(AFLambdaS331S0000000_33.get$arr$(409));
        this.f = -1;
        this.h = new TreeSet<>(new AComparatorS809S0100000_28(AFLambdaS446S0000000_33.get$arr$(27), 2));
        this.j = new TreeSet<>(new AComparatorS809S0100000_28(AFLambdaS442S0000000_29.get$arr$(2), 2));
        this.u = ECDensityUtil.INSTANCE.getDp(60);
        this.v = 10;
        this.d = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1681650tkm(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNull(context);
        this.e = FeedDescExternalKt.LIZLLL(AFLambdaS331S0000000_33.get$arr$(409));
        this.f = -1;
        this.h = new TreeSet<>(new AComparatorS809S0100000_28(AFLambdaS446S0000000_33.get$arr$(27), 2));
        this.j = new TreeSet<>(new AComparatorS809S0100000_28(AFLambdaS442S0000000_29.get$arr$(2), 2));
        this.u = ECDensityUtil.INSTANCE.getDp(60);
        this.v = 10;
        this.d = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}
