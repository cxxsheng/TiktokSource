package X;

import android.view.ViewTreeObserver;
import com.bytedance.android.format.live.rips.api.IFormatLiveMessageApi;

/* renamed from: X.1DyI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC2277391DyI implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ C2277851Dz2 a;

    public ViewTreeObserverOnGlobalLayoutListenerC2277391DyI(C2277851Dz2 c2277851Dz2) {
        this.a = c2277851Dz2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        C2277851Dz2 c2277851Dz2 = this.a;
        if (c2277851Dz2.n != c2277851Dz2.a.getHeight()) {
            C2277851Dz2 c2277851Dz22 = this.a;
            c2277851Dz22.n = c2277851Dz22.a.getHeight();
            IFormatLiveMessageApi iFormatLiveMessageApi = this.a.k;
            if (iFormatLiveMessageApi != null) {
                iFormatLiveMessageApi.tryScrollToBottomWhenMessageUpdate();
            }
        }
    }
}
