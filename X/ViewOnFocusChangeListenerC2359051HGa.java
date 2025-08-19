package X;

import android.graphics.Rect;
import android.view.View;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.1HGa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class ViewOnFocusChangeListenerC2359051HGa implements View.OnFocusChangeListener {
    public final /* synthetic */ C1HGQ a;

    public ViewOnFocusChangeListenerC2359051HGa(C1HGQ c1hgq) {
        this.a = c1hgq;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        C1HGQ c1hgq = this.a;
        c1hgq.v = z;
        if (z) {
            boolean localVisibleRect = c1hgq.getLocalVisibleRect(new Rect(0, 0, DevicesUtil.getScreenWidth(c1hgq.getContext()), DevicesUtil.getScreenHeight(c1hgq.getContext())));
            C1HGQ c1hgq2 = this.a;
            if (localVisibleRect & c1hgq2.v) {
                TimonTransmit.android_view_View_postDelayed(c1hgq2, new Runnable() { // from class: X.1HGd
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1HGQ c1hgq3 = this.a.a;
                        C496460JSf.LIZJ(c1hgq3, c1hgq3.getContext().getApplicationContext());
                    }
                }, 100L);
            }
            C1HGQ c1hgq3 = this.a;
            C496460JSf.LIZJ(c1hgq3, c1hgq3.getContext());
            C1HGQ c1hgq4 = this.a;
            TimonTransmit.android_view_View_postDelayed(c1hgq4, c1hgq4.u, 100L);
            return;
        }
        c1hgq.LIZLLL();
    }
}
