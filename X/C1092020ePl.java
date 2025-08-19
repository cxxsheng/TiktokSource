package X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.feed.doushop.ILocalPromoteService;
import com.ss.android.ugc.aweme.ad.feed.localpromote.LocalPromoteImpl;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0ePl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1092020ePl implements C0XSN {
    public static final C1092020ePl LIZ = new C1092020ePl();

    @Override // X.C0XSN
    public final void LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "navigation_panel");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_shop_promote_hot", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.utils.ActivityRouterUtils", "com.ss.android.ugc.aweme.utils.ActivityRouterUtils", "openDouPlusShop", "(Landroid/content/Context;)V", "0");
        Intent intent = new Intent();
        intent.setData(Uri.parse(C243200q3.LIZ + "&click_icon_time=" + System.currentTimeMillis()));
        intent.putExtra("hide_nav_bar", true);
        intent.putExtra("hide_status_bar", false);
        intent.putExtra("status_bar_color", "FFFFFF");
        intent.putExtra("status_font_dark", true);
        intent.putExtra("bundle_webview_background", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(fragmentActivity.getResources(), R.color.__res_0x7f060005));
        AppBaseUtils.LIZJ(fragmentActivity, intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0XSN
    public final void LIZIZ(FragmentActivity fragmentActivity) {
        ILocalPromoteService iLocalPromoteServiceLIZJ;
        if (fragmentActivity == null) {
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String str = "";
        objectRef.element = "";
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null) {
            String secUid = curUser.getSecUid();
            T t2 = str;
            if (secUid != null) {
                t2 = secUid;
            }
            objectRef.element = t2;
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILocalPromoteService.class, false);
        if (serviceFromMap != null) {
            iLocalPromoteServiceLIZJ = (ILocalPromoteService) serviceFromMap;
        } else {
            iLocalPromoteServiceLIZJ = LocalPromoteImpl.LIZJ();
        }
        if (iLocalPromoteServiceLIZJ.LIZ()) {
            iLocalPromoteServiceLIZJ.LIZIZ((String) objectRef.element, "center", null, null, new ALambdaS492S0200000_19((Context) fragmentActivity, (Context) objectRef, (Ref.ObjectRef<String>) BuildConfig.VERSION_CODE));
        } else {
            LIZJ(fragmentActivity, (String) objectRef.element);
        }
    }

    public static void LIZJ(Context context, String str) {
        Integer numValueOf;
        Resources resources;
        String adLandingPageLocalPromotionPrefix = C01Z8.LIZIZ.LIZ.getAdLandingPageConfig().getAdLandingPageLocalPromotionPrefix();
        String str2 = "https://localads.chengzijianzhan.cn";
        if (TextUtils.isEmpty(adLandingPageLocalPromotionPrefix)) {
            adLandingPageLocalPromotionPrefix = "https://localads.chengzijianzhan.cn";
        }
        if (LocalTest.get().enableBoe()) {
            str2 = "https://local-ads.bytedance.net";
        } else if (!LocalTest.get().enablePpe()) {
            str2 = adLandingPageLocalPromotionPrefix;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append("/lamp/aweme/midway");
        sb.append("?disable_bounces=1&should_full_screen=1&hide_nav_bar=1&is_entry=1");
        Uri.Builder builderBuildUpon = Uri.parse(StringBuilderCache.release(sb)).buildUpon();
        builderBuildUpon.appendQueryParameter("type", "central").appendQueryParameter("userid", str).appendQueryParameter("from", "central").appendQueryParameter("utm_source", "benditui-origin-entrance").appendQueryParameter("utm_medium", "douyin").appendQueryParameter("utm_campaign", "benditui-app-more-hot");
        String string = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Intent intent = new Intent();
        intent.setData(Uri.parse(string));
        intent.putExtra("hide_nav_bar", true);
        intent.putExtra("hide_status_bar", false);
        intent.putExtra("status_bar_color", "FFFFFF");
        intent.putExtra("status_font_dark", true);
        intent.putExtra("loading_bgcolor", "FFFFFF");
        if (context != null && (resources = context.getResources()) != null) {
            numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f060005));
        } else {
            numValueOf = null;
        }
        intent.putExtra("bundle_webview_background", numValueOf);
        AppBaseUtils.LIZJ(context, intent);
    }
}
