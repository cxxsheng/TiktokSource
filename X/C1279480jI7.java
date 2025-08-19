package X;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.commerce_challenge_impl.service.CommerceChallengeServiceImpl;
import com.ss.android.ugc.aweme.deeplink.annotations.Owner;
import com.ss.android.ugc.aweme.deeplink.annotations.TestUrl;
import com.ss.android.ugc.aweme.deeplink.annotations.Title;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;

@Owner("dongzesong")
@TestUrl("snssdk1128://challenge/detail/1711951270850564?is_commerce=1&enter_from=splash&trigger_by=splash")
@Title("挑战详情页")
/* renamed from: X.0jI7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1279480jI7 extends AbstractC1270940j4L {
    @Override // X.AbstractC1270940j4L
    public final String enterTo(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return "challenge_detail";
    }

    @Override // X.AbstractC1270940j4L
    public final String name() {
        return "ChallengeCommand";
    }

    @Override // X.AbstractC1270940j4L
    public final boolean match(String host, String path) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(path, "path");
        return Intrinsics.areEqual(host, "challenge");
    }

    @Override // X.AbstractC1270940j4L
    public final Intent buildIntent(Activity activity, Uri uri, String host, String path, String fromTokenType, boolean z) throws NumberFormatException {
        int iIntValue;
        boolean z2;
        String queryParameter;
        boolean z3;
        String str;
        Uri uri2;
        String queryParameter2;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(fromTokenType, "fromTokenType");
        String queryParameter3 = uri.getQueryParameter("is_commerce");
        String queryParameter4 = uri.getQueryParameter("show_tab");
        if (queryParameter4 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter4)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 0;
        }
        int i = iIntValue - 1;
        String queryParameter5 = uri.getQueryParameter("enter_from");
        String queryParameter6 = uri.getQueryParameter("extra_challenge_from");
        if (queryParameter6 == null) {
            queryParameter6 = "";
        }
        String queryParameter7 = uri.getQueryParameter("aweme_id");
        String queryParameter8 = uri.getQueryParameter("feed_turnarounds_frame");
        String queryParameter9 = uri.getQueryParameter("feed_turnarounds_path");
        if (TextUtils.equals(queryParameter3, ProfileManager.VERSION) || StringsKt__StringsJVMKt.equals("true", queryParameter3, true)) {
            CommerceChallengeServiceImpl.LJJ().LJIL(uri.getQueryParameter("id"));
        }
        String queryParameter10 = uri.getQueryParameter("group");
        String queryParameter11 = null;
        if (!TextUtils.isEmpty(path) && StringsKt__StringsJVMKt.startsWith$default(path, "/detail/", false, 2, null)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!Intrinsics.areEqual("0", queryParameter10) && !z2) {
            return null;
        }
        if (z2) {
            queryParameter = uri.getLastPathSegment();
        } else {
            queryParameter = uri.getQueryParameter("id");
        }
        CommerceChallengeServiceImpl.LJJ().LIZIZ(uri, queryParameter);
        boolean zLJIIJ = CommerceChallengeServiceImpl.LJJ().LJIIJ(queryParameter);
        boolean zLJLLILLLL = C1IUN.LIZJ.LJLLILLLL();
        if (!zLJIIJ && zLJLLILLLL) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            setTarget("challenge_topic_detail");
            str = "aweme://topic/detail";
        } else {
            setTarget("challenge_detail");
            str = "aweme://challenge/detail/";
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, str);
        if (uri.isHierarchical()) {
            uri2 = uri;
        } else {
            uri2 = null;
        }
        if (uri2 != null) {
            queryParameter11 = uri2.getQueryParameter("feed_turnarounds");
        }
        if (Intrinsics.areEqual(queryParameter11, ProfileManager.VERSION)) {
            Intrinsics.checkNotNull(smartRouteBuildRoute);
            smartRouteBuildRoute.withParam("feed_turnarounds", 1);
        }
        if (z2) {
            queryParameter2 = uri.getLastPathSegment();
        } else {
            queryParameter2 = uri.getQueryParameter("id");
        }
        smartRouteBuildRoute.withParam("id", queryParameter2);
        smartRouteBuildRoute.withParam("from_token", fromTokenType);
        smartRouteBuildRoute.withParam("show_tab_index", i);
        smartRouteBuildRoute.withParam("enter_from", queryParameter5);
        smartRouteBuildRoute.withParam("extra_challenge_from", queryParameter6);
        smartRouteBuildRoute.withParam("extra_uri_data", uri);
        smartRouteBuildRoute.withParam("aweme_id", queryParameter7);
        smartRouteBuildRoute.withParam("feed_turnarounds_frame", queryParameter8);
        smartRouteBuildRoute.withParam("feed_turnarounds_path", queryParameter9);
        if (queryParameter != null) {
            try {
                Long.parseLong(queryParameter);
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.dep2.ads11", "buint2", "java/lang/NumberFormatException", ProfileManager.VERSION);
                smartRouteBuildRoute.withParam("extra_challenge_is_hashtag", true);
            }
        }
        try {
            String queryParameter12 = uri.getQueryParameter("is_from_ad");
            String queryParameter13 = uri.getQueryParameter("log_extra");
            String queryParameter14 = uri.getQueryParameter("creative_id");
            if (queryParameter12 != null && queryParameter13 != null && queryParameter14 != null) {
                smartRouteBuildRoute.withParam("is_from_ad", queryParameter12);
                smartRouteBuildRoute.withParam("log_extra", queryParameter13);
                smartRouteBuildRoute.withParam("creative_id", queryParameter14);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ap.dep2.ads11", "buint2", "java/lang/Exception", ProfileManager.VERSION);
        }
        String queryParameter15 = uri.getQueryParameter("is_commerce");
        if (queryParameter15 != null) {
            smartRouteBuildRoute.withParam("is_commerce", queryParameter15);
        }
        String queryParameter16 = uri.getQueryParameter("process_id");
        if (queryParameter16 != null) {
            smartRouteBuildRoute.withParam("process_id", queryParameter16);
        }
        return smartRouteBuildRoute.buildIntent();
    }
}
