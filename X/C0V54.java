package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("account_privacy_settings_v2")
/* renamed from: X.0V54, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V54 {

    @Group(isDefault = true, value = "默认值")
    public static final Map<String, C0V56> LIZ;
    public static final Map<String, Object> LIZIZ;

    static {
        Map<String, C0V56> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("mcn_organization", new C0V56("同意协议", "自运营账号相关协议", "已阅读并同意 ", "已阅读并同意 ", "；本账号及服务约定以本次协议为准，不适用抖音用户协议及隐私政策。", "；本账号及服务约定以本次协议为准，不适用抖音用户协议及隐私政策。", CollectionsKt__CollectionsKt.listOf((Object[]) new C320110CZy[]{new C320110CZy(" 公会自运营账号服务协议 ", "https://lf26-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/webcast_all_anchor/a9921ec6-6fc8-4545-b908-fbbef4d1a439.html"), new C320110CZy(" 数据处理协议", "https://lf3-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/webcast_all_anchor/3f4bc21d-4056-45a0-8a63-46bbd45d207b.html")}))), TuplesKt.to("employee", new C0V56("同意并绑定", "用户协议及隐私政策", "已阅读并同意", "为保障你的合法权益，请阅读并同意", "", "", CollectionsKt__CollectionsJVMKt.listOf(new C320110CZy("《抖音企业员工号服务协议》", "https://renzheng-doc.douyin.com/docs/6660/yghfwxy/")))), TuplesKt.to("dmall", new C0V56("同意并绑定", "用户协议及隐私政策", "已阅读并同意", "为保障你的合法权益，请阅读并同意", "", "", CollectionsKt__CollectionsJVMKt.listOf(new C320110CZy("《抖店导购号服务协议》", "https://school.jinritemai.com/doudian/web/article/aHVrLD8zKMcA")))), TuplesKt.to("expert", new C0V56("同意并绑定", "用户协议及隐私政策", "已阅读并同意", "为保障你的合法权益，请阅读并同意", "", "", CollectionsKt__CollectionsJVMKt.listOf(new C320110CZy("《生活服务机构自有账号服务协议》", "https://lf3-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/lifeservice-legal/MCNaccountprotocol.html")))), TuplesKt.to("caterer", new C0V56("同意并绑定", "用户协议及隐私政策", "已阅读并同意", "为保障你的合法权益，请阅读并同意", "", "", CollectionsKt__CollectionsJVMKt.listOf(new C320110CZy("《抖音生活服务店员账号功能服务协议》", "https://lf9-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/lifeservice-legal/1a4617fa-9e45-4946-bb31-5f106531de77.html")))), TuplesKt.to("crafts", new C0V56("同意并绑定", "用户协议及隐私政策", "已阅读并同意", "为保障你的合法权益，请阅读并同意", "", "", CollectionsKt__CollectionsJVMKt.listOf(new C320110CZy("《生活服务商家职人账号功能服务协议》", "https://lf3-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/local_bussiness/415b7a6f-3ad0-4938-bece-ee7e4c9f34ad.html")))));
        LIZ = mapMapOf;
        Map<String, C0V56> map = (Map) SettingsManager.getInstance().getValueSafely("account_privacy_settings_v2", Map.class, mapMapOf);
        if (map != null) {
            mapMapOf = map;
        }
        LIZIZ = mapMapOf;
    }

    public static C0V56 LIZ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        Object obj = LIZIZ.get(source);
        if (obj == null) {
            return null;
        }
        try {
            return (C0V56) GsonProtectorUtils.fromJson(GsonUtil.getGson(), GsonProtectorUtils.toJson(GsonUtil.getGson(), obj), C0V56.class);
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.pho11.mai28.acc23", "gacc1pri4polcon", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            AccountLog.LIZJ("AccountPrivacySettings", message);
            return null;
        }
    }
}
