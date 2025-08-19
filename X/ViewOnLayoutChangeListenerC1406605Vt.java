package X;

import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.05Vt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class ViewOnLayoutChangeListenerC1406605Vt implements View.OnLayoutChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public ViewOnLayoutChangeListenerC1406605Vt(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(final View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i == i5 && i3 == i7 && i2 == i6 && i4 == i8) {
            return;
        }
        final int i9 = this.a;
        final int i10 = this.b;
        final int i11 = this.c;
        final int i12 = this.d;
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.05Vs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1406205Vp.LIZ(view, i9, i10, i11, i12);
            }
        });
    }
}
