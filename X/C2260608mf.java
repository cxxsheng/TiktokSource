package X;

import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;

/* renamed from: X.08mf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2260608mf implements IVideoFloatManager.VideoFloatManagerListener {
    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
    public final void onClick() {
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
    public final void onMuteButtonClick(boolean z) {
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
    public final void onReturnClick() {
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
    public final void onShow() {
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
    public final void LJI() {
        IVideoFloatManager.VideoFloatManagerListener.DefaultImpls.onViewReleased(this);
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
    public final void onClose(boolean z) {
        if (z) {
            EventCenter.enqueueEvent(new Event("live_local_life_float_window_close", System.currentTimeMillis(), null));
        }
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
    public final void LIZIZ(int i, int i2, int i3, int i4) {
        IVideoFloatManager.VideoFloatManagerListener.DefaultImpls.onShow(this, i, i2, i3, i4);
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
    public final void LJJIJLIJ(int i, int i2, int i3, int i4) {
        IVideoFloatManager.VideoFloatManagerListener.DefaultImpls.onViewPositionChanged(this, i, i2, i3, i4);
    }
}
