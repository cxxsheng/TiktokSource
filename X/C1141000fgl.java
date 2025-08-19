package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeActivity;
import com.ss.android.ugc.aweme.specact.interactVideo.InteractVideoService;

/* renamed from: X.0fgl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1141000fgl {
    public static boolean LIZ(Aweme aweme) {
        String activityId = null;
        if (aweme != null && aweme.getAwemeActivity() != null) {
            AwemeActivity awemeActivity = aweme.getAwemeActivity();
            if (awemeActivity != null) {
                activityId = awemeActivity.getActivityId();
            }
            if (!TextUtils.isEmpty(activityId)) {
                return InteractVideoService.LIZLLL().LIZIZ(aweme);
            }
            return false;
        }
        return false;
    }
}
