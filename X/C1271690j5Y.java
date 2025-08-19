package X;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.deeplink.annotations.Owner;
import com.ss.android.ugc.aweme.deeplink.annotations.TestUrl;
import com.ss.android.ugc.aweme.deeplink.annotations.Title;
import com.ss.android.ugc.aweme.poi.share.LifeServiceShareReflowUtils;
import com.ss.android.ugc.aweme.poi.share.LocalLifeShareReflow;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

@Owner("dongzesong")
@TestUrl("snssdk1128://aweme/detail/7004772613876714765/?gd_label=click_schema_huaweiyz211003a")
@Title("视频详情页")
/* renamed from: X.0j5Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1271690j5Y extends C1271700j5Z {
    @Override // X.C1271700j5Z, X.AbstractC1270940j4L
    public final String name() {
        return "DouyinDetailCommand";
    }

    @Override // X.C1271700j5Z, X.AbstractC1270940j4L
    public final Intent buildIntent(Activity activity, Uri uri, String host, String path, String fromTokenType, boolean z) throws JSONException {
        Intent intentBuildIntent;
        String queryParameter;
        Bundle extras;
        int i;
        String str;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(fromTokenType, "fromTokenType");
        String str2 = "";
        if (TextUtils.equals(uri.getQueryParameter("gd_label"), this.LIZ)) {
            if (C205160159n.LIZIZ()) {
                i = 64;
            } else {
                i = 2;
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, "//notification");
            smartRouteBuildRoute.withParam("from_where", i);
            smartRouteBuildRoute.withParam("push", true);
            if (!C1270020j2r.LIZ().LIZ) {
                str = "";
            } else {
                str = "NOTIFICATION";
            }
            smartRouteBuildRoute.withParam("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB", str);
            intentBuildIntent = smartRouteBuildRoute.buildIntent();
            if (!AccountProxyService.userService().isLogin()) {
                return MainServiceImpl.createIMainServicebyMonsterPlugin(false).PreLoginCommandsHandler_handlerPreLoginCommand(activity, intentBuildIntent, uri.getQueryParameter("multi_account_push_uid"));
            }
        } else {
            intentBuildIntent = super.buildIntent(activity, uri, host, path, fromTokenType, z);
            C1BQP.LJIIJ(intentBuildIntent, uri, "AdsCommandLancet_");
        }
        if (intentBuildIntent != null) {
            intentBuildIntent.putExtra("from_share", activity.getIntent().getBooleanExtra("from_share", false));
            intentBuildIntent.putExtra("extra_share_user_nick_name", activity.getIntent().getStringExtra("extra_share_user_nick_name"));
            intentBuildIntent.putExtra("extra_share_user_sec_uid", activity.getIntent().getStringExtra("extra_share_user_sec_uid"));
            intentBuildIntent.putExtra("extra_share_user_avatar_url", activity.getIntent().getSerializableExtra("extra_share_user_avatar_url"));
            intentBuildIntent.putExtra("extra_share_user_did", activity.getIntent().getSerializableExtra("extra_share_user_did"));
            intentBuildIntent.putExtra("is_show_keep_dialog", activity.getIntent().getBooleanExtra("is_show_keep_dialog", false));
            String queryParameter2 = uri.getQueryParameter("share_user_id");
            if (queryParameter2 == null) {
                queryParameter2 = activity.getIntent().getStringExtra("share_user_id");
            }
            intentBuildIntent.putExtra("share_user_id", queryParameter2);
            if (!intentBuildIntent.hasExtra("from_uid") || TextUtils.isEmpty(intentBuildIntent.getStringExtra("from_uid"))) {
                intentBuildIntent.putExtra("from_uid", activity.getIntent().getStringExtra("from_uid"));
            }
            if (!intentBuildIntent.hasExtra("from_token") || TextUtils.isEmpty(intentBuildIntent.getStringExtra("from_token"))) {
                intentBuildIntent.putExtra("from_token", activity.getIntent().getStringExtra("from_token"));
            }
            if (activity.getIntent().hasExtra("impr_id")) {
                intentBuildIntent.putExtra("impr_id", activity.getIntent().getStringExtra("impr_id"));
            }
            String queryParameter3 = uri.getQueryParameter("scan_from");
            if (queryParameter3 != null) {
                intentBuildIntent.putExtra("scan_from", queryParameter3);
            }
            String queryParameter4 = uri.getQueryParameter("life_extra_info");
            if (queryParameter4 != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("life_extra_info", queryParameter4);
                intentBuildIntent.putExtra("feed_param_log_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
        }
        if (ILiveSplitEnterRoomUtils.Utils.INSTANCE.isNotNullOrEmpty(uri.getQueryParameter("life_service_refer"))) {
            queryParameter = uri.getQueryParameter("life_service_refer");
        } else {
            queryParameter = uri.getQueryParameter("refer");
        }
        LocalLifeShareReflow localLifeShareReflow = LifeServiceShareReflowUtils.LIZ;
        if (LifeServiceShareReflowUtils.LJII(uri.getQueryParameter("life_anchor_type"), queryParameter)) {
            String lastPathSegment = uri.getLastPathSegment();
            if (lastPathSegment != null) {
                str2 = lastPathSegment;
            }
            String strLJ = LifeServiceShareReflowUtils.LJ(uri, str2);
            if (intentBuildIntent != null) {
                extras = intentBuildIntent.getExtras();
            } else {
                extras = null;
            }
            SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(activity, strLJ);
            smartRouteBuildRoute2.withParam("android_sub_page_extras", extras);
            return smartRouteBuildRoute2.buildIntent();
        }
        return intentBuildIntent;
    }
}
