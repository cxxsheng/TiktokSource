package X;

import android.view.View;
import android.view.ViewConfiguration;
import t.TimonTransmit;

/* renamed from: X.1CKK, reason: invalid class name */
/* loaded from: classes43.dex */
public abstract class C1CKK implements View.OnTouchListener, View.OnAttachStateChangeListener {
    public final float a;
    public final int b;
    public final int c;
    public final View d;
    public C1CKM e;
    public C1CKL f;
    public boolean g;
    public int h;
    public final int[] i = new int[2];

    public abstract C1CK5 LIZIZ();

    public abstract boolean LIZJ();

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    public final void LIZ() {
        C1CKL c1ckl = this.f;
        if (c1ckl != null) {
            TimonTransmit.android_view_View_removeCallbacks(this.d, c1ckl);
        }
        C1CKM c1ckm = this.e;
        if (c1ckm != null) {
            TimonTransmit.android_view_View_removeCallbacks(this.d, c1ckm);
        }
    }

    public boolean LIZLLL() {
        C1CK5 c1ck5LIZIZ = LIZIZ();
        if (c1ck5LIZIZ != null && c1ck5LIZIZ.isShowing()) {
            c1ck5LIZIZ.dismiss();
            return true;
        }
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.g = false;
        this.h = -1;
        C1CKM c1ckm = this.e;
        if (c1ckm != null) {
            TimonTransmit.android_view_View_removeCallbacks(this.d, c1ckm);
        }
    }

    public C1CKK(View view) {
        this.d = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.b = tapTimeout;
        this.c = (tapTimeout + ViewConfiguration.getLongPressTimeout()) / 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e4  */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.1CKL] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.1CKM] */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r14, android.view.MotionEvent r15) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1CKK.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
