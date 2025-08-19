package X;

import Y.AUListenerS192S0100000_4;
import android.animation.ValueAnimator;
import com.ss.android.ugc.aweme.poi.ui.detail.component.PoiCommentLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import t.TimonTransmit;

/* renamed from: X.07ic, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class RunnableC1980707ic implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ PoiCommentLayout a;

    public RunnableC1980707ic(PoiCommentLayout poiCommentLayout) {
        this.a = poiCommentLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.a.getHeight(), 0);
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(this.a, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        valueAnimatorOfInt.start();
        final PoiCommentLayout poiCommentLayout = this.a;
        TimonTransmit.android_view_View_postDelayed(poiCommentLayout, new Runnable() { // from class: X.07id
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                poiCommentLayout.setVisibility(8);
            }
        }, 300L);
    }
}
