package X;

import android.os.Build;
import android.widget.ImageView;
import com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.05CZ, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05CZ implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C05CX a;

    public C05CZ(C05CX c05cx) {
        this.a = c05cx;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ImageView imageView = this.a.e;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.a.a;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.LIZJ();
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView2 = this.a.a;
        if (doubleColorBallAnimationView2 != null) {
            doubleColorBallAnimationView2.setVisibility(8);
        }
        ImageView imageView2 = this.a.d;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        C05CX c05cx = this.a;
        c05cx.setBottomText(c05cx.getResources().getString(R.string.__res_0x7f11777a));
        if (Build.VERSION.SDK_INT >= 28) {
            C05CX c05cx2 = this.a;
            c05cx2.setAccessibilityPaneTitle(c05cx2.getResources().getString(R.string.__res_0x7f11777a));
        } else {
            C05CX c05cx3 = this.a;
            c05cx3.announceForAccessibility(c05cx3.getResources().getString(R.string.__res_0x7f11777a));
        }
        final C05CX c05cx4 = this.a;
        TimonTransmit.android_view_View_postDelayed(c05cx4, new Runnable() { // from class: X.05Ca
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                c05cx4.setVisibility(8);
            }
        }, 1000L);
    }
}
