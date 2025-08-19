package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Property;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.AdapterView;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import t.TimonTransmit;

/* renamed from: X.0WmJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C837360WmJ extends RelativeLayout {
    public RunnableC837370WmK A;
    public boolean B;
    public final C837410WmO C;
    public final C837420WmP D;
    public final Paint a;
    public final Rect b;
    public int c;
    public boolean d;
    public boolean e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public int j;
    public boolean k;
    public Drawable l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2383m;
    public float n;
    public float o;
    public AdapterView p;
    public View q;
    public AnimatorSet r;
    public ObjectAnimator s;

    /* renamed from: t, reason: collision with root package name */
    public final Point f2384t;
    public Point u;
    public boolean v;
    public boolean w;
    public int x;
    public final GestureDetector y;
    public RunnableC837390WmM z;

    @Override // android.view.View
    public final boolean isInEditMode() {
        return true;
    }

    public <T extends View> T getChildView() {
        return (T) this.q;
    }

    public float getRadius() {
        return this.o;
    }

    public int getRippleAlpha() {
        return this.a.getAlpha();
    }

    public final void LIZ() {
        RunnableC837370WmK runnableC837370WmK = this.A;
        if (runnableC837370WmK != null) {
            TimonTransmit.android_view_View_removeCallbacks(this, runnableC837370WmK);
            this.w = false;
        }
    }

    private float getEndRadius() {
        float f;
        float f2;
        int width = getWidth();
        int height = getHeight();
        int i = width / 2;
        int i2 = height / 2;
        Point point = this.f2384t;
        int i3 = point.x;
        if (i > i3) {
            f = width - i3;
        } else {
            f = i3;
        }
        int i4 = point.y;
        if (i2 > i4) {
            f2 = height - i4;
        } else {
            f2 = i4;
        }
        return ((float) Math.sqrt(Math.pow(f, 2.0d) + Math.pow(f2, 2.0d))) * 1.2f;
    }

    public final AdapterView LIZJ() {
        AdapterView adapterView = this.p;
        if (adapterView != null) {
            return adapterView;
        }
        ViewParent parent = getParent();
        while (!(parent instanceof AdapterView)) {
            try {
                parent = parent.getParent();
            } catch (NullPointerException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.mat24", "finpar4adav", "java/lang/NullPointerException", ProfileManager.VERSION);
                throw new RuntimeException("Could not find a parent AdapterView");
            }
        }
        AdapterView adapterView2 = (AdapterView) parent;
        this.p = adapterView2;
        return adapterView2;
    }

    public void setRippleDelayClick(boolean z) {
        this.i = z;
    }

    public void setRippleDiameter(int i) {
        this.f = i;
    }

    public void setRippleDuration(int i) {
        this.g = i;
    }

    public void setRippleFadeDuration(int i) {
        this.j = i;
    }

    public void setRippleHover(boolean z) {
        this.e = z;
    }

    public void setRippleInAdapter(boolean z) {
        this.f2383m = z;
    }

    public void setRippleOverlay(boolean z) {
        this.d = z;
    }

    public void setRipplePersistent(boolean z) {
        this.k = z;
    }

    public void setRippleRoundedCorners(int i) {
        this.n = i;
    }

    public void setRadius(float f) {
        this.o = f;
        invalidate();
    }

    public void setDefaultRippleAlpha(float f) {
        int i = (int) (f * 255.0f);
        this.h = i;
        this.a.setAlpha(i);
        invalidate();
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        View view = this.q;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, onClickListener);
            return;
        }
        throw new IllegalStateException("MaterialRippleLayout must have a child view to handle clicks");
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        View view = this.q;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view, onLongClickListener);
            return;
        }
        throw new IllegalStateException("MaterialRippleLayout must have a child view to handle clicks");
    }

    public void setRippleAlpha(Integer num) {
        this.a.setAlpha(num.intValue());
        invalidate();
    }

    public void setRippleBackground(int i) {
        ColorDrawable colorDrawable = new ColorDrawable(i);
        this.l = colorDrawable;
        colorDrawable.setBounds(this.b);
        invalidate();
    }

    public void setRippleColor(int i) {
        this.c = i;
        this.a.setColor(i);
        this.a.setAlpha(this.h);
        invalidate();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(!LIZIZ((int) motionEvent.getX(), (int) motionEvent.getY(), this.q));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.mat24", "com_ss_android_ugc_aweme_base_ui_MaterialRippleLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0WmO] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0WmP] */
    public C837360WmJ(Context context) {
        super(context, null, 0);
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Rect();
        this.f2384t = new Point();
        this.u = new Point();
        GestureDetector.SimpleOnGestureListener simpleOnGestureListener = new GestureDetector.SimpleOnGestureListener() { // from class: X.0WmN
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent motionEvent) {
                this.a.B = false;
                return super.onDown(motionEvent);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent motionEvent) {
                C837360WmJ c837360WmJ = this.a;
                c837360WmJ.B = c837360WmJ.q.performLongClick();
                C837360WmJ c837360WmJ2 = this.a;
                if (c837360WmJ2.B) {
                    if (c837360WmJ2.e) {
                        c837360WmJ2.LIZLLL(null);
                    }
                    this.a.LIZ();
                }
            }
        };
        final Class<Float> cls = Float.class;
        this.C = new Property<C837360WmJ, Float>(cls) { // from class: X.0WmO
            @Override // android.util.Property
            public final Float get(C837360WmJ c837360WmJ) {
                return Float.valueOf(c837360WmJ.getRadius());
            }

            @Override // android.util.Property
            public final void set(C837360WmJ c837360WmJ, Float f) {
                c837360WmJ.setRadius(f.floatValue());
            }
        };
        final Class<Integer> cls2 = Integer.class;
        this.D = new Property<C837360WmJ, Integer>(cls2) { // from class: X.0WmP
            @Override // android.util.Property
            public final Integer get(C837360WmJ c837360WmJ) {
                return Integer.valueOf(c837360WmJ.getRippleAlpha());
            }

            @Override // android.util.Property
            public final void set(C837360WmJ c837360WmJ, Integer num) {
                c837360WmJ.setRippleAlpha(num);
            }
        };
        setWillNotDraw(false);
        this.y = new GestureDetector(context, simpleOnGestureListener);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, new int[]{R.attr.__res_0x7f04083c, R.attr.__res_0x7f04083d, R.attr.__res_0x7f04083e, R.attr.__res_0x7f04083f, R.attr.__res_0x7f040840, R.attr.__res_0x7f040841, R.attr.__res_0x7f040842, R.attr.__res_0x7f040843, R.attr.__res_0x7f040844, R.attr.__res_0x7f040845, R.attr.__res_0x7f040846, R.attr.__res_0x7f040847});
        this.c = typedArrayObtainStyledAttributes.getColor(2, -1);
        this.f = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, (int) TypedValue.applyDimension(1, 35.0f, getResources().getDisplayMetrics()));
        this.d = typedArrayObtainStyledAttributes.getBoolean(9, false);
        this.e = typedArrayObtainStyledAttributes.getBoolean(7, true);
        this.g = typedArrayObtainStyledAttributes.getInt(5, 350);
        this.h = (int) (typedArrayObtainStyledAttributes.getFloat(0, 0.2f) * 255.0f);
        this.i = typedArrayObtainStyledAttributes.getBoolean(3, true);
        this.j = typedArrayObtainStyledAttributes.getInteger(6, 75);
        this.l = new ColorDrawable(typedArrayObtainStyledAttributes.getColor(1, 0));
        this.k = typedArrayObtainStyledAttributes.getBoolean(10, false);
        this.f2383m = typedArrayObtainStyledAttributes.getBoolean(8, false);
        this.n = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, 0);
        typedArrayObtainStyledAttributes.recycle();
        paint.setColor(this.c);
        paint.setAlpha(this.h);
    }

    public final void LIZLLL(final RunnableC837390WmM runnableC837390WmM) {
        if (this.v) {
            return;
        }
        float endRadius = getEndRadius();
        AnimatorSet animatorSet = this.r;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.r.removeAllListeners();
        }
        ObjectAnimator objectAnimator = this.s;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.r = animatorSet2;
        TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.0WmL
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                C837360WmJ c837360WmJ = this.b;
                if (!c837360WmJ.k) {
                    c837360WmJ.setRadius(0.0f);
                    C837360WmJ c837360WmJ2 = this.b;
                    c837360WmJ2.setRippleAlpha(Integer.valueOf(c837360WmJ2.h));
                }
                Runnable runnable = runnableC837390WmM;
                if (runnable != null && this.b.i) {
                    runnable.run();
                }
                View view = this.b.q;
                if (view != null) {
                    view.setPressed(false);
                }
            }
        });
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, this.C, this.o, endRadius);
        objectAnimatorOfFloat.setDuration(this.g);
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, this.D, this.h, 0);
        objectAnimatorOfInt.setDuration(this.j);
        objectAnimatorOfInt.setInterpolator(new AccelerateInterpolator());
        objectAnimatorOfInt.setStartDelay((this.g - this.j) - 50);
        if (this.k) {
            this.r.play(objectAnimatorOfFloat);
        } else if (getRadius() > endRadius) {
            objectAnimatorOfInt.setStartDelay(0L);
            this.r.play(objectAnimatorOfInt);
        } else {
            this.r.playTogether(objectAnimatorOfFloat, objectAnimatorOfInt);
        }
        this.r.start();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z;
        boolean z2 = false;
        if (this.f2383m) {
            int positionForView = LIZJ().getPositionForView(this);
            if (positionForView != this.x) {
                z = true;
            } else {
                z = false;
            }
            this.x = positionForView;
            if (z) {
                LIZ();
                AnimatorSet animatorSet = this.r;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.r.removeAllListeners();
                }
                ObjectAnimator objectAnimator = this.s;
                if (objectAnimator != null) {
                    objectAnimator.cancel();
                }
                this.q.setPressed(false);
                setRadius(0.0f);
            }
            z2 = z;
        }
        if (this.d) {
            if (!z2) {
                this.l.draw(canvas);
            }
            super.draw(canvas);
            if (!z2) {
                if (this.n != 0.0f) {
                    Path path = new Path();
                    RectF rectF = new RectF(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
                    float f = this.n;
                    path.addRoundRect(rectF, f, f, Path.Direction.CW);
                    canvas.clipPath(path);
                }
                Point point = this.f2384t;
                canvas.drawCircle(point.x, point.y, this.o, this.a);
                return;
            }
            return;
        }
        if (!z2) {
            this.l.draw(canvas);
            Point point2 = this.f2384t;
            canvas.drawCircle(point2.x, point2.y, this.o, this.a);
        }
        super.draw(canvas);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00b2  */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0WmK] */
    /* JADX WARN: Type inference failed for: r0v27, types: [X.0WmM] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(final android.view.MotionEvent r7) {
        /*
            Method dump skipped, instructions count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C837360WmJ.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            this.q = view;
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException("MaterialRippleLayout can host only one child");
    }

    public final boolean LIZIZ(int i, int i2, View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i3);
                Rect rect = new Rect();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, rect);
                if (rect.contains(i, i2)) {
                    return LIZIZ(i - rect.left, i2 - rect.top, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                }
            }
        } else if (view != this.q) {
            if (!view.isEnabled()) {
                return false;
            }
            if (!view.isClickable() && !view.isLongClickable() && !view.isFocusableInTouchMode()) {
                return false;
            }
            return true;
        }
        return view.isFocusableInTouchMode();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.b.set(0, 0, i, i2);
        this.l.setBounds(this.b);
    }
}
