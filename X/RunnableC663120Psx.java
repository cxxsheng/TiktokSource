package X;

import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.SeatAnimationView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Psx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC663120Psx implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C663160Pt1 a;

    public RunnableC663120Psx(C663160Pt1 c663160Pt1, int i) {
        this.a = c663160Pt1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.getClass();
        C663160Pt1 c663160Pt1 = this.a;
        if ((c663160Pt1.LJIIZILJ() == MicSeatScene.VIDEO_LINK || c663160Pt1.LJIIZILJ() == MicSeatScene.VIDEO_LINK_EQUAL || c663160Pt1.LJIIZILJ() == MicSeatScene.AUDIO_LINK_C_POSITION_V2 || c663160Pt1.LJIIZILJ() == MicSeatScene.AUDIO_LINK_C_POSITION || c663160Pt1.LJIIZILJ() == MicSeatScene.AUDIO_LINK_HEAD_RADIO) && (!(c663160Pt1 instanceof C662890Psa))) {
            int iMin = Math.min(c663160Pt1.LJIILLIIL().getWidth(), c663160Pt1.LJIILLIIL().getHeight());
            SeatAnimationView seatAnimationViewLJJIFFI = c663160Pt1.LJJIFFI();
            double d = iMin;
            int i = (int) (0.528d * d);
            seatAnimationViewLJJIFFI.f5842m = i;
            seatAnimationViewLJJIFFI.n = i;
            SeatAnimationView.LJFF(i, i, seatAnimationViewLJJIFFI.d);
            if (c663160Pt1 instanceof C663140Psz) {
                SeatAnimationView seatAnimationViewLJJIFFI2 = c663160Pt1.LJJIFFI();
                int iLIZJ = C1621630sBy.LIZJ(62.0f);
                int iLIZJ2 = C1621630sBy.LIZJ(62.0f);
                seatAnimationViewLJJIFFI2.o = iLIZJ;
                seatAnimationViewLJJIFFI2.p = iLIZJ2;
                SeatAnimationView.LJFF(iLIZJ, iLIZJ2, seatAnimationViewLJJIFFI2.e);
            } else {
                SeatAnimationView seatAnimationViewLJJIFFI3 = c663160Pt1.LJJIFFI();
                int i2 = (int) (d * 0.71d);
                seatAnimationViewLJJIFFI3.o = i2;
                seatAnimationViewLJJIFFI3.p = i2;
                SeatAnimationView.LJFF(i2, i2, seatAnimationViewLJJIFFI3.e);
            }
            SeatAnimationView seatAnimationViewLJJIFFI4 = c663160Pt1.LJJIFFI();
            seatAnimationViewLJJIFFI4.q = i;
            seatAnimationViewLJJIFFI4.r = i;
            SeatAnimationView.LJFF(i, i, seatAnimationViewLJJIFFI4.f);
        }
    }
}
