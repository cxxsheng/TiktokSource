package X;

import android.graphics.Rect;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.1HGZ, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HGZ implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ C1HGQ a;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        C1HGQ c1hgq = this.a;
        c1hgq.getClass();
        boolean localVisibleRect = c1hgq.getLocalVisibleRect(new Rect(0, 0, DevicesUtil.getScreenWidth(c1hgq.getContext()), DevicesUtil.getScreenHeight(c1hgq.getContext())));
        C1HGQ c1hgq2 = this.a;
        if (localVisibleRect & c1hgq2.v) {
            TimonTransmit.android_view_View_postDelayed(c1hgq2, new Runnable() { // from class: X.1HGc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1HGQ c1hgq3 = this.a.a;
                    C496460JSf.LIZJ(c1hgq3, c1hgq3.getContext().getApplicationContext());
                }
            }, 100L);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getViewTreeObserver(), this);
            this.a.s = null;
        }
    }

    public C1HGZ(C1HGQ c1hgq) {
        this.a = c1hgq;
    }
}
