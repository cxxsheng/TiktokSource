package X;

import android.media.MediaPlayer;
import com.GlobalProxyLancet;
import com.bytedance.android.live.soloktv.fragment.SoloKtvSegmentSelectFragment;
import com.bytedance.android.live.soloktv.view.FragmentSelectView;
import com.bytedance.android.live.soloktv.view.SegmentSelectResult;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Phe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC656110Phe implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ SoloKtvSegmentSelectFragment a;

    public RunnableC656110Phe(SoloKtvSegmentSelectFragment soloKtvSegmentSelectFragment) {
        this.a = soloKtvSegmentSelectFragment;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException {
        long currentPosition;
        MediaPlayer mediaPlayer;
        SegmentSelectResult selectResult;
        MediaPlayer mediaPlayer2 = this.a.p;
        long jLIZIZ = 0;
        if (mediaPlayer2 != null) {
            currentPosition = mediaPlayer2.getCurrentPosition();
        } else {
            currentPosition = 0;
        }
        FragmentSelectView fragmentSelectView = this.a.f6185m;
        if (fragmentSelectView != null && (selectResult = fragmentSelectView.getSelectResult()) != null) {
            jLIZIZ = selectResult.LIZIZ();
        }
        if (currentPosition > jLIZIZ && (mediaPlayer = this.a.p) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_pause(mediaPlayer);
        }
        SoloKtvSegmentSelectFragment soloKtvSegmentSelectFragment = this.a;
        soloKtvSegmentSelectFragment.f6186t.postDelayed(new RunnableC656110Phe(soloKtvSegmentSelectFragment), 100L);
    }
}
