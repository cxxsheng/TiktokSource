package X;

import android.graphics.Rect;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.Banner;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0QRO, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QRO implements View.OnAttachStateChangeListener, Runnable {
    public CallbackRunnable _d_p;
    public boolean a;
    public final /* synthetic */ C0QRN b;

    @Override // java.lang.Runnable
    public final void run() {
        C0QRN c0qrn;
        Banner banner;
        C0QPR c0qpr;
        Banner banner2 = this.b.e;
        Rect rect = new Rect();
        int i = C0QRN.f;
        View itemView = this.b.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        boolean z = false;
        if (ViewCompat.isAttachedToWindow(itemView)) {
            while (itemView.getVisibility() == 0 && itemView.getAlpha() >= 1.0E-6f) {
                if (itemView.getId() != R.id.content) {
                    Object parent = itemView.getParent();
                    if (parent instanceof View) {
                        itemView = (View) parent;
                    }
                }
                if (this.b.itemView.getGlobalVisibleRect(rect) && !rect.isEmpty()) {
                    z = true;
                }
            }
        }
        if (banner2 != null) {
            if (z && !this.a && (banner = (c0qrn = this.b).e) != null && (c0qpr = c0qrn.a) != null) {
                c0qpr.LIZIZ(banner, c0qrn.d + 1);
            }
            this.a = z;
        }
        TimonTransmit.android_view_View_postDelayed(this.b.itemView, this, 250L);
    }

    public C0QRO(C0QRN c0qrn) {
        this.b = c0qrn;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.a = false;
        TimonTransmit.android_view_View_removeCallbacks(this.b.itemView, this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.a = false;
        TimonTransmit.android_view_View_removeCallbacks(this.b.itemView, this);
        run();
    }
}
