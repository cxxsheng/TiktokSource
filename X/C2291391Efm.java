package X;

import Y.ASListenerS35S0100000_49;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* renamed from: X.1Efm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2291391Efm extends RecyclerView.ItemDecoration implements RecyclerView.OnItemTouchListener {
    public static final int[] C = {R.attr.state_pressed};
    public static final int[] D = new int[0];
    public int A;
    public final RunnableC2291421Efp B;
    public final int a;
    public final int b;
    public final StateListDrawable c;
    public final Drawable d;
    public final int e;
    public final int f;
    public final StateListDrawable g;
    public final Drawable h;
    public final int i;
    public final int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public float f4835m;
    public int n;
    public int o;
    public float p;
    public int q;
    public int r;
    public RecyclerView s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f4836t;
    public boolean u;
    public int v;
    public int w;
    public final int[] x = new int[2];
    public final int[] y = new int[2];
    public final ValueAnimator z;

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onRequestDisallowInterceptTouchEvent(boolean z) {
    }

    public final void LJI() {
        int i = this.A;
        if (i != 0) {
            if (i == 3) {
                this.z.cancel();
            } else {
                return;
            }
        }
        this.A = 1;
        ValueAnimator valueAnimator = this.z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.z.setDuration(500L);
        this.z.setStartDelay(0L);
        this.z.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(int r5) {
        /*
            r4 = this;
            r2 = 2
            if (r5 != r2) goto L4e
            int r0 = r4.v
            if (r0 == r2) goto L15
            android.graphics.drawable.StateListDrawable r1 = r4.c
            int[] r0 = X.C2291391Efm.C
            r1.setState(r0)
            androidx.recyclerview.widget.RecyclerView r1 = r4.s
            X.1Efp r0 = r4.B
            t.TimonTransmit.android_view_View_removeCallbacks(r1, r0)
        L15:
            r4.LJI()
        L18:
            int r0 = r4.v
            if (r0 != r2) goto L39
            if (r5 == r2) goto L36
            android.graphics.drawable.StateListDrawable r1 = r4.c
            int[] r0 = X.C2291391Efm.D
            r1.setState(r0)
            androidx.recyclerview.widget.RecyclerView r1 = r4.s
            X.1Efp r0 = r4.B
            t.TimonTransmit.android_view_View_removeCallbacks(r1, r0)
            androidx.recyclerview.widget.RecyclerView r3 = r4.s
            X.1Efp r2 = r4.B
            r0 = 1200(0x4b0, float:1.682E-42)
            long r0 = (long) r0
            t.TimonTransmit.android_view_View_postDelayed(r3, r2, r0)
        L36:
            r4.v = r5
            return
        L39:
            r0 = 1
            if (r5 != r0) goto L36
            androidx.recyclerview.widget.RecyclerView r1 = r4.s
            X.1Efp r0 = r4.B
            t.TimonTransmit.android_view_View_removeCallbacks(r1, r0)
            androidx.recyclerview.widget.RecyclerView r3 = r4.s
            X.1Efp r2 = r4.B
            r0 = 1500(0x5dc, float:2.102E-42)
            long r0 = (long) r0
            t.TimonTransmit.android_view_View_postDelayed(r3, r2, r0)
            goto L36
        L4e:
            if (r5 != 0) goto L15
            androidx.recyclerview.widget.RecyclerView r0 = r4.s
            r0.invalidate()
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2291391Efm.LJFF(int):void");
    }

    public final boolean LIZLLL(float f, float f2) {
        if (f2 >= this.r - this.i) {
            int i = this.o;
            int i2 = this.n;
            if (f >= i - (i2 / 2) && f <= i + (i2 / 2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean LJ(float f, float f2) {
        if (ViewCompat.getLayoutDirection(this.s) == 1) {
            if (f > this.e / 2) {
                return false;
            }
        } else if (f < this.q - this.e) {
            return false;
        }
        int i = this.l;
        int i2 = this.k / 2;
        if (f2 < i - i2 || f2 > i + i2) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public final boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i = this.v;
        if (i == 1) {
            boolean zLJ = LJ(motionEvent.getX(), motionEvent.getY());
            boolean zLIZLLL = LIZLLL(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() != 0) {
                return false;
            }
            if (!zLJ) {
                if (!zLIZLLL) {
                    return false;
                }
            } else {
                if (!zLIZLLL) {
                    if (zLJ) {
                        this.w = 2;
                        this.f4835m = (int) motionEvent.getY();
                    }
                }
                LJFF(2);
            }
            this.w = 1;
            this.p = (int) motionEvent.getX();
            LJFF(2);
        } else if (i != 2) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.v == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean zLJ = LJ(motionEvent.getX(), motionEvent.getY());
            boolean zLIZLLL = LIZLLL(motionEvent.getX(), motionEvent.getY());
            if (!zLJ) {
                if (!zLIZLLL) {
                    return;
                }
            } else {
                if (!zLIZLLL) {
                    if (zLJ) {
                        this.w = 2;
                        this.f4835m = (int) motionEvent.getY();
                    }
                }
                LJFF(2);
                return;
            }
            this.w = 1;
            this.p = (int) motionEvent.getX();
            LJFF(2);
            return;
        }
        if (motionEvent.getAction() == 1 && this.v == 2) {
            this.f4835m = 0.0f;
            this.p = 0.0f;
            LJFF(1);
            this.w = 0;
            return;
        }
        if (motionEvent.getAction() != 2 || this.v != 2) {
            return;
        }
        LJI();
        if (this.w == 1) {
            float x = motionEvent.getX();
            int[] iArr = this.y;
            int i = this.b;
            iArr[0] = i;
            int i2 = this.q - i;
            iArr[1] = i2;
            float fMax = Math.max(i, Math.min(i2, x));
            if (Math.abs(this.o - fMax) >= 2.0f) {
                float f = this.p;
                int iComputeHorizontalScrollRange = this.s.computeHorizontalScrollRange();
                int iComputeHorizontalScrollOffset = this.s.computeHorizontalScrollOffset();
                int i3 = this.q;
                int i4 = iArr[1] - iArr[0];
                if (i4 != 0) {
                    int i5 = iComputeHorizontalScrollRange - i3;
                    int i6 = (int) (((fMax - f) / i4) * i5);
                    int i7 = iComputeHorizontalScrollOffset + i6;
                    if (i7 < i5 && i7 >= 0 && i6 != 0) {
                        this.s.scrollBy(i6, 0);
                    }
                }
                this.p = fMax;
            }
        }
        if (this.w != 2) {
            return;
        }
        float y = motionEvent.getY();
        int[] iArr2 = this.x;
        int i8 = this.b;
        iArr2[0] = i8;
        int i9 = this.r - i8;
        iArr2[1] = i9;
        float fMax2 = Math.max(i8, Math.min(i9, y));
        if (Math.abs(this.l - fMax2) < 2.0f) {
            return;
        }
        float f2 = this.f4835m;
        int iComputeVerticalScrollRange = this.s.computeVerticalScrollRange();
        int iComputeVerticalScrollOffset = this.s.computeVerticalScrollOffset();
        int i10 = this.r;
        int i11 = iArr2[1] - iArr2[0];
        if (i11 != 0) {
            int i12 = iComputeVerticalScrollRange - i10;
            int i13 = (int) (((fMax2 - f2) / i11) * i12);
            int i14 = iComputeVerticalScrollOffset + i13;
            if (i14 < i12 && i14 >= 0 && i13 != 0) {
                this.s.scrollBy(0, i13);
            }
        }
        this.f4835m = fMax2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        if (this.q == this.s.getWidth() && this.r == this.s.getHeight()) {
            if (this.A != 0) {
                if (this.f4836t) {
                    int i = this.q;
                    int i2 = this.e;
                    int i3 = i - i2;
                    int i4 = this.l;
                    int i5 = this.k;
                    int i6 = i4 - (i5 / 2);
                    this.c.setBounds(0, 0, i2, i5);
                    this.d.setBounds(0, 0, this.f, this.r);
                    if (ViewCompat.getLayoutDirection(this.s) == 1) {
                        this.d.draw(canvas);
                        canvas.translate(this.e, i6);
                        canvas.scale(-1.0f, 1.0f);
                        this.c.draw(canvas);
                        canvas.scale(1.0f, 1.0f);
                        canvas.translate(-this.e, -i6);
                    } else {
                        canvas.translate(i3, 0.0f);
                        this.d.draw(canvas);
                        canvas.translate(0.0f, i6);
                        this.c.draw(canvas);
                        canvas.translate(-i3, -i6);
                    }
                }
                if (this.u) {
                    int i7 = this.r;
                    int i8 = this.i;
                    int i9 = this.o;
                    int i10 = this.n;
                    this.g.setBounds(0, 0, i10, i8);
                    this.h.setBounds(0, 0, this.q, this.j);
                    canvas.translate(0.0f, i7 - i8);
                    this.h.draw(canvas);
                    canvas.translate(i9 - (i10 / 2), 0.0f);
                    this.g.draw(canvas);
                    canvas.translate(-r6, -r5);
                    return;
                }
                return;
            }
            return;
        }
        this.q = this.s.getWidth();
        this.r = this.s.getHeight();
        LJFF(0);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.1Efp, java.lang.Runnable] */
    public C2291391Efm(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i, int i2, int i3) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.z = valueAnimatorOfFloat;
        this.A = 0;
        ?? r2 = new Runnable() { // from class: X.1Efp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2291391Efm c2291391Efm = this.a;
                int i4 = c2291391Efm.A;
                if (i4 != 1) {
                    if (i4 != 2) {
                        return;
                    }
                } else {
                    c2291391Efm.z.cancel();
                }
                c2291391Efm.A = 3;
                ValueAnimator valueAnimator = c2291391Efm.z;
                valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
                c2291391Efm.z.setDuration(LivePhotoEditExperiments.DEFAULT);
                c2291391Efm.z.start();
            }
        };
        this.B = r2;
        ASListenerS35S0100000_49 aSListenerS35S0100000_49 = new ASListenerS35S0100000_49(this, 0);
        this.c = stateListDrawable;
        this.d = drawable;
        this.g = stateListDrawable2;
        this.h = drawable2;
        this.e = Math.max(i, stateListDrawable.getIntrinsicWidth());
        this.f = Math.max(i, drawable.getIntrinsicWidth());
        this.i = Math.max(i, stateListDrawable2.getIntrinsicWidth());
        this.j = Math.max(i, drawable2.getIntrinsicWidth());
        this.a = i2;
        this.b = i3;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.1Efo
            public DelegateAnimatorListener _d_p;
            public boolean a;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                this.a = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                if (this.a) {
                    this.a = false;
                    return;
                }
                if (((Float) this.b.z.getAnimatedValue()).floatValue() == 0.0f) {
                    C2291391Efm c2291391Efm = this.b;
                    c2291391Efm.A = 0;
                    c2291391Efm.LJFF(0);
                } else {
                    C2291391Efm c2291391Efm2 = this.b;
                    c2291391Efm2.A = 2;
                    c2291391Efm2.s.invalidate();
                }
            }
        });
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.1Efn
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
                this.a.c.setAlpha(iFloatValue);
                this.a.d.setAlpha(iFloatValue);
                this.a.s.invalidate();
            }
        });
        RecyclerView recyclerView2 = this.s;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                recyclerView2.removeItemDecoration(this);
                this.s.removeOnItemTouchListener(this);
                this.s.removeOnScrollListener(aSListenerS35S0100000_49);
                TimonTransmit.android_view_View_removeCallbacks(this.s, r2);
            }
            this.s = recyclerView;
            if (recyclerView != null) {
                recyclerView.addItemDecoration(this);
                this.s.addOnItemTouchListener(this);
                this.s.addOnScrollListener(aSListenerS35S0100000_49);
            }
        }
    }
}
