package X;

import O.O;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ePk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1092010ePk {
    public static final String LIZLLL;
    public static final String LJ;
    public static final List<? extends InterfaceC1082590eAY> LJFF;
    public final Context LIZ;
    public final Aweme LIZIZ;
    public final String LIZJ;

    static {
        ChannelKey.localPromotion.getValue();
        LIZLLL = "https://localads.chengzijianzhan.cn";
        LJ = "/lamp/aweme/midway";
        LJFF = CollectionsKt__CollectionsKt.listOf((Object[]) new SceneType[]{SceneType.isprivate, SceneType.others, SceneType.privacyAwemeOrAuthor});
    }

    public final void LIZIZ() {
        Aweme aweme = this.LIZIZ;
        if (aweme == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("uid", aweme.getAuthorUid());
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("itemid", aid);
        eventMapBuilderNewBuilder.appendParam("entrance_type", "benditui-press");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("local_ads_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.localpromotion.LocalPromotionExecutor", "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.localpromotion.LocalPromotionExecutor", "onShow", "(Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;)V", "0");
    }

    public final void LIZ() {
        String secUid;
        Aweme aweme = this.LIZIZ;
        if (aweme == null) {
            return;
        }
        String str = "";
        if (!AccountProxyService.userService().isLogin()) {
            AccountProxyService.showLogin(this.LIZ, this.LIZJ, "");
        } else {
            User curUser = AccountProxyService.userService().getCurUser();
            if (curUser == null || (secUid = curUser.getSecUid()) == null) {
                secUid = "";
            }
            String adLandingPageLocalPromotionPrefix = C01Z8.LIZIZ.LIZ.getAdLandingPageConfig().getAdLandingPageLocalPromotionPrefix();
            if (TextUtils.isEmpty(adLandingPageLocalPromotionPrefix)) {
                adLandingPageLocalPromotionPrefix = LIZLLL;
            }
            if (LocalTest.get().enableBoe()) {
                adLandingPageLocalPromotionPrefix = "https://local-ads.bytedance.net";
            } else if (LocalTest.get().enablePpe()) {
                adLandingPageLocalPromotionPrefix = "https://localads.chengzijianzhan.cn";
            }
            new StringBuilder();
            Uri.Builder builderBuildUpon = Uri.parse(O.C(adLandingPageLocalPromotionPrefix, LJ, "?disable_bounces=1&should_full_screen=1&hide_nav_bar=1&is_entry=1")).buildUpon();
            Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("type", UGCMonitor.TYPE_VIDEO);
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("itemid", aid);
            String secAuthorUid = aweme.getSecAuthorUid();
            if (secAuthorUid == null) {
                secAuthorUid = "";
            }
            builderAppendQueryParameter2.appendQueryParameter("createuserid", secAuthorUid).appendQueryParameter("userid", secUid).appendQueryParameter("from", UGCMonitor.TYPE_VIDEO).appendQueryParameter("utm_source", "benditui-origin-entrance").appendQueryParameter("utm_medium", "douyin").appendQueryParameter("utm_campaign", "benditui-press");
            String string = builderBuildUpon.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Intent intent = new Intent();
            intent.setData(Uri.parse(string));
            intent.putExtra("hide_nav_bar", true);
            intent.putExtra("bundle_webview_background", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(AppContextManager.INSTANCE.getApplicationContext().getResources(), R.color.__res_0x7f060005));
            if (TextUtils.equals("MX4 Pro", Build.MODEL)) {
                String BRAND = Build.BRAND;
                Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
                String lowerCase = BRAND.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (TextUtils.equals("meizu", lowerCase)) {
                    intent.putExtra("is_adjust_pan", true);
                    intent.putExtra("bundle_fix_webview", false);
                }
            }
            intent.putExtra("dou_plus_fail_monitor_url", string);
            intent.putExtra("status_font_dark", true);
            intent.putExtra("loading_bgcolor", "FFFFFF");
            AppBaseUtils.LIZJ(this.LIZ, intent);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("uid", aweme.getAuthorUid());
        String aid2 = aweme.getAid();
        if (aid2 != null) {
            str = aid2;
        }
        eventMapBuilderNewBuilder.appendParam("itemid", str);
        eventMapBuilderNewBuilder.appendParam("entrance_type", "benditui-press");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("local_ads_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.localpromotion.LocalPromotionExecutor", "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.localpromotion.LocalPromotionExecutor", "onClick", "()V", "0");
    }

    public C1092010ePk(Context context, Aweme aweme, String enterFrom, String enterMethod) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ = context;
        this.LIZIZ = aweme;
        this.LIZJ = enterFrom;
    }
}
