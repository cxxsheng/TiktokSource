package X;

import android.net.Uri;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15v4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20715515v4 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final HashMap<String, String> LIZIZ(Aweme aweme, String from) {
        String string;
        Long groupId;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(from, "from");
        HashMap<String, String> map = new HashMap<>();
        map.put("enter_from", from);
        map.put("author_id", aweme.getAuthorUid());
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ == null || (groupId = awemeRawAdLIZIZ.getGroupId()) == null || (string = groupId.toString()) == null) {
            string = "";
        }
        map.put("group_id", string);
        return map;
    }

    @JvmStatic
    public static final Uri.Builder LIZJ(Aweme aweme, String reportFrom, String reportType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(reportFrom, "reportFrom");
        Intrinsics.checkNotNullParameter(reportType, "reportType");
        return LIZ(new Uri.Builder(), aweme, reportFrom, reportType, "");
    }

    @JvmStatic
    public static final Uri.Builder LIZ(Uri.Builder builder, Aweme aweme, String reportFrom, String reportType, String enterMethod) {
        Long groupId;
        int reportShowType;
        int reportAdType;
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(reportFrom, "reportFrom");
        Intrinsics.checkNotNullParameter(reportType, "reportType");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Uri.Builder builderAppendQueryParameter = builder.appendQueryParameter("report_type", reportType).appendQueryParameter("object_id", aweme.getAid()).appendQueryParameter("item_id", aweme.getAid()).appendQueryParameter("owner_id", aweme.getAuthorUid()).appendQueryParameter("user_id", AccountProxyService.userService().getCurUserId());
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null) {
            groupId = awemeRawAdLIZIZ.getGroupId();
        } else {
            groupId = null;
        }
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("group_id", String.valueOf(groupId)).appendQueryParameter("report_from", reportFrom).appendQueryParameter("app_language", "zh-Hans");
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("app_name", appContextManager.getAppName()).appendQueryParameter("device_id", AppLog.getServerDeviceId()).appendQueryParameter("platform", "android").appendQueryParameter("version", appContextManager.getBussinessVersionName()).appendQueryParameter("install_id", AppLog.getInstallId());
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ2 != null) {
            reportShowType = awemeRawAdLIZIZ2.getReportShowType();
        } else {
            reportShowType = 0;
        }
        Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("report_show_type", String.valueOf(reportShowType)).appendQueryParameter("enter_method", enterMethod);
        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ3 != null && (reportAdType = awemeRawAdLIZIZ3.getReportAdType()) != 0) {
            builder.appendQueryParameter("report_ad_type", String.valueOf(reportAdType));
        }
        Intrinsics.checkNotNullExpressionValue(builderAppendQueryParameter4, "apply(...)");
        return builderAppendQueryParameter4;
    }
}
