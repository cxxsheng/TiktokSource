package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1151, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1151 extends C852090XOa {
    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final boolean LJIJJ() {
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser == null || !curUser.hasAdEntry()) {
            return false;
        }
        return true;
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZ() {
        super.LJJIIZ();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "navigation_panel");
        eventMapBuilderNewBuilder.appendParam("is_login", ProfileManager.VERSION);
        eventMapBuilderNewBuilder.appendParam("dou_plus_source", "origin_entrance");
        eventMapBuilderNewBuilder.appendParam("dou_plus_sub_source", "douyin");
        eventMapBuilderNewBuilder.appendParam("dou_plus_medium", "clue_icon");
        eventMapBuilderNewBuilder.appendParam("strategy_id", "920");
        eventMapBuilderNewBuilder.appendParam("utm_id", "107002500");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_self_ad_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.ProfileSelfHelpAdComponent", "com.ss.android.ugc.aweme.sidebar.component.ProfileSelfHelpAdComponent", "onComponentShow", "()V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnonymousClass1151(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
    }

    @Override // X.C852090XOa
    public final void LJJJLL(InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) {
        String string;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "navigation_panel");
        eventMapBuilderNewBuilder.appendParam("is_login", ProfileManager.VERSION);
        eventMapBuilderNewBuilder.appendParam("dou_plus_source", "origin_entrance");
        eventMapBuilderNewBuilder.appendParam("dou_plus_sub_source", "douyin");
        eventMapBuilderNewBuilder.appendParam("dou_plus_medium", "clue_icon");
        eventMapBuilderNewBuilder.appendParam("strategy_id", "920");
        eventMapBuilderNewBuilder.appendParam("utm_id", "107002500");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_self_ad_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.ProfileSelfHelpAdComponent", "com.ss.android.ugc.aweme.sidebar.component.ProfileSelfHelpAdComponent", "clickSelfHelpAdEntrance", "()V", "0");
        Uri.Builder builderBuildUpon = Uri.parse("https://douplus-fe.amemv.com/falcon/douyin_falcon/dou_plus/redirect?hide_status_bar=0&hide_nav_bar=1").buildUpon();
        builderBuildUpon.appendQueryParameter("from_source", "11");
        builderBuildUpon.appendQueryParameter("prior_primary_target_id", "3");
        builderBuildUpon.appendQueryParameter("preset_primary_target_id", "3");
        builderBuildUpon.appendQueryParameter("preset_secondary_target_id", "36");
        builderBuildUpon.appendQueryParameter("dou_plus_medium", "more_setting_page");
        builderBuildUpon.appendQueryParameter("dou_plus_medium_id", "clue_icon");
        builderBuildUpon.appendQueryParameter("dou_plus_source", "origin_entrance");
        builderBuildUpon.appendQueryParameter("dou_plus_sub_source", "douyin");
        builderBuildUpon.appendQueryParameter("strategy_id", "920");
        builderBuildUpon.appendQueryParameter("utmid", "107002500");
        String string2 = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        Context context = this.a.LIZ.getContext();
        IAdOpenUtilsService iAdOpenUtilsServiceLIZ = AdOpenUtilsService.LIZ();
        if (context != null) {
            string = context.getString(R.string.__res_0x7f110277);
        } else {
            string = null;
        }
        iAdOpenUtilsServiceLIZ.openAdWebUrl(context, string2, string);
    }
}
