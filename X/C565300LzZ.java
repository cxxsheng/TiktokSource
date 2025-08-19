package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.watchlater.experiment.WatchLaterPageOptExperiment;
import com.ss.android.ugc.aweme.watchlater.settings.WatchLaterWatchFinishedSettings;
import com.ss.ugc.aweme.PlayProgressStruct;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LzZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C565300LzZ {
    public static final boolean LIZ(Aweme aweme) {
        int duration;
        if (aweme == null) {
            return false;
        }
        PlayProgressStruct playProgressStruct = aweme.playProgress;
        if (playProgressStruct != null && playProgressStruct.watchTimes > 0) {
            return true;
        }
        Video video = aweme.getVideo();
        if (video != null) {
            duration = video.getDuration();
        } else {
            duration = 0;
        }
        long j = 0;
        if (WatchLaterPageOptExperiment.LIZIZ) {
            Map map = (Map) WatchLaterWatchFinishedSettings.LIZ.getValue();
            if (map == null) {
                return false;
            }
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                if (duration <= Integer.parseInt((String) key) * 1000) {
                    PlayProgressStruct playProgressStruct2 = aweme.playProgress;
                    if (playProgressStruct2 != null) {
                        j = playProgressStruct2.playProgress;
                    }
                    if (duration - ((int) j) > ((Number) entry.getValue()).intValue() * 1000) {
                        return false;
                    }
                    return true;
                }
            }
            return false;
        }
        if (duration <= 0) {
            return false;
        }
        PlayProgressStruct playProgressStruct3 = aweme.playProgress;
        if (playProgressStruct3 != null) {
            j = playProgressStruct3.playProgress;
        }
        if (((int) j) / duration < C234300oc.LIZ) {
            return false;
        }
        return true;
    }
}
