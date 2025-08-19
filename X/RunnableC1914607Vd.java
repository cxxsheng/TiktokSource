package X;

import android.graphics.Bitmap;
import android.view.ViewGroup;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.view.BlurImageView;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.preview.replay.PaidReplayLVideoTheaterMaskView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.07Vd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class RunnableC1914607Vd implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ PaidReplayLVideoTheaterMaskView a;
    public final /* synthetic */ Bitmap b;
    public final /* synthetic */ int c;

    public RunnableC1914607Vd(PaidReplayLVideoTheaterMaskView paidReplayLVideoTheaterMaskView, Bitmap bitmap, int i) {
        this.a = paidReplayLVideoTheaterMaskView;
        this.b = bitmap;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Integer numValueOf;
        BlurImageView blurImageView;
        PaidReplayLVideoTheaterMaskView paidReplayLVideoTheaterMaskView = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("blur size: width ");
        ViewGroup viewGroup = this.a.c;
        Integer numValueOf2 = null;
        if (viewGroup != null) {
            numValueOf = Integer.valueOf(viewGroup.getWidth());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", height ");
        ViewGroup viewGroup2 = this.a.c;
        if (viewGroup2 != null) {
            numValueOf2 = Integer.valueOf(viewGroup2.getHeight());
        }
        sb.append(numValueOf2);
        ALogger.d(paidReplayLVideoTheaterMaskView.k, StringBuilderCache.release(sb));
        BlurImageView blurImageView2 = this.a.p;
        if (blurImageView2 != null && blurImageView2.getWidth() > 0 && (blurImageView = this.a.p) != null && blurImageView.getHeight() > 0) {
            BlurImageView blurImageView3 = this.a.p;
            if (blurImageView3 != null) {
                blurImageView3.setBackground(this.b);
                return;
            }
            return;
        }
        int i = this.c;
        if (i > 3) {
            i = 3;
        } else if (i <= 0) {
            return;
        }
        BlurImageView blurImageView4 = this.a.p;
        if (blurImageView4 != null) {
            blurImageView4.requestLayout();
        }
        PaidReplayLVideoTheaterMaskView paidReplayLVideoTheaterMaskView2 = this.a;
        Bitmap bitmap = this.b;
        int i2 = i - 1;
        BlurImageView blurImageView5 = paidReplayLVideoTheaterMaskView2.p;
        if (blurImageView5 == null) {
            return;
        }
        TimonTransmit.android_view_View_post(blurImageView5, new RunnableC1914607Vd(paidReplayLVideoTheaterMaskView2, bitmap, i2));
    }
}
