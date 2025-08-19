package X;

import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.panel.MarqueeView2;

/* renamed from: X.0keq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC1332010keq implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ MarqueeView2 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ AbstractC1338620kpV c;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        View view;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getViewTreeObserver(), this);
        if (this.a.getMeasuredWidth() < this.a.getPaint().measureText(this.b)) {
            AbstractC1338620kpV abstractC1338620kpV = this.c;
            if (!abstractC1338620kpV.H2 && (view = abstractC1338620kpV.C2) != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ihu);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ij1);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                }
            }
            this.a.LIZIZ();
        }
    }

    public ViewTreeObserverOnGlobalLayoutListenerC1332010keq(AbstractC1338620kpV abstractC1338620kpV, MarqueeView2 marqueeView2, String str) {
        this.c = abstractC1338620kpV;
        this.a = marqueeView2;
        this.b = str;
    }
}
