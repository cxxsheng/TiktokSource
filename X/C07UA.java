package X;

import android.graphics.Bitmap;
import com.bytedance.android.livesdk.chatroom.view.BlurImageView;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.common.container.PaidReplayRoomWatchEndView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.07UA, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07UA implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ PaidReplayRoomWatchEndView a;
    public final /* synthetic */ Bitmap b;
    public final /* synthetic */ Integer c;

    public C07UA(PaidReplayRoomWatchEndView paidReplayRoomWatchEndView, Bitmap bitmap, Integer num) {
        this.a = paidReplayRoomWatchEndView;
        this.b = bitmap;
        this.c = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BlurImageView mMask;
        PaidReplayRoomWatchEndView paidReplayRoomWatchEndView = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("blur size: width ");
        sb.append(this.a.getWidth());
        sb.append(", height ");
        sb.append(this.a.getHeight());
        paidReplayRoomWatchEndView.D1(StringBuilderCache.release(sb));
        BlurImageView mMask2 = this.a.getMMask();
        int iIntValue = 0;
        if (mMask2 != null && mMask2.getWidth() > 0 && (mMask = this.a.getMMask()) != null && mMask.getHeight() > 0) {
            BlurImageView mMask3 = this.a.getMMask();
            if (mMask3 != null) {
                mMask3.setBackground(this.b);
            }
            this.a.l = true;
            return;
        }
        Integer num = this.c;
        if (num != null && num.intValue() >= 3) {
            return;
        }
        BlurImageView mMask4 = this.a.getMMask();
        if (mMask4 != null) {
            mMask4.requestLayout();
        }
        PaidReplayRoomWatchEndView paidReplayRoomWatchEndView2 = this.a;
        Bitmap bitmap = this.b;
        Integer num2 = this.c;
        if (num2 != null) {
            iIntValue = num2.intValue();
        }
        Integer numValueOf = Integer.valueOf(iIntValue + 1);
        BlurImageView mMask5 = paidReplayRoomWatchEndView2.getMMask();
        if (mMask5 == null) {
            return;
        }
        TimonTransmit.android_view_View_post(mMask5, new C07UA(paidReplayRoomWatchEndView2, bitmap, numValueOf));
    }
}
