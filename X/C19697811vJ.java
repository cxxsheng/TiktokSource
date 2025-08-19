package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.11vJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19697811vJ implements InterfaceC19653411o9, Handler.Callback {
    public static final /* synthetic */ int y = 0;
    public final long a;
    public final boolean b;
    public final float c;
    public final boolean d;
    public final Rect e;
    public final Rect f;
    public final String g;
    public WeakReference<View> h;
    public Function2<? super Boolean, ? super Float, Unit> i;
    public boolean j;
    public boolean k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public long f3989m;
    public boolean n;
    public boolean o;
    public boolean p;
    public final TransmitHandler q;
    public final RunnableC19697611vH r;
    public final ViewTreeObserverOnScrollChangedListenerC19697311vE s;

    /* renamed from: t, reason: collision with root package name */
    public final ViewTreeObserverOnDrawListenerC19698011vL f3990t;
    public final ViewTreeObserverOnWindowFocusChangeListenerC19697711vI u;
    public final ViewOnAttachStateChangeListenerC19697911vK v;
    public final ViewOnLayoutChangeListenerC19698111vM w;
    public long x;

    public C19697811vJ() {
        this(0L, false, 0.0f, false, null, 63);
    }

    public final void LIZLLL() {
        QmiHandler.removeMessages2(this.q, 1020304050);
        QmiHandler.removeMessages2(this.q, 1020304051);
    }

    @Override // X.InterfaceC19653411o9
    public final void LIZ() {
        LJIIJ();
        WeakReference<View> weakReference = this.h;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.h = null;
        this.i = null;
        this.j = false;
        this.l = 0L;
        this.f3989m = 0L;
        this.n = false;
        this.k = true;
        this.o = false;
        this.p = false;
        LIZLLL();
    }

    public final void LJ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.l < this.a) {
            QmiHandler.removeMessages2(this.q, 1020304050);
            this.q.sendEmptyMessageDelayed(1020304050, 100L);
        } else {
            this.l = jCurrentTimeMillis;
            QmiHandler.removeMessages2(this.q, 1020304050);
            LJI();
        }
    }

    public final void LJFF() {
        if (this.j) {
            if (!this.d) {
                LJIIIIZZ(false);
                this.j = false;
                this.o = false;
            } else {
                if (!this.d || LJII().getFirst().booleanValue()) {
                    return;
                }
                LJIIIIZZ(false);
                this.j = false;
                this.o = false;
            }
        }
    }

    public final void LJI() {
        Pair<Boolean, Float> pairLJII = LJII();
        if (this.j != pairLJII.getFirst().booleanValue()) {
            boolean zBooleanValue = pairLJII.getFirst().booleanValue();
            pairLJII.getSecond().floatValue();
            LJIIIIZZ(zBooleanValue);
            this.j = pairLJII.getFirst().booleanValue();
        }
    }

    public final void LJIIJ() {
        View view;
        ViewTreeObserver viewTreeObserver;
        LJIIIZ();
        WeakReference<View> weakReference = this.h;
        if (weakReference != null && (view = weakReference.get()) != null) {
            ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
            if (viewTreeObserver2 != null && viewTreeObserver2.isAlive() && (viewTreeObserver = view.getViewTreeObserver()) != null) {
                viewTreeObserver.removeOnWindowFocusChangeListener(this.u);
            }
            view.removeOnAttachStateChangeListener(this.v);
            view.removeOnLayoutChangeListener(this.w);
        }
    }

    public final void LIZJ() {
        View view;
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        LJIIIZ();
        WeakReference<View> weakReference = this.h;
        if (weakReference != null && (view = weakReference.get()) != null && (viewTreeObserver = view.getViewTreeObserver()) != null && viewTreeObserver.isAlive()) {
            try {
                ViewTreeObserver viewTreeObserver3 = view.getViewTreeObserver();
                if (viewTreeObserver3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(viewTreeObserver3, this.f3990t);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.com.tr.mon.gpv", "afre7obs1", "java/lang/Exception", ProfileManager.VERSION);
                String str = this.g;
                String message = e.getMessage();
                if (message == null) {
                    message = "addOnDrawListener";
                }
                GameCPLogger.LIZIZ(str, message);
            }
            if (this.b && (viewTreeObserver2 = view.getViewTreeObserver()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(viewTreeObserver2, this.s);
            }
        }
    }

    public final void LJIIIZ() {
        View view;
        ViewTreeObserver viewTreeObserver;
        WeakReference<View> weakReference = this.h;
        if (weakReference != null && (view = weakReference.get()) != null && (viewTreeObserver = view.getViewTreeObserver()) != null && viewTreeObserver.isAlive()) {
            try {
                ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
                if (viewTreeObserver2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnDrawListener(viewTreeObserver2, this.f3990t);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.com.tr.mon.gpv", "remfre7obs1", "java/lang/Exception", ProfileManager.VERSION);
                String str = this.g;
                String message = e.getMessage();
                if (message == null) {
                    message = "removeOnDrawListener error";
                }
                GameCPLogger.LIZIZ(str, message);
            }
            ViewTreeObserver viewTreeObserver3 = view.getViewTreeObserver();
            if (viewTreeObserver3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnScrollChangedListener(viewTreeObserver3, this.s);
            }
        }
    }

    public final Pair<Boolean, Float> LJII() {
        View view;
        Object parent;
        int i;
        int i2;
        int iMin;
        float f;
        Rect rect;
        WeakReference<View> weakReference = this.h;
        if (weakReference != null) {
            view = weakReference.get();
        } else {
            view = null;
        }
        if (view != null && view.getVisibility() != 4 && view.getVisibility() != 8 && view.isAttachedToWindow() && view.hasWindowFocus()) {
            Rect rect2 = new Rect();
            if (view.getGlobalVisibleRect(rect2)) {
                View view2 = view;
                while (true) {
                    int i3 = 0;
                    if (view2.getVisibility() != 0 || view2.getAlpha() <= 0.0f || (parent = view2.getParent()) == null) {
                        break;
                    }
                    if (!(parent instanceof View)) {
                        Rect rect3 = this.e;
                        if (rect3 != null) {
                            int i4 = rect3.left;
                            int i5 = rect3.top;
                            int i6 = rect3.right;
                            int i7 = rect3.bottom;
                            int i8 = rect2.left;
                            int i9 = rect2.top;
                            int i10 = rect2.right;
                            int i11 = rect2.bottom;
                            if (i9 < i7 && i5 < i11 && i8 < i6 && i4 < i10) {
                                rect = new Rect(Math.max(i4, i8), Math.max(rect3.top, rect2.top), Math.min(rect3.right, rect2.right), Math.min(rect3.bottom, rect2.bottom));
                            } else {
                                rect = new Rect();
                            }
                            i = rect.right - rect.left;
                            i2 = rect.bottom - rect.top;
                        } else {
                            i = 0;
                            i2 = 0;
                        }
                        Rect rect4 = this.f;
                        if (rect4 != null) {
                            iMin = Math.min(rect4.right, rect2.right) - Math.max(this.f.left, rect2.left);
                            if (iMin <= 0) {
                                iMin = 0;
                            }
                            int iMin2 = Math.min(this.f.bottom, rect2.bottom) - Math.max(this.f.top, rect2.top);
                            if (iMin2 > 0) {
                                i3 = iMin2;
                            }
                        } else {
                            i3 = rect2.bottom - rect2.top;
                            iMin = rect2.right - rect2.left;
                        }
                        int height = view.getHeight();
                        int width = view.getWidth();
                        if (height > 0 && width > 0) {
                            f = (((i3 * iMin) * 1.0f) - ((i * i2) * 1.0f)) / (width * height);
                            if (f >= 1.0f && height < C826900WPd.LJII()) {
                                int[] iArr = new int[2];
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                                if (iArr[1] == 0) {
                                    return TuplesKt.to(Boolean.FALSE, Float.valueOf(0.0f));
                                }
                            }
                        } else {
                            f = 0.0f;
                        }
                        if (f >= this.c) {
                            return TuplesKt.to(Boolean.TRUE, Float.valueOf(f));
                        }
                        return TuplesKt.to(Boolean.FALSE, Float.valueOf(0.0f));
                    }
                    view2 = (View) parent;
                }
            }
            return TuplesKt.to(Boolean.FALSE, Float.valueOf(0.0f));
        }
        return TuplesKt.to(Boolean.FALSE, Float.valueOf(0.0f));
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message msg) {
        try {
            StackCarrier.replay(msg);
            Intrinsics.checkNotNullParameter(msg, "msg");
            int i = msg.what;
            if (i == 1020304050) {
                LJI();
            } else if (i == 1020304051) {
                LJFF();
            }
            StackCarrier.restore();
            return true;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    public final void LJIIIIZZ(boolean z) {
        View view;
        View rootView;
        Object tag;
        View rootView2;
        View rootView3;
        Object tag2;
        Set set;
        WeakReference<View> weakReference = this.h;
        View view2 = null;
        if (weakReference != null) {
            view = weakReference.get();
        } else {
            view = null;
        }
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        if (view != null && (rootView = view.getRootView()) != null && (tag = rootView.getTag(R.id.jwl)) != null && tag.equals(ProfileManager.VERSION)) {
            RunnableC19697611vH delayTask = this.r;
            Intrinsics.checkNotNullParameter(delayTask, "delayTask");
            if (view == null || (rootView3 = view.getRootView()) == null || (tag2 = rootView3.getTag(R.id.jwm)) == null || !TypeIntrinsics.isMutableSet(tag2) || (set = (Set) tag2) == null || Boolean.valueOf(set.add(delayTask)) == null) {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                linkedHashSet.add(delayTask);
                if (view != null && (rootView2 = view.getRootView()) != null) {
                    rootView2.setTag(R.id.jwm, linkedHashSet);
                }
            }
            this.j = false;
            String str = this.g;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("add delayTask ");
            sb.append(this.j);
            sb.append(", ");
            WeakReference<View> weakReference2 = this.h;
            if (weakReference2 != null) {
                view2 = weakReference2.get();
            }
            sb.append(view2);
            GameCPLogger.LIZJ(str, StringBuilderCache.release(sb));
            return;
        }
        long jCurrentTimeMillis = 0;
        if (z) {
            this.x = System.currentTimeMillis();
        } else if (this.x <= 0) {
            return;
        } else {
            jCurrentTimeMillis = System.currentTimeMillis() - this.x;
        }
        Function2<? super Boolean, ? super Float, Unit> function2 = this.i;
        if (function2 != null) {
            function2.invoke(Boolean.valueOf(z), Float.valueOf(jCurrentTimeMillis / 1000.0f));
        }
    }

    @Override // X.InterfaceC19653411o9
    public final void LIZIZ(View view, Function2<? super Boolean, ? super Float, Unit> observer) {
        View view2;
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (!this.n && view != null) {
            this.h = new WeakReference<>(view);
            this.i = observer;
            this.n = true;
            this.o = view.isShown();
            Pair<Boolean, Float> pairLJII = LJII();
            boolean zBooleanValue = pairLJII.getFirst().booleanValue();
            this.j = zBooleanValue;
            if (zBooleanValue && !this.p) {
                pairLJII.getSecond().floatValue();
                LJIIIIZZ(true);
                this.p = true;
            }
            LJIIJ();
            LIZJ();
            WeakReference<View> weakReference = this.h;
            if (weakReference != null && (view2 = weakReference.get()) != null) {
                ViewTreeObserver viewTreeObserver2 = view2.getViewTreeObserver();
                if (viewTreeObserver2 != null && viewTreeObserver2.isAlive() && (viewTreeObserver = view2.getViewTreeObserver()) != null) {
                    viewTreeObserver.addOnWindowFocusChangeListener(this.u);
                }
                view2.addOnAttachStateChangeListener(this.v);
                view2.addOnLayoutChangeListener(this.w);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.11vL] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.11vI] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.11vK] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.11vM] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.11vH] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.11vE] */
    public C19697811vJ(long j, boolean z, float f, boolean z2, Rect rect, int i) {
        j = (i & 1) != 0 ? 200L : j;
        z = (i & 2) != 0 ? true : z;
        f = (i & 4) != 0 ? 0.5f : f;
        z2 = (i & 8) != 0 ? false : z2;
        rect = (i & 32) != 0 ? null : rect;
        this.a = j;
        this.b = z;
        this.c = f;
        this.d = z2;
        this.e = null;
        this.f = rect;
        this.g = "GPViewAppearObserver";
        this.k = true;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(transmitHandler, "GPViewAppearObserver_<init>_mainHandler");
        this.q = transmitHandler;
        this.r = new Runnable() { // from class: X.11vH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view;
                Pair<Boolean, Float> pairLJII = this.a.LJII();
                this.a.j = pairLJII.getFirst().booleanValue();
                String str = this.a.g;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("delayTask execute ");
                sb.append(this.a.j);
                sb.append(", ");
                WeakReference<View> weakReference = this.a.h;
                if (weakReference != null) {
                    view = weakReference.get();
                } else {
                    view = null;
                }
                sb.append(view);
                GameCPLogger.LIZJ(str, StringBuilderCache.release(sb));
                C19697811vJ c19697811vJ = this.a;
                if (c19697811vJ.j) {
                    boolean zBooleanValue = pairLJII.getFirst().booleanValue();
                    pairLJII.getSecond().floatValue();
                    c19697811vJ.LJIIIIZZ(zBooleanValue);
                }
            }
        };
        this.s = new ViewTreeObserver.OnScrollChangedListener() { // from class: X.11vE
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                WeakReference<View> weakReference;
                View view;
                WeakReference<View> weakReference2 = this.a.h;
                if (weakReference2 != null && weakReference2.get() != null) {
                    C19697811vJ c19697811vJ = this.a;
                    if (c19697811vJ.k && (weakReference = c19697811vJ.h) != null && (view = weakReference.get()) != null && view.isAttachedToWindow()) {
                        this.a.LJ();
                    }
                }
            }
        };
        this.f3990t = new ViewTreeObserver.OnDrawListener() { // from class: X.11vL
            @Override // android.view.ViewTreeObserver.OnDrawListener
            public final void onDraw() {
                View view;
                WeakReference<View> weakReference = this.a.h;
                if (weakReference == null || weakReference.get() == null || !this.a.k) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                C19697811vJ c19697811vJ = this.a;
                if (jCurrentTimeMillis - c19697811vJ.f3989m < 800) {
                    return;
                }
                c19697811vJ.f3989m = jCurrentTimeMillis;
                WeakReference<View> weakReference2 = c19697811vJ.h;
                if (weakReference2 != null && (view = weakReference2.get()) != null) {
                    C19697811vJ c19697811vJ2 = this.a;
                    boolean zIsShown = view.isShown();
                    if (zIsShown != c19697811vJ2.o) {
                        c19697811vJ2.LJ();
                        c19697811vJ2.o = zIsShown;
                    }
                }
            }
        };
        this.u = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: X.11vI
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public final void onWindowFocusChanged(boolean z3) {
                View view;
                Activity activity;
                WeakReference<View> weakReference = this.a.h;
                if (weakReference != null && (view = weakReference.get()) != null) {
                    C19697811vJ c19697811vJ = this.a;
                    c19697811vJ.k = z3;
                    boolean z4 = c19697811vJ.j;
                    if (z4) {
                        if (!z3) {
                            if (view.getContext() instanceof Activity) {
                                Context context = view.getContext();
                                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                                activity = (Activity) context;
                            } else {
                                View view2 = view;
                                while (view2.getParent() != null && (view2.getParent() instanceof View)) {
                                    Object parent = view2.getParent();
                                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                                    view2 = (View) parent;
                                    if (view2.getContext() instanceof Activity) {
                                        Context context2 = view2.getContext();
                                        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                                        activity = (Activity) context2;
                                        break;
                                    }
                                }
                                activity = null;
                            }
                            if (activity != null && activity.isFinishing()) {
                                C19696311v4.LIZ(view, true);
                            }
                            C19697811vJ c19697811vJ2 = this.a;
                            c19697811vJ2.j = false;
                            c19697811vJ2.o = false;
                            c19697811vJ2.LJIIIIZZ(false);
                        }
                    } else if (z3 && !z4) {
                        Pair<Boolean, Float> pairLJII = c19697811vJ.LJII();
                        if (pairLJII.getFirst().booleanValue()) {
                            C19697811vJ c19697811vJ3 = this.a;
                            boolean zBooleanValue = pairLJII.getFirst().booleanValue();
                            pairLJII.getSecond().floatValue();
                            c19697811vJ3.LJIIIIZZ(zBooleanValue);
                        }
                        this.a.j = pairLJII.getFirst().booleanValue();
                    }
                    C19697811vJ c19697811vJ4 = this.a;
                    if (c19697811vJ4.k) {
                        c19697811vJ4.LIZJ();
                    } else {
                        c19697811vJ4.LJIIIZ();
                    }
                }
            }
        };
        this.v = new View.OnAttachStateChangeListener() { // from class: X.11vK
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                View view;
                Intrinsics.checkNotNullParameter(v, "v");
                C19696311v4.LIZ(v, false);
                this.a.LIZLLL();
                WeakReference<View> weakReference = this.a.h;
                if (weakReference != null && (view = weakReference.get()) != null && view.hasWindowFocus()) {
                    this.a.LIZJ();
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                C19696311v4.LIZ(v, true);
                this.a.LIZLLL();
                this.a.LJIIIZ();
                C19697811vJ c19697811vJ = this.a;
                if (!c19697811vJ.d) {
                    c19697811vJ.LJFF();
                } else {
                    c19697811vJ.q.sendEmptyMessageDelayed(1020304051, c19697811vJ.a);
                }
            }
        };
        this.w = new View.OnLayoutChangeListener() { // from class: X.11vM
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                C19697811vJ c19697811vJ = this.a;
                if (!c19697811vJ.k) {
                    return;
                }
                c19697811vJ.LJ();
            }
        };
    }
}
