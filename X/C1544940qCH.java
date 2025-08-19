package X;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0qCH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1544940qCH implements SSWebView.WebViewEventDelegate {
    public static final /* synthetic */ KProperty[] LJIIIZ;
    public static final String LJIIJ;
    public C1544950qCI[] LIZ;
    public boolean LIZIZ;
    public long LIZJ;
    public final Context LIZLLL;
    public final Lazy LJ;
    public final SSWebView LJFF;
    public boolean LJI = true;
    public boolean LJII = false;
    public View.OnTouchListener LJIIIIZZ = null;

    @Override // com.bytedance.ies.bullet.kit.web.SSWebView.WebViewEventDelegate
    public final boolean hasClickInTimeInterval() {
        if (System.currentTimeMillis() - this.LIZJ < this.LJFF.getTimeInterval()) {
            return true;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C1544940qCH.class), "lastClickDetector", "getLastClickDetector()Landroid/view/GestureDetector;");
        Reflection.property1(propertyReference1Impl);
        LJIIIZ = new KProperty[]{propertyReference1Impl};
        LJIIJ = C1544940qCH.class.getSimpleName();
    }

    public C1544940qCH(SSWebView sSWebView) {
        this.LJFF = sSWebView;
        Context context = sSWebView.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "webView.context");
        this.LIZLLL = context.getApplicationContext();
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
    }

    @Override // com.bytedance.ies.bullet.kit.web.SSWebView.WebViewEventDelegate
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (motionEvent.getActionMasked() == 0) {
            this.LIZIZ = false;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.LJFF, new int[2]);
            double dPx2dip = UIUtils.px2dip(this.LIZLLL, motionEvent.getRawX() - r7[0]);
            double dPx2dip2 = UIUtils.px2dip(this.LIZLLL, motionEvent.getRawY() - r7[1]);
            C1544950qCI[] c1544950qCIArr = this.LIZ;
            if (c1544950qCIArr != null) {
                for (C1544950qCI c1544950qCI : c1544950qCIArr) {
                    if (dPx2dip >= c1544950qCI.LIZLLL() && dPx2dip <= c1544950qCI.LIZLLL() + c1544950qCI.LIZJ() && dPx2dip2 >= c1544950qCI.LJ() && dPx2dip2 <= c1544950qCI.LJ() + c1544950qCI.LIZ()) {
                        z = true;
                        break;
                    }
                }
                z = false;
                this.LIZIZ = z;
            } else {
                z = false;
                this.LIZIZ = z;
            }
        }
        if (this.LIZIZ) {
            this.LJFF.requestDisallowInterceptTouchEvent(true);
        }
        if (this.LJFF.h) {
            Lazy lazy = this.LJ;
            KProperty[] kPropertyArr = LJIIIZ;
            ((GestureDetector) lazy.getValue()).onTouchEvent(motionEvent);
            View.OnTouchListener onTouchListener = this.LJIIIIZZ;
            if (onTouchListener != null) {
                onTouchListener.onTouch(this.LJFF, motionEvent);
            }
        }
        if (this.LJII) {
            if (this.LJI) {
                this.LJFF.requestDisallowInterceptTouchEvent(true);
            } else if (motionEvent.getAction() == 2) {
                return true;
            }
            return SSWebView.WebViewEventDelegate.DefaultImpls.onTouchEvent(this, motionEvent);
        }
        return SSWebView.WebViewEventDelegate.DefaultImpls.onTouchEvent(this, motionEvent);
    }

    @Override // com.bytedance.ies.bullet.kit.web.SSWebView.WebViewEventDelegate
    public final boolean canScrollVertically(int i, boolean z) {
        if (this.LJII) {
            if (this.LJI && z) {
                return true;
            }
            return false;
        }
        return SSWebView.WebViewEventDelegate.DefaultImpls.canScrollVertically(this, i, z);
    }
}
