package X;

import Y.ARunnableS372S0100000_36;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.sticker.widget.CheckableImageView;
import t.TimonTransmit;

/* renamed from: X.0xWr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final /* synthetic */ class RunnableC1826780xWr implements Runnable {
    public final /* synthetic */ CheckableImageView a;
    public final /* synthetic */ int b = CameraPositionSearchWaitTime.DEFAULT;

    @Override // java.lang.Runnable
    public final void run() {
        CheckableImageView checkableImageView = this.a;
        int i = this.b;
        InterfaceC1826820xWv interfaceC1826820xWv = checkableImageView.a;
        if (interfaceC1826820xWv != null) {
            interfaceC1826820xWv.onStateChange(1);
        }
        TimonTransmit.android_view_View_postDelayed(checkableImageView, new ARunnableS372S0100000_36(checkableImageView, 7), i / 2);
    }
}
