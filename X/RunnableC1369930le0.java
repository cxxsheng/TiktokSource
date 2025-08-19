package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.livephoto.LivePhotoEditIndicator;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0le0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class RunnableC1369930le0 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ LivePhotoEditIndicator a;

    public RunnableC1369930le0(LivePhotoEditIndicator livePhotoEditIndicator) {
        this.a = livePhotoEditIndicator;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String liveStateText;
        this.a.animate().cancel();
        LivePhotoEditIndicator livePhotoEditIndicator = this.a;
        TimonTransmit.android_view_View_removeCallbacks(livePhotoEditIndicator, livePhotoEditIndicator.h);
        LivePhotoEditIndicator livePhotoEditIndicator2 = this.a;
        Integer num = livePhotoEditIndicator2.d;
        if (num == null) {
            return;
        }
        Intrinsics.checkNotNull(num);
        int iIntValue = num.intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                if (iIntValue != 3) {
                    liveStateText = "";
                } else {
                    liveStateText = this.a.getStaticStateText();
                }
            } else {
                liveStateText = this.a.getLoopStateText();
            }
        } else {
            liveStateText = this.a.getLiveStateText();
        }
        livePhotoEditIndicator2.setText(liveStateText);
        this.a.setAlpha(1.0f);
        this.a.setVisibility(0);
        LivePhotoEditIndicator livePhotoEditIndicator3 = this.a;
        TimonTransmit.android_view_View_postDelayed(livePhotoEditIndicator3, livePhotoEditIndicator3.h, 1000L);
        LivePhotoEditIndicator livePhotoEditIndicator4 = this.a;
        C1473905j4.LIZ(livePhotoEditIndicator4, livePhotoEditIndicator4.getText().toString());
    }
}
