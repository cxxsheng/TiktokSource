package X;

import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;

/* renamed from: X.10LA, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10LA {
    public static final /* synthetic */ int LIZ = 0;

    public static AwemeListPanelParams.ShareFeedStreamType LIZ(Integer num) {
        if (num != null) {
            if (num.intValue() == 0) {
                return AwemeListPanelParams.ShareFeedStreamType.UNKNOWN;
            }
            if (num.intValue() == 1) {
                return AwemeListPanelParams.ShareFeedStreamType.RECOMMEND;
            }
            if (num.intValue() == 2) {
                return AwemeListPanelParams.ShareFeedStreamType.PUBLISH;
            }
            if (num.intValue() == 3) {
                return AwemeListPanelParams.ShareFeedStreamType.FAVORITE;
            }
            if (num.intValue() == 4) {
                return AwemeListPanelParams.ShareFeedStreamType.CHALLENGE_LIST;
            }
            if (num.intValue() == 5) {
                return AwemeListPanelParams.ShareFeedStreamType.MEDIA_LIST;
            }
            if (num.intValue() == 6) {
                return AwemeListPanelParams.ShareFeedStreamType.SEARCH_LIST;
            }
            if (num.intValue() == 7) {
                return AwemeListPanelParams.ShareFeedStreamType.LIVE;
            }
            if (num.intValue() == 8) {
                return AwemeListPanelParams.ShareFeedStreamType.LONG_VIDEO;
            }
        }
        return AwemeListPanelParams.ShareFeedStreamType.UNKNOWN;
    }
}
