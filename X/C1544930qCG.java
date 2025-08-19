package X;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qCG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1544930qCG implements SSWebView.WebViewEventDelegate {
    public static final String LJIIIZ = C1544930qCG.class.getSimpleName();
    public final SSWebView LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public View.OnTouchListener LIZLLL;
    public C1098390ea2[] LJ;
    public boolean LJFF;
    public long LJI;
    public final Context LJII;
    public final Lazy LJIIIIZZ;

    @Override // com.bytedance.ies.bullet.kit.web.SSWebView.WebViewEventDelegate
    public final boolean hasClickInTimeInterval() {
        if (System.currentTimeMillis() - this.LJI < this.LIZ.getTimeInterval()) {
            return true;
        }
        return false;
    }

    public C1544930qCG(SSWebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        this.LIZ = webView;
        this.LIZIZ = true;
        this.LIZJ = false;
        this.LIZLLL = null;
        this.LJII = webView.getContext().getApplicationContext();
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 74));
    }

    @Override // com.bytedance.ies.bullet.kit.web.SSWebView.WebViewEventDelegate
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getActionMasked() == 0) {
            boolean z = false;
            this.LJFF = false;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.LIZ, new int[2]);
            double dPx2dip = UIUtils.px2dip(this.LJII, event.getRawX() - r9[0]);
            double dPx2dip2 = UIUtils.px2dip(this.LJII, event.getRawY() - r9[1]);
            C1098390ea2[] c1098390ea2Arr = this.LJ;
            if (c1098390ea2Arr != null) {
                int length = c1098390ea2Arr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    C1098390ea2 c1098390ea2 = c1098390ea2Arr[i];
                    if (dPx2dip >= c1098390ea2.LIZLLL() && dPx2dip <= c1098390ea2.LIZLLL() + c1098390ea2.LIZJ() && dPx2dip2 >= c1098390ea2.LJ() && dPx2dip2 <= c1098390ea2.LJ() + c1098390ea2.LIZ()) {
                        z = true;
                        break;
                    }
                    i++;
                }
            }
            this.LJFF = z;
        }
        if (this.LJFF) {
            this.LIZ.requestDisallowInterceptTouchEvent(true);
        }
        if (this.LIZ.h) {
            ((GestureDetector) this.LJIIIIZZ.getValue()).onTouchEvent(event);
            View.OnTouchListener onTouchListener = this.LIZLLL;
            if (onTouchListener != null) {
                onTouchListener.onTouch(this.LIZ, event);
            }
        }
        if (this.LIZJ) {
            if (this.LIZIZ) {
                this.LIZ.requestDisallowInterceptTouchEvent(true);
            } else if (event.getAction() == 2) {
                return true;
            }
            return SSWebView.WebViewEventDelegate.DefaultImpls.onTouchEvent(this, event);
        }
        return SSWebView.WebViewEventDelegate.DefaultImpls.onTouchEvent(this, event);
    }

    @Override // com.bytedance.ies.bullet.kit.web.SSWebView.WebViewEventDelegate
    public final boolean canScrollVertically(int i, boolean z) {
        if (this.LIZJ) {
            if (this.LIZIZ && z) {
                return true;
            }
            return false;
        }
        return SSWebView.WebViewEventDelegate.DefaultImpls.canScrollVertically(this, i, z);
    }
}
