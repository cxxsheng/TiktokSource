package X;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0Lwj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C563540Lwj {
    public static void LIZ(final RemoteImageView remoteImageView, final float f, final float f2, final int i, final int i2) {
        if (remoteImageView.getParent() != null) {
            TimonTransmit.android_view_View_post((View) remoteImageView.getParent(), new Runnable() { // from class: X.0Lwi
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Rect rect = new Rect();
                    remoteImageView.setEnabled(true);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(remoteImageView, rect);
                    rect.top -= i;
                    rect.bottom += i2;
                    rect.left = (int) (rect.left - f);
                    rect.right = (int) (rect.right + f2);
                    TouchDelegate touchDelegate = new TouchDelegate(rect, remoteImageView);
                    if (View.class.isInstance(remoteImageView.getParent())) {
                        ((View) remoteImageView.getParent()).setTouchDelegate(touchDelegate);
                    }
                }
            });
        }
    }
}
