package X;

import android.graphics.Bitmap;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.view.BlurImageView;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.PaidRoomTempWatchEndView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.07U9, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07U9 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ PaidRoomTempWatchEndView a;
    public final /* synthetic */ Bitmap b;
    public final /* synthetic */ Integer c;

    public C07U9(PaidRoomTempWatchEndView paidRoomTempWatchEndView, Bitmap bitmap, Integer num) {
        this.a = paidRoomTempWatchEndView;
        this.b = bitmap;
        this.c = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BlurImageView mIvPayPerformWatchEndBlurStream;
        PaidRoomTempWatchEndView paidRoomTempWatchEndView = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("blur size: width ");
        sb.append(this.a.getWidth());
        sb.append(", height ");
        sb.append(this.a.getHeight());
        paidRoomTempWatchEndView.LIZIZ(StringBuilderCache.release(sb));
        BlurImageView mIvPayPerformWatchEndBlurStream2 = this.a.getMIvPayPerformWatchEndBlurStream();
        int iIntValue = 0;
        if (mIvPayPerformWatchEndBlurStream2 != null && mIvPayPerformWatchEndBlurStream2.getWidth() > 0 && (mIvPayPerformWatchEndBlurStream = this.a.getMIvPayPerformWatchEndBlurStream()) != null && mIvPayPerformWatchEndBlurStream.getHeight() > 0) {
            HSImageView mIvPayPerformWatchEndBlurStream22 = this.a.getMIvPayPerformWatchEndBlurStream2();
            if (mIvPayPerformWatchEndBlurStream22 != null) {
                UtilityKotlinExtentionsKt.LJIL(mIvPayPerformWatchEndBlurStream22);
            }
            BlurImageView mIvPayPerformWatchEndBlurStream3 = this.a.getMIvPayPerformWatchEndBlurStream();
            if (mIvPayPerformWatchEndBlurStream3 != null) {
                mIvPayPerformWatchEndBlurStream3.setBackground(this.b);
            }
            this.a.l = true;
            return;
        }
        Integer num = this.c;
        if (num != null && num.intValue() >= 3) {
            return;
        }
        BlurImageView mIvPayPerformWatchEndBlurStream4 = this.a.getMIvPayPerformWatchEndBlurStream();
        if (mIvPayPerformWatchEndBlurStream4 != null) {
            mIvPayPerformWatchEndBlurStream4.requestLayout();
        }
        PaidRoomTempWatchEndView paidRoomTempWatchEndView2 = this.a;
        Bitmap bitmap = this.b;
        Integer num2 = this.c;
        if (num2 != null) {
            iIntValue = num2.intValue();
        }
        Integer numValueOf = Integer.valueOf(iIntValue + 1);
        paidRoomTempWatchEndView2.getClass();
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        BlurImageView mIvPayPerformWatchEndBlurStream5 = paidRoomTempWatchEndView2.getMIvPayPerformWatchEndBlurStream();
        if (mIvPayPerformWatchEndBlurStream5 == null) {
            return;
        }
        TimonTransmit.android_view_View_post(mIvPayPerformWatchEndBlurStream5, new C07U9(paidRoomTempWatchEndView2, bitmap, numValueOf));
    }
}
