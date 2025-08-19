package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IXa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2388951IXa {

    @SerializedName("is_enable")
    public final boolean LIZ;

    @SerializedName("open_black_intercept")
    public final boolean LIZIZ;

    @SerializedName("web_url_white_list")
    public final List<String> LIZJ;

    @SerializedName("web_url_black_list")
    public final List<String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2388951IXa)) {
            return false;
        }
        C2388951IXa c2388951IXa = (C2388951IXa) obj;
        return this.LIZ == c2388951IXa.LIZ && this.LIZIZ == c2388951IXa.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2388951IXa.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2388951IXa.LIZLLL);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        List<String> list = this.LIZJ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZLLL;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WebMonitorConfig(isEnable=");
        sb.append(this.LIZ);
        sb.append(", openBlackIntercept=");
        sb.append(this.LIZIZ);
        sb.append(", webUrlWhiteList=");
        sb.append(this.LIZJ);
        sb.append(", webUrlBlackList=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZLLL;
    }

    public final List<String> LIZJ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public C2388951IXa() {
        this(true, true, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"/ky/web/h5/", "/ky/activity/h5/", "/magic/eco/runtime/release/", "/agreement", "_agreement/", "/obj/ies-hotsoon-draft/", "/ucenter_web/", "/secsdk-", "/falcon/fe_douyin_security_react/", "/falcon/fe_report/report_v2/", "/falcon/douyin_falcon/report/", "/falcon/douyin/personal_recommend/index.html", "/falcon/douyin/business_license/license/index.html", "/falcon/douyin/user_banned_appeal", "/falcon/rn/teen_protection_appeal", "/falcon/wallet_h5_douyin/page/teen_refund/main/index.html", "/falcon/fe_douyin_ad_react/pages/ad_push/index.html", "/luckycat/aweme_fission/page/teenager_withdraw", "/goofy/douyin/protection_tools", "/magic/page/ejs/5f105274fd25b102ecbc1448", "https://kefu-im.bytedance.com/im/summon_falcon/prod/index.html", "/summon_wap/summon_falcon", "/sites/standalone/helpcenter/", "//developer.toutiao.com/feedback/", "//developer.toutiao.com/appdownv2", "//open.snssdk.com/oauth/authorize", "//onekeysigncard/cardbind/quickbind/notify", "//www.douyin.com/privacy/", "//www.douyin.com/guardian/", "//www.huoshanzhibo.com", "//wj.toutiao.com/q/", "/xigua_tv/mobile_h5/page/cast_diagnosis", "/feoffline/tv_activity_mobile/projection_help_v2.html", "sso.bytedance.com/", "/legal-agreement/terms/suit_bu1_ali_cloud/", "//wap.cmpassport.com/resources/html/contract", "//m.client.10010.com/mobileService/tuwenhunpai/notice_1527478459203.html", "//www.beian.gov.cn/portal/", "//tajs.taian.gov.cn", "/verifycenter/captcha", "//www.douyin.com/home", "/passport/recall/unusable_mobile_index/", "/oauth/authorize/callback/"}), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"//www.douyin.com/pay", "//tp-pay.snssdk.com/cashdesk", "//fxg.jinritemai.com/vip/center", "/ads/explain", "/falcon/douyin/policy_center", "//lifexue.com/rule/filter", "/webcast/mono/h5/douyin_h5_anchor/template/pages/education_center/index.html", "aliyuncs.com/10006740%40alicloud_app.apk", "/insights/elite/mp_business_elite/pages/", "//v.douyin.com/", "//v9.douyinvod.com/", "//www.iesdouyin.com/share/video/", "//haohuo.jinritemai.com/ecommerce/trade/detail/index.html", "/bytecom/unity/live-online", "http://www.alibabagroup.com/cn/ir/secfilings", "https://www.alibabagroup.com/ir-filings-sec"}));
    }

    public C2388951IXa(boolean z, boolean z2, List<String> list, List<String> list2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = list;
        this.LIZLLL = list2;
    }
}
