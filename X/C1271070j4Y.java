package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.deeplink.annotations.Owner;
import com.ss.android.ugc.aweme.deeplink.annotations.TestUrl;
import com.ss.android.ugc.aweme.deeplink.annotations.Title;
import com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl;
import com.ss.android.ugc.aweme.share.ShareService;
import com.ss.android.ugc.aweme.share.ShareServiceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

@Owner("xiaojunpeng")
@TestUrl("snssdk1128://feed?gd_label=click_schema_lhft_qtt_dm_douyin_yh_ceshi_r_inm")
@Title("打开feed页")
/* renamed from: X.0j4Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1271070j4Y extends AbstractC1270940j4L {
    @Override // X.AbstractC1270940j4L
    public final String name() {
        return "FeedCommand";
    }

    @Override // X.AbstractC1270940j4L
    public final String enterTo(Uri uri) throws NumberFormatException {
        int i;
        Intrinsics.checkNotNullParameter(uri, "uri");
        String queryParameter = uri.getQueryParameter("tab");
        if (queryParameter == null) {
            queryParameter = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        try {
            i = Integer.parseInt(queryParameter);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.dep2.dou15", "ent", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (i != 1) {
            if (i == 2) {
                return "homepage_fresh";
            }
            return super.enterTo(uri);
        }
        return "homepage_hot";
    }

    @Override // X.AbstractC1270940j4L
    public final boolean match(String host, String path) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(path, "path");
        return Intrinsics.areEqual(host, "feed");
    }

    @Override // X.AbstractC1270940j4L
    public final Intent buildIntent(Activity activity, Uri uri, String host, String path, String fromTokenType, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(fromTokenType, "fromTokenType");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_AdsCommandLancet_buildIntent((AbstractC1270940j4L) this, (Context) activity, uri, host, path, fromTokenType, z);
    }

    @Override // X.AbstractC1270940j4L
    public final Intent buildIntent(Context context, Uri uri, String host, String path, String fromTokenType, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(fromTokenType, "fromTokenType");
        if (!TextUtils.isEmpty(path) && StringsKt__StringsJVMKt.startsWith$default(path, "/sms_invite/", false, 2, null)) {
            String queryParameter = uri.getQueryParameter("code");
            ShareService shareServiceLIZIZ = ShareServiceImpl.LIZIZ();
            if (shareServiceLIZIZ.checkValidSMSInviteCode(queryParameter)) {
                shareServiceLIZIZ.handleSmsInviteCode(queryParameter, "");
            }
        }
        Intent mainActivityIntent = HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getMainActivityIntent(context);
        String queryParameter2 = uri.getQueryParameter("tab");
        if (queryParameter2 == null) {
            queryParameter2 = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        try {
            Intrinsics.checkNotNull(mainActivityIntent.putExtra("tab", Integer.parseInt(queryParameter2)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.dep2.dou15", "buint2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        String queryParameter3 = uri.getQueryParameter("token");
        if (queryParameter3 != null && !Intrinsics.areEqual(queryParameter3, "")) {
            C2255181D8n c2255181D8n = C2255181D8n.LIZIZ;
            String curUserId = AccountProxyService.userService().getCurUserId();
            Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
            c2255181D8n.LJFF(queryParameter3, curUserId);
        }
        mainActivityIntent.putExtra("gd_label", uri.getQueryParameter("gd_label"));
        mainActivityIntent.putExtra("enter_from", uri.getQueryParameter("enter_from"));
        mainActivityIntent.putExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB", "HOME");
        if (!TextUtils.isEmpty(path) && StringsKt__StringsJVMKt.startsWith$default(path, "/money", false, 2, null)) {
            mainActivityIntent.putExtra("is_show_money_growth", true);
            mainActivityIntent.putExtra("open_lucky_cat_tab", true);
        }
        String queryParameter4 = uri.getQueryParameter("dylite_video_task");
        if (ILiveSplitEnterRoomUtils.Utils.INSTANCE.isNotNullOrEmpty(queryParameter4)) {
            mainActivityIntent.putExtra("dylite_video_task", queryParameter4);
        }
        return mainActivityIntent;
    }
}
