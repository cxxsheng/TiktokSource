package X;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RemoteViews;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Set;

@RemoteViews.RemoteView
/* renamed from: X.0VwR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C818160VwR extends View {
    public static final TransmitHandler e;
    public static boolean f;
    public static final Object g;
    public static final Set<Integer> h;
    public WeakReference<View> a;
    public InterfaceC818170VwS b;
    public Set<Integer> c;
    public boolean d;

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
    }

    public InterfaceC818170VwS getInflater() {
        return this.b;
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "OdViewStub_<clinit>_sMainHandler");
        e = transmitHandler;
        f = false;
        g = new Object();
        h = new HashSet();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean hasTransientState() {
        /*
            r2 = this;
            boolean r0 = r2.d
            if (r0 != 0) goto L24
            boolean r0 = X.C818160VwR.f
            if (r0 == 0) goto L1a
            int r0 = r2.getId()
            java.util.Set<java.lang.Integer> r1 = X.C818160VwR.h
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.util.HashSet r1 = (java.util.HashSet) r1
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L24
        L1a:
            android.view.ViewParent r0 = r2.getParent()
            if (r0 == 0) goto L24
            r0 = 0
            r2.LIZIZ(r0)
        L24:
            boolean r0 = super.hasTransientState()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C818160VwR.hasTransientState():boolean");
    }

    public static void setIsOptOpen(boolean z) {
        f = z;
    }

    public void setInflater(InterfaceC818170VwS interfaceC818170VwS) {
        this.b = interfaceC818170VwS;
    }

    public C818160VwR(Context context) {
        super(context);
        setVisibility(8);
        setWillNotDraw(true);
    }

    public final void LIZ(int i) {
        if (this.c == null) {
            this.c = new HashSet();
        }
        this.c.add(Integer.valueOf(i));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        WeakReference<View> weakReference = this.a;
        if (weakReference != null) {
            View view = weakReference.get();
            if (view != null) {
                view.setVisibility(i);
                return;
            }
            throw new IllegalStateException("setVisibility called on un-referenced view");
        }
        super.setVisibility(i);
        if (i != 0 && i != 4) {
            return;
        }
        LIZIZ(false).setVisibility(i);
    }

    public final View LIZIZ(boolean z) {
        final View viewInflate;
        View view;
        this.d = true;
        WeakReference<View> weakReference = this.a;
        if (weakReference != null && (view = weakReference.get()) != null) {
            return view;
        }
        ViewParent parent = getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            final ViewGroup viewGroup = (ViewGroup) parent;
            try {
                viewInflate = this.b.inflate(getContext(), viewGroup, false, getLayoutParams());
            } catch (Throwable unused) {
                viewInflate = null;
            }
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams != null && viewInflate != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, layoutParams);
            }
            if (z && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() != Looper.myLooper()) {
                e.post(new Runnable() { // from class: X.0VwP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        synchronized (C818160VwR.g) {
                            C818160VwR c818160VwR = this.c;
                            View view2 = viewInflate;
                            ViewGroup viewGroup2 = viewGroup;
                            c818160VwR.getClass();
                            int iIndexOfChild = viewGroup2.indexOfChild(c818160VwR);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewInLayout(viewGroup2, c818160VwR);
                            viewGroup2.addView(view2, iIndexOfChild);
                        }
                    }
                });
            } else {
                int iIndexOfChild = viewGroup.indexOfChild(this);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewInLayout(viewGroup, this);
                viewGroup.addView(viewInflate, iIndexOfChild);
            }
            this.a = new WeakReference<>(viewInflate);
            return viewInflate;
        }
        throw new IllegalStateException("ViewStub must have a non-null ViewGroup viewParent");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }
}
