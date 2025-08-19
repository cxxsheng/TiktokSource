package X;

import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.playable.FeedPlayableModel;
import com.ss.android.ugc.aweme.feed.model.playable.InteractiveVideoInfo;
import com.ss.android.ugc.aweme.feed.model.playable.LightTask;
import com.ss.android.ugc.aweme.feed.model.playable.MaskModel;
import com.ss.android.ugc.aweme.feed.model.playable.TransformBarModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19I8, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19I8 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(AwemeRawAd awemeRawAd) {
        FeedPlayableModel feedPlayable;
        LightTask lightTask;
        String taskId;
        String popupUrl;
        if (awemeRawAd == null || (feedPlayable = awemeRawAd.getFeedPlayable()) == null || (lightTask = feedPlayable.getLightTask()) == null || (taskId = lightTask.getTaskId()) == null || taskId.length() == 0 || (popupUrl = lightTask.getPopupUrl()) == null || popupUrl.length() == 0) {
            return false;
        }
        return true;
    }

    public static MaskModel LIZIZ(AwemeRawAd awemeRawAd) {
        InteractiveVideoInfo interactiveVideoInfo;
        if (awemeRawAd != null) {
            if (awemeRawAd.isFeedPlayable()) {
                FeedPlayableModel feedPlayable = awemeRawAd.getFeedPlayable();
                if (feedPlayable != null) {
                    return feedPlayable.getMaskModel();
                }
                return null;
            }
            if (awemeRawAd.isInteractiveVideo() && (interactiveVideoInfo = awemeRawAd.getInteractiveVideoInfo()) != null) {
                return interactiveVideoInfo.getMaskModel();
            }
            return null;
        }
        return null;
    }

    public static TransformBarModel LIZJ(AwemeRawAd awemeRawAd) {
        InteractiveVideoInfo interactiveVideoInfo;
        Intrinsics.checkNotNullParameter(awemeRawAd, "awemeRawAd");
        if (awemeRawAd.isFeedPlayable()) {
            FeedPlayableModel feedPlayable = awemeRawAd.getFeedPlayable();
            if (feedPlayable != null) {
                return feedPlayable.getTransformBarModel();
            }
            return null;
        }
        if (awemeRawAd.isInteractiveVideo() && (interactiveVideoInfo = awemeRawAd.getInteractiveVideoInfo()) != null) {
            return interactiveVideoInfo.getTransformBarModel();
        }
        return null;
    }
}
