package X;

import Y.ARunnableS352S0100000_16;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import t.TimonTransmit;

/* renamed from: X.0RZu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C702270RZu implements C0RVH {
    public View a;
    public FrameLayout b;
    public View c;
    public TextView d;
    public SimpleDraweeView e;
    public boolean f;
    public C400430FgE g;
    public boolean h;
    public final Runnable i = new ARunnableS352S0100000_16(this, 26);

    @Override // X.C0RVH
    public final boolean isShowing() {
        return this.f;
    }

    public C702270RZu() {
    }

    public C702270RZu(C400430FgE c400430FgE) {
        this.g = c400430FgE;
    }

    @Override // X.C0RVH
    public final void hide(boolean z) {
        View view;
        if (this.g != null && (view = this.c) != null && this.b != null) {
            TimonTransmit.android_view_View_removeCallbacks(view, this.i);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.b, this.a);
            this.f = false;
        }
    }

    @Override // X.C0RVH
    public final void LIZ(FrameLayout frameLayout) {
        boolean z;
        this.b = frameLayout;
        if (this.g == null) {
            return;
        }
        int i = 0;
        if (this.h && this.a != null) {
            this.h = false;
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(frameLayout.getContext()), R.layout.__res_0x7f0d210d, frameLayout, false);
            this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iuq);
            this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.y41);
            this.e = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.y42);
        }
        this.b.addView(this.a, 0);
        String str = this.g.LIZ;
        if (str != null) {
            this.d.setText(str);
        }
        UrlModel urlModel = this.g.LIZIZ;
        if (urlModel != null && !C676810QZw.LIZ(urlModel.getUrlList())) {
            z = true;
        } else {
            z = false;
        }
        SimpleDraweeView simpleDraweeView = this.e;
        if (!z) {
            i = 8;
        }
        C702360Ra3.LIZJ(simpleDraweeView, i);
        if (z) {
            AVFrescoHelper.bindImage(this.e, C0RV1.LIZ(this.g.LIZIZ));
        }
        this.c.startAnimation(C702340Ra1.LIZ(0.0f, 1.0f, 300L));
        TimonTransmit.android_view_View_postDelayed(this.c, this.i, 5000L);
        this.f = true;
    }
}
