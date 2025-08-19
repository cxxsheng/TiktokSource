package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.annotations.NoCache;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.collections.CollectionsKt__CollectionsKt;

@NoCache
@SettingsKey("teen_web_monitor_config")
/* renamed from: X.1IXb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2388961IXb {

    @Group
    public static final C2388951IXa LIZ = new C2388951IXa(true, true, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"/ky/web/h5/", "/ky/activity/h5/", "/magic/eco/runtime/release/", "/agreement", "_agreement/", "/obj/ies-hotsoon-draft/", "/ucenter_web/", "/secsdk-", "/falcon/fe_douyin_security_react/", "/falcon/fe_report/report_v2/", "/falcon/douyin_falcon/report/", "/falcon/douyin/personal_recommend/index.html", "/falcon/douyin/business_license/license/index.html", "/falcon/douyin/user_banned_appeal", "/falcon/rn/teen_protection_appeal", "/falcon/wallet_h5_douyin/page/teen_refund/main/index.html", "/falcon/fe_douyin_ad_react/pages/ad_push/index.html", "/luckycat/aweme_fission/page/teenager_withdraw", "/goofy/douyin/protection_tools", "/magic/page/ejs/5f105274fd25b102ecbc1448", "https://kefu-im.bytedance.com/im/summon_falcon/prod/index.html", "/summon_wap/summon_falcon", "/sites/standalone/helpcenter/", "//developer.toutiao.com/feedback/", "//developer.toutiao.com/appdownv2", "//open.snssdk.com/oauth/authorize", "//onekeysigncard/cardbind/quickbind/notify", "//www.douyin.com/privacy/", "//www.douyin.com/guardian/", "//www.huoshanzhibo.com", "//wj.toutiao.com/q/", "/xigua_tv/mobile_h5/page/cast_diagnosis", "/feoffline/tv_activity_mobile/projection_help_v2.html", "sso.bytedance.com/", "/legal-agreement/terms/suit_bu1_ali_cloud/", "//wap.cmpassport.com/resources/html/contract", "//m.client.10010.com/mobileService/tuwenhunpai/notice_1527478459203.html", "//www.beian.gov.cn/portal/", "//tajs.taian.gov.cn", "/verifycenter/captcha", "//www.douyin.com/home", "/passport/recall/unusable_mobile_index/", "/oauth/authorize/callback/"}), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"//www.douyin.com/pay", "//tp-pay.snssdk.com/cashdesk", "//fxg.jinritemai.com/vip/center", "/ads/explain", "/falcon/douyin/policy_center", "//lifexue.com/rule/filter", "/webcast/mono/h5/douyin_h5_anchor/template/pages/education_center/index.html", "aliyuncs.com/10006740%40alicloud_app.apk", "/insights/elite/mp_business_elite/pages/", "//v.douyin.com/", "//v9.douyinvod.com/", "//www.iesdouyin.com/share/video/", "//haohuo.jinritemai.com/ecommerce/trade/detail/index.html", "/bytecom/unity/live-online", "http://www.alibabagroup.com/cn/ir/secfilings", "https://www.alibabagroup.com/ir-filings-sec"}));

    public static C2388951IXa LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C2388951IXa c2388951IXa = LIZ;
        C2388951IXa c2388951IXa2 = (C2388951IXa) settingsManager.getValueSafely("teen_web_monitor_config", C2388951IXa.class, c2388951IXa);
        if (c2388951IXa2 != null) {
            return c2388951IXa2;
        }
        return c2388951IXa;
    }
}
