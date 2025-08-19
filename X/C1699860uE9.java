package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.mix.experiment.EpisodeSegment;

@ABKey("mix_video_panel_episode_segment_list")
/* renamed from: X.0uE9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1699860uE9 {
    public static final EpisodeSegment[] LIZ;
    public static final boolean LIZIZ;

    static {
        EpisodeSegment.Companion.getClass();
        boolean z = false;
        EpisodeSegment[] episodeSegmentArr = (EpisodeSegment[]) ABManager.getInstance().getValueSafely(true, "mix_video_panel_episode_segment_list", 31744, EpisodeSegment[].class, new EpisodeSegment[]{C1699870uEA.LIZ(20, 21, 10), C1699870uEA.LIZ(21, 51, 10), C1699870uEA.LIZ(51, 301, 20), C1699870uEA.LIZ(301, 100001, 40)});
        LIZ = episodeSegmentArr;
        if (episodeSegmentArr != null) {
            z = true;
        }
        LIZIZ = z;
    }
}
