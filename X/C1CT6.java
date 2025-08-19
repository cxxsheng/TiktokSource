package X;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.collection.RenamedArrayMap;
import androidx.core.util.Pair;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;

/* renamed from: X.1CT6, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CT6 extends FrameLayout {
    public VelocityTracker a;
    public final RenamedArrayMap b;
    public boolean c;
    public float d;
    public float e;
    public C1CT8 f;
    public View g;
    public C1CT8 h;
    public int i;
    public View j;
    public Activity k;
    public C048X l;

    /* renamed from: m, reason: collision with root package name */
    public int f4639m;
    public final Set<C2422151JlC> n;
    public InterfaceC1150420fvx o;
    public boolean p;
    public C1CTE q;

    public Activity getActivity() {
        return this.k;
    }

    public View getTargetView() {
        return this.g;
    }

    public C048X getUndergroundView() {
        return this.l;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        C048X c048x = this.l;
        if (c048x != null) {
            c048x.b = drawable;
            c048x.invalidate();
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        C048X c048x = this.l;
        if (c048x != null) {
            c048x.b = drawable;
            c048x.invalidate();
        }
    }

    public final int LIZJ(MotionEvent motionEvent) {
        int i = this.f4639m;
        if (i == -1) {
            float rawX = motionEvent.getRawX() - this.d;
            float rawY = motionEvent.getRawY() - this.e;
            C1CTE c1cte = this.q;
            if (c1cte != null) {
                return c1cte.LIZ(getContext(), rawX, rawY);
            }
            return i;
        }
        return i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1 || actionMasked == 3) {
            this.c = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void LIZ(Activity activity) {
        TypedArray typedArrayObtainStyledAttributes = activity.getTheme().obtainStyledAttributes(new int[]{R.attr.windowBackground});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.k = activity;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
        if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackgroundResource(resourceId);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
            this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
            viewGroup.addView(this, 0);
        }
    }

    public C1CT6(Context context) {
        super(context);
        this.b = new RenamedArrayMap();
        this.i = 15;
        this.f4639m = -1;
        this.n = new HashSet();
        this.p = false;
        this.q = new C1CTA();
        this.a = VelocityTracker.obtain();
        ViewConfiguration.get(context).getScaledTouchSlop();
        this.l = new C048X(context);
        addView(this.l, 0, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C1CT8 c1ct8;
        Drawable drawable;
        C1CT8 c1ct82 = this.f;
        boolean zOnInterceptTouchEvent = true;
        if (c1ct82 == null || c1ct82.LJII) {
            if (motionEvent.getActionMasked() == 0) {
                this.f = null;
                this.f4639m = -1;
                this.p = false;
            }
            if (this.b.isEmpty()) {
                zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            } else {
                int actionMasked = motionEvent.getActionMasked();
                if (isEnabled() && !this.c) {
                    if (actionMasked == 5) {
                        this.c = true;
                    } else {
                        if (this.a == null) {
                            this.a = VelocityTracker.obtain();
                        }
                        this.a.addMovement(motionEvent);
                        if (actionMasked != 0) {
                            if (actionMasked == 2 && !this.p) {
                                int iLIZJ = LIZJ(motionEvent);
                                boolean zLJI = LJI(iLIZJ, motionEvent);
                                if (iLIZJ != -1) {
                                    this.p = true;
                                    if (zLJI) {
                                        this.f4639m = iLIZJ;
                                        this.d = motionEvent.getRawX();
                                        this.e = motionEvent.getRawY();
                                        c1ct8 = this.f;
                                        if (c1ct8 != this.h && (drawable = c1ct8.LJ) != null) {
                                            setBackgroundDrawable(drawable);
                                            this.h = this.f;
                                        }
                                    }
                                } else if (zLJI) {
                                    c1ct8 = this.f;
                                    if (c1ct8 != this.h) {
                                        setBackgroundDrawable(drawable);
                                        this.h = this.f;
                                    }
                                }
                            }
                        } else {
                            this.d = motionEvent.getRawX();
                            this.e = motionEvent.getRawY();
                        }
                        if (!super.onInterceptTouchEvent(motionEvent)) {
                        }
                    }
                    zOnInterceptTouchEvent = false;
                } else {
                    zOnInterceptTouchEvent = false;
                }
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.w.sli29.OmniSlideLayout", "com_ss_android_widget_slider_OmniSlideLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x009f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1CT6.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void LJII(int i, boolean z) {
        int i2;
        if (z) {
            i2 = i | this.i;
        } else {
            i2 = (~i) & this.i;
        }
        this.i = i2;
    }

    public static boolean LIZLLL(MotionEvent motionEvent, View view) {
        if (view != null && view.getVisibility() == 0) {
            Rect rect = new Rect();
            view.getGlobalVisibleRect(rect);
            return rect.contains((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        return false;
    }

    public static boolean LJFF(int i, View view) {
        if (i == 1) {
            return ViewCompat.canScrollHorizontally(view, -1);
        }
        if (i == 2) {
            return ViewCompat.canScrollHorizontally(view, 1);
        }
        if (i == 4) {
            return ViewCompat.canScrollVertically(view, -1);
        }
        if (i == 8) {
            return ViewCompat.canScrollVertically(view, 1);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJI(int i, MotionEvent motionEvent) {
        C1CT8 c1ct8;
        if (this.f4639m == -1 && (this.i & i) > 0) {
            Iterator it = ((HashSet) this.n).iterator();
            while (true) {
                if (it.hasNext()) {
                    it.next().getClass();
                    if (LIZLLL(motionEvent, null)) {
                        break;
                    }
                } else {
                    Iterator it2 = ((HashSet) this.n).iterator();
                    while (it2.hasNext()) {
                        it2.next().getClass();
                    }
                    if (!LJ(this.j, motionEvent, i) && (c1ct8 = (C1CT8) this.b.get(Integer.valueOf(i))) != null && c1ct8.LJII) {
                        Pair<Boolean, View> pairLJIIIIZZ = LJIIIIZZ(c1ct8, this.j, motionEvent, c1ct8.LIZIZ);
                        if (pairLJIIIIZZ.first.booleanValue()) {
                            this.f = c1ct8;
                            this.g = pairLJIIIIZZ.second;
                            Activity activity = this.k;
                            LinkedList<Activity> linkedList = C1408080mdX.LIZ;
                            boolean z = false;
                            for (int size = linkedList.size() - 1; size >= 0; size--) {
                                if (z) {
                                    Activity activity2 = linkedList.get(size);
                                    if (activity2 != 0 && !activity2.isFinishing()) {
                                        View viewFindViewById = activity2.findViewById(R.id.content);
                                        if (viewFindViewById == null) {
                                            LJII(i, false);
                                            return false;
                                        }
                                        if (activity2 instanceof C1CTM) {
                                            ((C1CTM) activity2).LIZ();
                                        }
                                        if (LIZIZ(activity2, activity, viewFindViewById)) {
                                            LJII(i, false);
                                            return false;
                                        }
                                        C048X c048x = this.l;
                                        if (c048x != null) {
                                            c048x.setBackgroundDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()).getBackground());
                                            c048x.setHostView(viewFindViewById);
                                            c048x.postInvalidate();
                                            return true;
                                        }
                                    }
                                } else if (linkedList.get(size) == activity) {
                                    z = true;
                                }
                            }
                            LJII(i, false);
                            return false;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean LIZIZ(Activity activity, Activity activity2, View view) {
        if (view != null && view.getVisibility() == 0) {
            if (((view instanceof SurfaceView) || (view instanceof TextureView)) && view.getVisibility() == 0) {
                InterfaceC1150420fvx interfaceC1150420fvx = this.o;
                if (interfaceC1150420fvx != null) {
                    interfaceC1150420fvx.LIZ(activity, activity2, view);
                }
                return true;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    if (LIZIZ(activity, activity2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean LJ(View view, MotionEvent motionEvent, int i) {
        Iterator it = ((HashSet) this.n).iterator();
        while (it.hasNext()) {
            it.next().getClass();
            if (view == null) {
                return false;
            }
        }
        if (view == null) {
            return false;
        }
        if (!LIZLLL(motionEvent, view) || !LJFF(i, view)) {
            if (!(view instanceof ViewGroup)) {
                return false;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                if (!LJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i2), motionEvent, i)) {
                }
            }
            return false;
        }
        return true;
    }

    public final Pair<Boolean, View> LJIIIIZZ(C1CT8 c1ct8, View view, MotionEvent motionEvent, C1CTJ c1ctj) {
        if (view == null) {
            return Pair.create(Boolean.FALSE, null);
        }
        c1ctj.LIZ(c1ct8);
        if (LIZLLL(motionEvent, view) && !LJFF(c1ct8.LIZ, view)) {
            this.g = view;
            return Pair.create(Boolean.TRUE, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                Pair<Boolean, View> pairLJIIIIZZ = LJIIIIZZ(c1ct8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i), motionEvent, c1ctj);
                if (pairLJIIIIZZ.first.booleanValue()) {
                    return pairLJIIIIZZ;
                }
            }
        }
        return Pair.create(Boolean.FALSE, view);
    }
}
