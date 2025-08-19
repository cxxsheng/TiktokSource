package X;

import android.view.ViewConfiguration;
import com.bytedance.android.live.profit.scoreboard.ScoreboardBannerView;

/* renamed from: X.17sr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21211417sr {
    public final int LIZ;
    public C1478970oTs LIZIZ = new C1478970oTs(0.0f, 0.0f);
    public C1478970oTs LIZJ = new C1478970oTs(0.0f, 0.0f);
    public final /* synthetic */ ScoreboardBannerView LIZLLL;

    public C21211417sr(ScoreboardBannerView scoreboardBannerView) {
        this.LIZLLL = scoreboardBannerView;
        this.LIZ = ViewConfiguration.get(scoreboardBannerView.getContext()).getScaledTouchSlop();
    }
}
