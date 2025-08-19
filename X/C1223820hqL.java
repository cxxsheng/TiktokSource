package X;

import android.view.MotionEvent;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hqL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1223820hqL implements SSWebView.WebViewEventDelegate {
    public final SSWebView LIZ;
    public final int LIZIZ;
    public float LIZJ;
    public boolean LIZLLL;

    @Override // com.bytedance.ies.bullet.kit.web.SSWebView.WebViewEventDelegate
    public final boolean hasClickInTimeInterval() {
        return SSWebView.WebViewEventDelegate.DefaultImpls.hasClickInTimeInterval(this);
    }

    @Override // com.bytedance.ies.bullet.kit.web.SSWebView.WebViewEventDelegate
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float rawY = event.getRawY() - this.LIZJ;
                    if (rawY > 0.0f && this.LIZLLL) {
                        this.LIZ.setY(Math.min(this.LIZIZ, rawY));
                    }
                }
            } else {
                this.LIZLLL = false;
                this.LIZ.setY(0.0f);
            }
        } else {
            this.LIZJ = event.getRawY();
        }
        return SSWebView.WebViewEventDelegate.DefaultImpls.onTouchEvent(this, event);
    }

    @Override // com.bytedance.ies.bullet.kit.web.SSWebView.WebViewEventDelegate
    public final boolean canScrollVertically(int i, boolean z) {
        return SSWebView.WebViewEventDelegate.DefaultImpls.canScrollVertically(this, i, z);
    }

    public C1223820hqL(SSWebView webView, int i) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        this.LIZ = webView;
        this.LIZIZ = i;
    }
}
