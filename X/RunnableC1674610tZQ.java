package X;

import android.view.View;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0tZQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class RunnableC1674610tZQ implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ViewOnClickListenerC1674600tZP a;

    public RunnableC1674610tZQ(ViewOnClickListenerC1674600tZP viewOnClickListenerC1674600tZP) {
        this.a = viewOnClickListenerC1674600tZP;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Integer numValueOf;
        float fDip2Px = UIUtils.dip2Px(this.a.d, 96.0f);
        ViewOnClickListenerC1674600tZP viewOnClickListenerC1674600tZP = this.a;
        float f = C1227770hwi.LIZIZ(viewOnClickListenerC1674600tZP.l, viewOnClickListenerC1674600tZP.k)[1];
        float y = this.a.f3624m.getY();
        if (y <= 0.0f) {
            y = UIUtils.getScreenHeight(this.a.d);
        }
        float fMin = Math.min(f, y);
        View view = this.a.n;
        if (view != null) {
            view.setY(fMin - fDip2Px);
        }
        this.a.e.setY(fMin - fDip2Px);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("splash_lynx_live_ad_tray , layout_author_info y ");
        sb.append(f);
        sb.append(" ;lynxTopLabelFrameY ");
        sb.append(y);
        sb.append("  this height ");
        View view2 = this.a.n;
        if (view2 != null) {
            numValueOf = Integer.valueOf(view2.getHeight());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" ,status bar height ");
        sb.append(UIUtils.getStatusBarHeight(this.a.d));
        Logger.d(StringBuilderCache.release(sb));
        this.a.e.requestLayout();
    }
}
