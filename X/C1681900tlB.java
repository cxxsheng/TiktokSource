package X;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.TTVideoPlayerManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tlB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1681900tlB {
    public final CustomizedUISeekBar LIZ;
    public final TTVideoPlayerManager LIZIZ;
    public final LinearLayout LIZJ;
    public final TextView LIZLLL;
    public final TextView LJ;
    public final View LJFF;

    public C1681900tlB(CustomizedUISeekBar mSeekBar, TTVideoPlayerManager mPlayerManager, LinearLayout videoDuration, TextView mCurrentSeekVideoTimeView, TextView mTotalVideoTimeView, View mDurationDiagonal) {
        Intrinsics.checkNotNullParameter(mSeekBar, "mSeekBar");
        Intrinsics.checkNotNullParameter(mPlayerManager, "mPlayerManager");
        Intrinsics.checkNotNullParameter(videoDuration, "videoDuration");
        Intrinsics.checkNotNullParameter(mCurrentSeekVideoTimeView, "mCurrentSeekVideoTimeView");
        Intrinsics.checkNotNullParameter(mTotalVideoTimeView, "mTotalVideoTimeView");
        Intrinsics.checkNotNullParameter(mDurationDiagonal, "mDurationDiagonal");
        this.LIZ = mSeekBar;
        this.LIZIZ = mPlayerManager;
        this.LIZJ = videoDuration;
        this.LIZLLL = mCurrentSeekVideoTimeView;
        this.LJ = mTotalVideoTimeView;
        this.LJFF = mDurationDiagonal;
    }
}
