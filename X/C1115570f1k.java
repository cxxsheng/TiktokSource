package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.AwemeCommerceStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeActivity;
import com.ss.android.ugc.aweme.feed.model.LongVideo;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.FeedEventCardInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f1k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1115570f1k {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.getAwemeActivity() != null) {
            AwemeActivity awemeActivity = aweme.getAwemeActivity();
            Intrinsics.checkNotNull(awemeActivity);
            if (!TextUtils.isEmpty(awemeActivity.getActivityId())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        User author = aweme.getAuthor();
        if (author != null && author.isGovMediaVip()) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        AwemeCommerceStruct commerceVideoAuthInfo = aweme.getCommerceVideoAuthInfo();
        if (commerceVideoAuthInfo != null && commerceVideoAuthInfo.isAvoidGlobalPendant()) {
            return true;
        }
        return false;
    }

    public static boolean LJFF(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!aweme.isMultiImage() && aweme.getAwemeType() != 9001) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(Aweme aweme) {
        Integer num;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (TextUtils.isEmpty(aweme.getAid())) {
            return false;
        }
        Integer num2 = aweme.horizontalType;
        if ((num2 == null || num2.intValue() != 1) && ((num = aweme.horizontalType) == null || num.intValue() != 2 || aweme.fakeHorizontalInfo == null)) {
            return false;
        }
        return true;
    }

    public static boolean LJ(Aweme aweme) {
        Integer num;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Video video = aweme.getVideo();
        if (video != null) {
            num = video.isLongVideo;
        } else {
            num = null;
        }
        List<LongVideo> longVideos = aweme.getLongVideos();
        if (longVideos != null && !longVideos.isEmpty()) {
            return true;
        }
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LJIIIIZZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.getAwemeType() != 104 && aweme.getAwemeType() != 106 && aweme.getAwemeType() != 114 && aweme.getAwemeType() != 116) {
            return false;
        }
        return true;
    }

    public static boolean LJI(Aweme aweme) {
        String str;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.getAwemeType() != 108 && aweme.getAwemeType() != 147) {
            if (aweme.getAwemeType() == 0) {
                try {
                    FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
                    String queryParameter = null;
                    if (feedEventCardInfo != null) {
                        str = feedEventCardInfo.schema;
                    } else {
                        str = null;
                    }
                    Uri uri = Uri.parse(str);
                    if (uri != null) {
                        queryParameter = uri.getQueryParameter("channel");
                    }
                    if (Intrinsics.areEqual(queryParameter, "fe_lynx_survey")) {
                        return true;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ug.awe82", "isque1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJII(com.ss.android.ugc.aweme.feed.model.Aweme r5) {
        /*
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            int r0 = r5.getAwemeType()
            r4 = 0
            r3 = 145(0x91, float:2.03E-43)
            r2 = 0
            if (r0 != r3) goto L1d
            com.ss.ugc.aweme.FeedEventCardInfo r0 = r5.feedEventCardInfo
            if (r0 == 0) goto L4b
            java.lang.String r1 = r0.businessId
        L15:
            java.lang.String r0 = "recommend_user_big_card"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L49
        L1d:
            int r1 = r5.getAwemeType()
            r0 = 4000(0xfa0, float:5.605E-42)
            if (r1 == r0) goto L49
            int r1 = r5.getAwemeType()
            r0 = 5001(0x1389, float:7.008E-42)
            if (r1 == r0) goto L49
            int r0 = r5.getAwemeType()
            if (r0 != r3) goto L41
            com.ss.ugc.aweme.FeedEventCardInfo r0 = r5.feedEventCardInfo
            if (r0 == 0) goto L39
            java.lang.String r4 = r0.businessId
        L39:
            java.lang.String r0 = "contacts_big_card"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 != 0) goto L49
        L41:
            int r1 = r5.getAwemeType()
            r0 = 4010(0xfaa, float:5.619E-42)
            if (r1 != r0) goto L4a
        L49:
            r2 = 1
        L4a:
            return r2
        L4b:
            r1 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1115570f1k.LJII(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }
}
