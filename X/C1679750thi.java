package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.detail.widget.DetailScrollableViewPager;
import com.ss.android.ugc.aweme.view.swipe.SwipeDismissFrameLayout;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0thi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1679750thi extends FrameLayout {
    public final Context a;
    public final FragmentActivity b;
    public boolean c;
    public Function0<Unit> d;
    public Function0<Unit> e;
    public Function0<Unit> f;
    public float g;
    public float h;
    public final Lazy i;
    public boolean j;
    public int k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f3633m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;

    public final Function0<Unit> getOnEndTouch() {
        return this.f;
    }

    public final Function0<Unit> getOnIntercept() {
        return this.e;
    }

    public final Function0<Unit> getOnTouch() {
        return this.d;
    }

    private final boolean getDetailDragEnable() {
        return ((Boolean) this.o.getValue()).booleanValue();
    }

    private final C1679780thl getSeekBarVM() {
        return (C1679780thl) this.n.getValue();
    }

    private final int getTouchSlop() {
        return ((Number) this.i.getValue()).intValue();
    }

    private final boolean getViewPagerEnable() {
        return ((Boolean) this.p.getValue()).booleanValue();
    }

    public final SwipeDismissFrameLayout getDragLayout() {
        return (SwipeDismissFrameLayout) this.l.getValue();
    }

    public final DetailScrollableViewPager getViewPage() {
        return (DetailScrollableViewPager) this.f3633m.getValue();
    }

    public final void setCleanMode(boolean z) {
        this.c = z;
    }

    public final void setOnEndTouch(Function0<Unit> function0) {
        this.f = function0;
    }

    public final void setOnIntercept(Function0<Unit> function0) {
        this.e = function0;
    }

    public final void setOnTouch(Function0<Unit> function0) {
        this.d = function0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.jin1.JXPadCleanFrameLayout", "com_ss_android_ugc_aweme_detail_jingxuan_JXPadCleanFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0089  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1679750thi.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1679750thi(FragmentActivity activity, Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = context;
        this.b = activity;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 230));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 237));
        this.f3633m = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 231));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 238));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 229));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 232));
    }
}
