package X;

import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.IndicatorAndLyricsDelegate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1AuG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class RunnableC2198451AuG implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ IndicatorAndLyricsDelegate a;

    public RunnableC2198451AuG(IndicatorAndLyricsDelegate indicatorAndLyricsDelegate) {
        this.a = indicatorAndLyricsDelegate;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.LIZIZ.isAdded()) {
            this.a.LIZIZ.vV();
        }
    }
}
