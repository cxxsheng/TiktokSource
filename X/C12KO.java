package X;

import android.graphics.Rect;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.android.auto_tracker.config.TrackShowMode;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12KO, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12KO implements Handler.Callback {
    public WeakReference<View> a;
    public C12KP b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f = true;
    public boolean g;
    public long h;
    public long i;
    public final TransmitHandler j;
    public boolean k;
    public final C12KS l;

    /* renamed from: m, reason: collision with root package name */
    public final C12KQ f4006m;
    public final C12KU n;
    public final C12KR o;
    public final C12KT p;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.12KS] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.12KQ] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.12KU] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.12KR] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.12KT] */
    public C12KO() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(transmitHandler, "ViewShowObserver_<init>_mainHandler");
        this.j = transmitHandler;
        this.l = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: X.12KS
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public final void onWindowFocusChanged(boolean z) {
                WeakReference<View> weakReference = this.a.a;
                if (weakReference != null && weakReference.get() != null) {
                    C12KO c12ko = this.a;
                    c12ko.f = z;
                    boolean z2 = c12ko.g;
                    if (z2) {
                        if (!z) {
                            c12ko.g = false;
                            c12ko.d = false;
                        }
                    } else if (z && !z2) {
                        boolean zLIZJ = c12ko.LIZJ();
                        if (zLIZJ) {
                            this.a.LIZIZ();
                        }
                        this.a.g = zLIZJ;
                    }
                    C12KO c12ko2 = this.a;
                    if (c12ko2.f) {
                        c12ko2.LIZ();
                    } else {
                        c12ko2.LJFF();
                    }
                }
            }
        };
        this.f4006m = new View.OnAttachStateChangeListener() { // from class: X.12KQ
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view) {
                View view2;
                View view3;
                WeakReference<View> weakReference = this.a.a;
                if (weakReference != null && (view2 = weakReference.get()) != null && view2.hasWindowFocus()) {
                    WeakReference<View> weakReference2 = this.a.a;
                    if (weakReference2 != null) {
                        view3 = weakReference2.get();
                    } else {
                        view3 = null;
                    }
                    C1570240qr5.LIZIZ(view3, "attach, add observers");
                    this.a.LIZ();
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view) {
                View view2;
                WeakReference<View> weakReference = this.a.a;
                if (weakReference != null) {
                    view2 = weakReference.get();
                } else {
                    view2 = null;
                }
                C1570240qr5.LIZIZ(view2, "detach, remove observers");
                QmiHandler.removeMessages2(this.a.j, 5156);
                this.a.LJFF();
                if (view == null) {
                    return;
                }
                C12KO c12ko = this.a;
                c12ko.g = false;
                c12ko.d = false;
            }
        };
        this.n = new View.OnLayoutChangeListener() { // from class: X.12KU
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                View view2;
                C12KO c12ko = this.a;
                if (!c12ko.f) {
                    return;
                }
                WeakReference<View> weakReference = c12ko.a;
                if (weakReference != null) {
                    view2 = weakReference.get();
                } else {
                    view2 = null;
                }
                C1570240qr5.LIZIZ(view2, "layout changed, compute visible");
                this.a.LIZLLL();
            }
        };
        this.o = new ViewTreeObserver.OnDrawListener() { // from class: X.12KR
            @Override // android.view.ViewTreeObserver.OnDrawListener
            public final void onDraw() {
                View view;
                View view2;
                WeakReference<View> weakReference = this.a.a;
                View view3 = null;
                if (weakReference != null && weakReference.get() != null) {
                    C12KO c12ko = this.a;
                    if (!c12ko.f) {
                        return;
                    }
                    WeakReference<View> weakReference2 = c12ko.a;
                    if (weakReference2 != null) {
                        view = weakReference2.get();
                    } else {
                        view = null;
                    }
                    C1570240qr5.LIZIZ(view, "onDraw");
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C12KO c12ko2 = this.a;
                    if (jCurrentTimeMillis - c12ko2.h < 800) {
                        WeakReference<View> weakReference3 = c12ko2.a;
                        if (weakReference3 != null) {
                            view3 = weakReference3.get();
                        }
                        C1570240qr5.LIZIZ(view3, "onDraw time interval is too short");
                        return;
                    }
                    c12ko2.h = jCurrentTimeMillis;
                    WeakReference<View> weakReference4 = c12ko2.a;
                    if (weakReference4 != null && (view2 = weakReference4.get()) != null) {
                        boolean zIsShown = view2.isShown();
                        C12KO c12ko3 = this.a;
                        if (zIsShown != c12ko3.d) {
                            WeakReference<View> weakReference5 = c12ko3.a;
                            if (weakReference5 != null) {
                                view3 = weakReference5.get();
                            }
                            C1570240qr5.LIZIZ(view3, "onDraw, compute visible");
                            this.a.LIZLLL();
                            this.a.d = zIsShown;
                        }
                    }
                }
            }
        };
        this.p = new ViewTreeObserver.OnScrollChangedListener() { // from class: X.12KT
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                View view;
                WeakReference<View> weakReference = this.a.a;
                View view2 = null;
                if (weakReference != null && weakReference.get() != null) {
                    C12KO c12ko = this.a;
                    if (!c12ko.f) {
                        return;
                    }
                    WeakReference<View> weakReference2 = c12ko.a;
                    if (weakReference2 != null && (view = weakReference2.get()) != null && view.isAttachedToWindow()) {
                        WeakReference<View> weakReference3 = this.a.a;
                        if (weakReference3 != null) {
                            view2 = weakReference3.get();
                        }
                        C1570240qr5.LIZIZ(view2, "scroll changed, compute visible");
                        this.a.LIZLLL();
                        return;
                    }
                    WeakReference<View> weakReference4 = this.a.a;
                    if (weakReference4 != null) {
                        view2 = weakReference4.get();
                    }
                    C1570240qr5.LIZIZ(view2, "scroll changed, don't attached");
                }
            }
        };
    }

    public final void LIZ() {
        View view;
        ViewTreeObserver viewTreeObserver;
        LJFF();
        WeakReference<View> weakReference = this.a;
        if (weakReference != null && (view = weakReference.get()) != null && (viewTreeObserver = view.getViewTreeObserver()) != null && viewTreeObserver.isAlive()) {
            ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
            if (viewTreeObserver2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(viewTreeObserver2, this.o);
            }
            ViewTreeObserver viewTreeObserver3 = view.getViewTreeObserver();
            if (viewTreeObserver3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(viewTreeObserver3, this.p);
            }
        }
    }

    public final void LIZLLL() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.i < CameraPositionSearchWaitTime.DEFAULT) {
            QmiHandler.removeMessages2(this.j, 5156);
            this.j.sendEmptyMessageDelayed(5156, 100L);
            return;
        }
        this.i = jCurrentTimeMillis;
        QmiHandler.removeMessages2(this.j, 5156);
        boolean zLIZJ = LIZJ();
        if (!this.g && zLIZJ) {
            LIZIZ();
        }
        this.g = zLIZJ;
    }

    public final void LJ() {
        LJI();
        WeakReference<View> weakReference = this.a;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.a = null;
        this.g = false;
        this.i = 0L;
        this.h = 0L;
        this.c = false;
        this.f = true;
        this.d = false;
        this.e = false;
        QmiHandler.removeMessages2(this.j, 5156);
    }

    public final void LJFF() {
        View view;
        ViewTreeObserver viewTreeObserver;
        WeakReference<View> weakReference = this.a;
        if (weakReference != null && (view = weakReference.get()) != null && (viewTreeObserver = view.getViewTreeObserver()) != null && viewTreeObserver.isAlive()) {
            ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
            if (viewTreeObserver2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnDrawListener(viewTreeObserver2, this.o);
            }
            ViewTreeObserver viewTreeObserver3 = view.getViewTreeObserver();
            if (viewTreeObserver3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnScrollChangedListener(viewTreeObserver3, this.p);
            }
        }
    }

    public final void LJI() {
        View view;
        ViewTreeObserver viewTreeObserver;
        LJFF();
        WeakReference<View> weakReference = this.a;
        if (weakReference != null && (view = weakReference.get()) != null) {
            ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
            if (viewTreeObserver2 != null && viewTreeObserver2.isAlive() && (viewTreeObserver = view.getViewTreeObserver()) != null) {
                viewTreeObserver.removeOnWindowFocusChangeListener(this.l);
            }
            view.removeOnAttachStateChangeListener(this.f4006m);
            view.removeOnLayoutChangeListener(this.n);
        }
    }

    public final boolean LIZJ() {
        View view;
        float f;
        WeakReference<View> weakReference = this.a;
        if (weakReference != null && (view = weakReference.get()) != null) {
            C12KP c12kp = this.b;
            if (c12kp != null) {
                f = c12kp.LIZLLL;
            } else {
                f = 0.5f;
            }
            if (C0XG8.LIZ(view)) {
                ViewParent parent = view.getParent();
                while (true) {
                    if (parent instanceof View) {
                        if (!C0XG8.LIZ((View) parent)) {
                            break;
                        }
                        parent = parent.getParent();
                        if (parent == null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Hit detached view: ");
                            sb.append(parent);
                            C1570240qr5.LIZJ("ViewHelper", StringBuilderCache.release(sb));
                            break;
                        }
                    } else {
                        if (f <= 0.0f) {
                            return true;
                        }
                        view.getLocalVisibleRect(new Rect());
                        if (r0.right * r0.bottom >= view.getMeasuredHeight() * view.getMeasuredWidth() * f) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void LIZIZ() {
        Map<String, Object> map;
        Map<String, Object> mapEmptyMap;
        TrackShowMode trackShowMode;
        Function0<Map<String, Object>> function0;
        Function0<Boolean> function02;
        Function0<Unit> function03;
        C12KP c12kp = this.b;
        if (c12kp != null && (function03 = c12kp.LJIIIZ) != null) {
            function03.invoke();
        }
        C12KP c12kp2 = this.b;
        if (c12kp2 != null && (map = c12kp2.LJFF) != null) {
            HashMap map2 = new HashMap();
            map2.putAll(map);
            C12KP c12kp3 = this.b;
            if (c12kp3 != null && (function02 = c12kp3.LJII) != null && function02.invoke().booleanValue()) {
                C1570240qr5.LIZJ("ViewShowObserver", "auto show filter invoke success");
                return;
            }
            C12KP c12kp4 = this.b;
            if (c12kp4 == null || (function0 = c12kp4.LJIIJJI) == null || (mapEmptyMap = function0.invoke()) == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            if (!mapEmptyMap.isEmpty()) {
                map2.putAll(mapEmptyMap);
            }
            C12KP c12kp5 = this.b;
            if (c12kp5 != null) {
                trackShowMode = c12kp5.LIZJ;
            } else {
                trackShowMode = null;
            }
            if (trackShowMode == TrackShowMode.ONCE && this.k) {
                C1570240qr5.LIZJ("ViewShowObserver", "already shown & the mode of view that is shown only once");
                return;
            }
            map2.put("auto_track_type", "show");
            map2.put("auto_track_version", "v2");
            C01XS.LIZ(map2);
            this.k = true;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message msg) {
        try {
            StackCarrier.replay(msg);
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (msg.what == 5156) {
                boolean zLIZJ = LIZJ();
                if (!this.g && zLIZJ) {
                    LIZIZ();
                }
                this.g = zLIZJ;
            }
            StackCarrier.restore();
            return true;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }
}
