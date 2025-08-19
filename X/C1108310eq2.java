package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;

/* renamed from: X.0eq2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1108310eq2 {
    public static final /* synthetic */ int LIZ = 0;

    public static C03O8 LIZ(Aweme aweme, VideoItemParams videoItemParams) {
        FeedParam feedParamLJJ;
        FeedParam feedParamLJJ2;
        C03O8 c03o8 = new C03O8();
        FeedParam feedParamLJJ3 = null;
        if (videoItemParams != null) {
            feedParamLJJ = videoItemParams.LJJ();
        } else {
            feedParamLJJ = null;
        }
        c03o8.LIZ(new C1691120u03("", feedParamLJJ, aweme));
        c03o8.LIZ(new C1692870u2s(aweme, ""));
        c03o8.LIZ(new C1692920u2x(aweme, ""));
        if (videoItemParams != null) {
            feedParamLJJ2 = videoItemParams.LJJ();
        } else {
            feedParamLJJ2 = null;
        }
        c03o8.LIZ(new C1691490u0e(feedParamLJJ2, ""));
        if (videoItemParams != null) {
            feedParamLJJ3 = videoItemParams.LJJ();
        }
        c03o8.LIZ(new C1691480u0d("", feedParamLJJ3, aweme));
        return c03o8;
    }
}
