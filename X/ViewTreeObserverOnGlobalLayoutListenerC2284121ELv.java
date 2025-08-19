package X;

import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.popup.LiveBasePopup;

/* renamed from: X.1ELv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC2284121ELv implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ LiveBasePopup a;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.LJ().getViewTreeObserver(), this);
        LiveBasePopup liveBasePopup = this.a;
        liveBasePopup.h = liveBasePopup.LJ().getWidth();
        LiveBasePopup liveBasePopup2 = this.a;
        liveBasePopup2.i = liveBasePopup2.LJ().getHeight();
        this.a.getClass();
        LiveBasePopup liveBasePopup3 = this.a;
        liveBasePopup3.v = false;
        if (liveBasePopup3.LJII()) {
            LiveBasePopup liveBasePopup4 = this.a;
            if (liveBasePopup4.w) {
                int i = liveBasePopup4.h;
                int i2 = liveBasePopup4.i;
                View view = liveBasePopup4.p;
                int i3 = liveBasePopup4.q;
                int i4 = liveBasePopup4.r;
                int i5 = liveBasePopup4.s;
                int i6 = liveBasePopup4.f6902t;
                if (liveBasePopup4.a != null) {
                    liveBasePopup4.a.update(view, LiveBasePopup.LIZIZ(i4, i, i5, view), LiveBasePopup.LIZJ(i3, i2, i6, view), i, i2);
                }
            }
        }
    }

    public ViewTreeObserverOnGlobalLayoutListenerC2284121ELv(LiveBasePopup liveBasePopup) {
        this.a = liveBasePopup;
    }
}
