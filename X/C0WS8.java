package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;

/* renamed from: X.0WS8, reason: invalid class name */
/* loaded from: classes14.dex */
public class C0WS8 {
    public View LIZ;
    public View LIZIZ;
    public View LIZJ;
    public View LIZLLL;

    public C0WS8(Context context) {
        if (context != null) {
        } else {
            throw new IllegalArgumentException("DmtStatusView.Builder:Context can not be null");
        }
    }

    public final void LIZ(View view, ViewGroup.LayoutParams layoutParams) {
        this.LIZIZ = view;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    public final void LIZIZ(View view, ViewGroup.LayoutParams layoutParams) {
        this.LIZJ = view;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    public final void LIZLLL(View view, ViewGroup.LayoutParams layoutParams) {
        this.LIZLLL = view;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    public final void LIZJ(View view, ViewGroup.LayoutParams layoutParams) {
        this.LIZ = view;
        if (layoutParams != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(-1, -1));
        }
    }
}
