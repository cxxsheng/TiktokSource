package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.1BCq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2205291BCq implements InterfaceC1572420qub {
    public final Aweme LIZ;
    public final View LIZIZ;

    @Override // X.InterfaceC1572420qub
    public final Aweme getAweme() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1572420qub
    public final ViewGroup LIZ() {
        View view = this.LIZIZ;
        if (view != null) {
            return (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cv3);
        }
        return null;
    }

    @Override // X.InterfaceC1572420qub
    public final ViewGroup LIZIZ() {
        View view = this.LIZIZ;
        if (view != null) {
            return (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cv1);
        }
        return null;
    }

    @Override // X.InterfaceC1572420qub
    public final View LIZJ() {
        View view = this.LIZIZ;
        if (view != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cwt);
        }
        return null;
    }

    @Override // X.InterfaceC1572420qub
    public final View getView() {
        View view = this.LIZIZ;
        if (view != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cxk);
        }
        return null;
    }

    public C2205291BCq(View view, Aweme aweme) {
        this.LIZ = aweme;
        this.LIZIZ = view;
    }
}
