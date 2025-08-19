package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.ui.LivePureVideoPlayFragment;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kQX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1323140kQX {
    @JvmStatic
    public static LivePureVideoPlayFragment LIZ(Aweme aweme, long j, int i) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Bundle bundle = new Bundle();
        bundle.putSerializable("live_pure_video_play_aweme_data", aweme);
        bundle.putLong("audio_addr_wrapper", j);
        bundle.putInt("video_play_user_type", i);
        LivePureVideoPlayFragment livePureVideoPlayFragment = new LivePureVideoPlayFragment();
        livePureVideoPlayFragment.setArguments(bundle);
        return livePureVideoPlayFragment;
    }
}
