package X;

import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.ScrollerCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0MD1, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MD1 implements RecyclerView.OnItemTouchListener {
    public boolean a;
    public int b;
    public int c;
    public int d;
    public int e;
    public float f;
    public float g;
    public final int h = -((int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 5.0f));
    public final int i = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 56.0f);
    public int j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC567450M7g f1666m;
    public RecyclerView n;
    public int o;
    public ScrollerCompat p;
    public final TransmitHandler q;
    public final C0MD3 r;
    public final C0MD2 s;

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onRequestDisallowInterceptTouchEvent(boolean z) {
    }

    public final void LIZ() {
        this.a = false;
        this.b = -1;
        this.c = -1;
        this.d = -1;
        this.e = -1;
        QmiHandler.removeCallbacks2(this.q, this.r);
        this.k = false;
        this.l = false;
        this.f = Float.MIN_VALUE;
        this.g = Float.MIN_VALUE;
        LIZLLL();
    }

    public final void LIZLLL() {
        RecyclerView recyclerView = this.n;
        if (recyclerView == null) {
            return;
        }
        if (this.p == null) {
            Intrinsics.checkNotNull(recyclerView);
            this.p = ScrollerCompat.create(recyclerView.getContext(), new LinearInterpolator());
        }
        ScrollerCompat scrollerCompat = this.p;
        if (scrollerCompat != null && !scrollerCompat.isFinished()) {
            RecyclerView recyclerView2 = this.n;
            Intrinsics.checkNotNull(recyclerView2);
            TimonTransmit.android_view_View_removeCallbacks(recyclerView2, this.s);
            ScrollerCompat scrollerCompat2 = this.p;
            Intrinsics.checkNotNull(scrollerCompat2);
            scrollerCompat2.abortAnimation();
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0MD2] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0MD3] */
    public C0MD1() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DragScrollLister_<init>_rvScrollHandler");
        this.q = transmitHandler;
        this.r = new Runnable() { // from class: X.0MD3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0MD1 c0md1 = this.a;
                if (!c0md1.k && !c0md1.l) {
                    return;
                }
                c0md1.LIZIZ(c0md1.o);
                this.a.q.postDelayed(this, 25L);
            }
        };
        LIZ();
        this.s = new Runnable() { // from class: X.0MD2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ScrollerCompat scrollerCompat = this.a.p;
                if (scrollerCompat != null) {
                    Intrinsics.checkNotNull(scrollerCompat);
                    if (scrollerCompat.computeScrollOffset()) {
                        C0MD1 c0md1 = this.a;
                        c0md1.LIZIZ(c0md1.o);
                        RecyclerView recyclerView = this.a.n;
                        Intrinsics.checkNotNull(recyclerView);
                        ViewCompat.postOnAnimation(recyclerView, this);
                    }
                }
            }
        };
    }

    public final void LIZJ() {
        RecyclerView recyclerView = this.n;
        if (recyclerView == null) {
            return;
        }
        if (this.p == null) {
            Intrinsics.checkNotNull(recyclerView);
            this.p = ScrollerCompat.create(recyclerView.getContext(), new LinearInterpolator());
        }
        ScrollerCompat scrollerCompat = this.p;
        if (scrollerCompat != null && scrollerCompat.isFinished()) {
            RecyclerView recyclerView2 = this.n;
            Intrinsics.checkNotNull(recyclerView2);
            TimonTransmit.android_view_View_removeCallbacks(recyclerView2, this.s);
            scrollerCompat.startScroll(0, scrollerCompat.getCurrY(), 0, 5000, 100000);
            RecyclerView recyclerView3 = this.n;
            Intrinsics.checkNotNull(recyclerView3);
            ViewCompat.postOnAnimation(recyclerView3, this.s);
        }
    }

    public final void LIZIZ(int i) {
        int iMax;
        if (i > 0) {
            iMax = Math.min(i, 16);
        } else {
            iMax = Math.max(i, -16);
        }
        RecyclerView recyclerView = this.n;
        if (recyclerView != null) {
            recyclerView.scrollBy(0, iMax);
        }
        float f = this.f;
        if (f != Float.MIN_VALUE) {
            float f2 = this.g;
            if (f2 != Float.MIN_VALUE) {
                LJ(f, f2, this.n);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public final boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e) {
        RecyclerView.Adapter adapter;
        Intrinsics.checkNotNullParameter(rv, "rv");
        Intrinsics.checkNotNullParameter(e, "e");
        if (!this.a || ((adapter = rv.getAdapter()) != null && adapter.getItemCount() == 0)) {
            return false;
        }
        int actionMasked = MotionEventCompat.getActionMasked(e);
        if (actionMasked == 0 || actionMasked == 5) {
            LIZ();
        }
        this.n = rv;
        this.j = rv.getHeight() - this.i;
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onTouchEvent(RecyclerView rv, MotionEvent e) {
        Intrinsics.checkNotNullParameter(rv, "rv");
        Intrinsics.checkNotNullParameter(e, "e");
        if (!this.a) {
            return;
        }
        int actionMasked = MotionEventCompat.getActionMasked(e);
        if (actionMasked != 1) {
            if (actionMasked != 2) {
                if (actionMasked != 3 && actionMasked != 6) {
                    return;
                }
            } else {
                if (!this.k && !this.l) {
                    LJ(e.getX(), e.getY(), rv);
                }
                int y = (int) e.getY();
                if (y < this.h) {
                    this.f = e.getX();
                    this.g = e.getY();
                    this.o = (-(this.h - y)) / 6;
                    if (this.k) {
                        return;
                    }
                    this.k = true;
                    LIZJ();
                    return;
                }
                if (y > this.j) {
                    this.f = e.getX();
                    this.g = e.getY();
                    this.o = (y - this.j) / 6;
                    if (this.l) {
                        return;
                    }
                    this.l = true;
                    LIZJ();
                    return;
                }
                this.l = false;
                this.k = false;
                this.f = Float.MIN_VALUE;
                this.g = Float.MIN_VALUE;
                LIZLLL();
                return;
            }
        }
        InterfaceC567450M7g interfaceC567450M7g = this.f1666m;
        if (interfaceC567450M7g != null) {
            interfaceC567450M7g.LIZIZ();
        }
        LIZ();
    }

    public final void LJ(float f, float f2, RecyclerView recyclerView) {
        View viewFindChildViewUnder;
        int childAdapterPosition;
        int i;
        InterfaceC567450M7g interfaceC567450M7g;
        InterfaceC567450M7g interfaceC567450M7g2;
        if (recyclerView != null && (viewFindChildViewUnder = recyclerView.findChildViewUnder(f, f2)) != null && (childAdapterPosition = recyclerView.getChildAdapterPosition(viewFindChildViewUnder)) != -1 && this.c != childAdapterPosition) {
            this.c = childAdapterPosition;
            if (this.f1666m != null && (i = this.b) != -1 && childAdapterPosition != -1) {
                int iMin = Math.min(i, childAdapterPosition);
                int iMax = Math.max(this.b, this.c);
                int i2 = this.d;
                if (i2 != -1 && this.e != -1) {
                    if (iMin > i2) {
                        InterfaceC567450M7g interfaceC567450M7g3 = this.f1666m;
                        if (interfaceC567450M7g3 != null) {
                            interfaceC567450M7g3.LIZJ(i2, iMin - 1, false);
                        }
                    } else if (iMin < i2 && (interfaceC567450M7g = this.f1666m) != null) {
                        interfaceC567450M7g.LIZJ(iMin, i2 - 1, true);
                    }
                    int i3 = this.e;
                    if (iMax > i3) {
                        InterfaceC567450M7g interfaceC567450M7g4 = this.f1666m;
                        if (interfaceC567450M7g4 != null) {
                            interfaceC567450M7g4.LIZJ(i3 + 1, iMax, true);
                        }
                    } else if (iMax < i3 && (interfaceC567450M7g2 = this.f1666m) != null) {
                        interfaceC567450M7g2.LIZJ(iMax + 1, i3, false);
                    }
                } else if (iMax - iMin == 1) {
                    InterfaceC567450M7g interfaceC567450M7g5 = this.f1666m;
                    if (interfaceC567450M7g5 != null) {
                        interfaceC567450M7g5.LIZJ(iMin, iMin, true);
                    }
                } else {
                    InterfaceC567450M7g interfaceC567450M7g6 = this.f1666m;
                    if (interfaceC567450M7g6 != null) {
                        interfaceC567450M7g6.LIZJ(iMin, iMax, true);
                    }
                }
                this.d = iMin;
                this.e = iMax;
            }
        }
    }
}
