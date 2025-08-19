package X;

import com.bytedance.timon.disclosure_detection.service.DisclosureDetectionService;
import com.bytedance.timon.disclosure_detection_api.IDisclosureDetectionService;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.compliance.business.protocolmanage.service.DefaultProtocolManagePassService;
import com.ss.android.ugc.aweme.compliance.business.protocolmanage.service.IProtocolManagePassService;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18le, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21421518le {
    public static final boolean LIZ;
    public static final IDisclosureDetectionService LIZIZ;
    public static final Map<String, Map<String, String>> LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v82, types: [com.bytedance.timon.disclosure_detection_api.IDisclosureDetectionService] */
    static {
        DisclosureDetectionService disclosureDetectionServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDisclosureDetectionService.class, false);
        if (serviceFromMap != null) {
            disclosureDetectionServiceLIZJ = (IDisclosureDetectionService) serviceFromMap;
        } else {
            disclosureDetectionServiceLIZJ = DisclosureDetectionService.LIZJ();
        }
        LIZIZ = disclosureDetectionServiceLIZJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZJ = linkedHashMap;
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("privacy_policy", "https://aweme.snssdk.com/draft/douyin_agreement/privacy.html?hide_nav_bar=1"), TuplesKt.to("privacy_policy_brief", "https://api.amemv.com/draft/douyin_agreement/06c0b91e-829a-4742-9bdd-bbc23d9366a4.html?hide_nav_bar=1"), TuplesKt.to("user_agreement", "https://aweme.snssdk.com/draft/douyin_agreement/agreements.html?hide_nav_bar=1"), TuplesKt.to("basic_service", "https://lf9-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/douyin_agreement/3fc2fcc3-2b61-4a81-9933-c4974753a306.html?hide_nav_bar=1"), TuplesKt.to("permission_list", "https://aweme.snssdk.com/draft/douyin_agreement/4b946eba-cd9a-4717-bdab-47d6e85b18b0.html?aid=6864032367200176136&hide_nav_bar=1"), TuplesKt.to("third_party_list", "https://aweme.snssdk.com/draft/douyin_agreement/194077e3-5f6f-4fd8-b7ca-3b2c878bea30.html?aid=6765318474873964556&hide_nav_bar=1"), TuplesKt.to("personal_message_list", "https://api.amemv.com/ucenter_web/app/aweme/personal_information_v2?append_common_params=1&hide_nav_bar=1"), TuplesKt.to("open_source", "https://aweme.snssdk.com/draft/douyin_agreement/open_source.html?hide_nav_bar=1"));
        Map mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("privacy_policy", "https://api.amemv.com/draft/douyin_search_agreement/privacy_policy.html?hide_nav_bar=1"), TuplesKt.to("privacy_policy_brief", "https://api.amemv.com/draft//douyin_search_agreement/privacy_policy_brief.html?hide_nav_bar=1"), TuplesKt.to("user_agreement", "https://api.amemv.com/draft/douyin_search_agreement/user_service_contract.html?hide_nav_bar=1"), TuplesKt.to("basic_service", "https://lf9-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/douyin_agreement/3fc2fcc3-2b61-4a81-9933-c4974753a306.html?hide_nav_bar=1"), TuplesKt.to("permission_list", "https://api.amemv.com/draft/douyin_search_agreement/app_permissions.html?hide_nav_bar=1"), TuplesKt.to("third_party_list", "https://api.amemv.com/draft/douyin_search_agreement/third_party_data_sharing_list.html?hide_nav_bar=1"), TuplesKt.to("personal_message_list", "https://api.amemv.com/ucenter_web/app/aweme/personal_information_v2?append_common_params=1&hide_nav_bar=1"), TuplesKt.to("open_source", "https://api.amemv.com/draft/douyin_search_agreement/open_source_android.html?hide_nav_bar=1"));
        Map mapMutableMapOf3 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("privacy_policy", "https://aweme.snssdk.com/draft/douyin_agreement/privacy.html?hide_nav_bar=1"), TuplesKt.to("privacy_policy_brief", "https://api.amemv.com/draft/douyin_agreement/06c0b91e-829a-4742-9bdd-bbc23d9366a4.html?hide_nav_bar=1"), TuplesKt.to("user_agreement", "https://api.amemv.com/draft/douyin_agreement/agreements.html?hide_nav_bar=1"), TuplesKt.to("basic_service", "https://lf9-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/douyin_agreement/3fc2fcc3-2b61-4a81-9933-c4974753a306.html?hide_nav_bar=1"), TuplesKt.to("permission_list", "https://lf3-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/huoshan/3b53b628-33dc-4b2c-9fae-31756d7fcf9e.html?hide_nav_bar=1"), TuplesKt.to("third_party_list", "https://aweme.snssdk.com/draft/douyin_agreement/194077e3-5f6f-4fd8-b7ca-3b2c878bea30.html?aid=6765318474873964556&hide_nav_bar=1"), TuplesKt.to("personal_message_list", "https://api.amemv.com/ucenter_web/app/aweme/personal_information_v2?append_common_params=1&hide_nav_bar=1"), TuplesKt.to("open_source", "https://aweme.snssdk.com/draft/douyin_agreement/open_source.html?hide_nav_bar=1"));
        Map mapMutableMapOf4 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("privacy_policy", "https://api.amemv.com/draft/yumme/privacy_policy_qt.html?hide_nav_bar=1"), TuplesKt.to("privacy_policy_brief", "https://aweme.snssdk.com/draft/douyin_agreement/06c0b91e-829a-4742-9bdd-bbc23d9366a4.html?hide_nav_bar=1"), TuplesKt.to("user_agreement", "https://api.amemv.com/draft/douyin_agreement/agreements.html?hide_nav_bar=1"), TuplesKt.to("basic_service", "https://lf9-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/douyin_agreement/3fc2fcc3-2b61-4a81-9933-c4974753a306.html?hide_nav_bar=1"), TuplesKt.to("permission_list", "https://api.amemv.com/draft/yumme/permission-usages_qt.html?hide_nav_bar=1"), TuplesKt.to("third_party_list", "https://aweme.snssdk.com/draft/yumme/thirdparty_sdk_qt.html?hide_nav_bar=1"), TuplesKt.to("personal_message_list", "https://api.amemv.com/ucenter_web/app/aweme/personal_information_v2?append_common_params=1&hide_nav_bar=1"), TuplesKt.to("open_source", "https://aweme.snssdk.com/draft/douyin_agreement/open_source.html?hide_nav_bar=1"));
        Map mapMutableMapOf5 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("privacy_policy", "https://lf3-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/douyin_mall/privacy_qt.html?hide_nav_bar=1"), TuplesKt.to("privacy_policy_brief", "https://aweme.snssdk.com/draft/douyin_agreement/06c0b91e-829a-4742-9bdd-bbc23d9366a4.html?hide_nav_bar=1"), TuplesKt.to("user_agreement", "https://aweme.snssdk.com/draft/douyin_agreement/agreements.html?hide_nav_bar=1"), TuplesKt.to("basic_service", "https://lf9-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/douyin_agreement/3fc2fcc3-2b61-4a81-9933-c4974753a306.html?hide_nav_bar=1"), TuplesKt.to("permission_list", "https://lf26-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/douyin_mall/permission_usages_qt.html?hide_nav_bar=1"), TuplesKt.to("third_party_list", "https://lf3-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/douyin_mall/thirdparty_sdk_qt.html?hide_nav_bar=1"), TuplesKt.to("personal_message_list", "https://api.amemv.com/ucenter_web/app/aweme/personal_information_v2?append_common_params=1&hide_nav_bar=1"), TuplesKt.to("open_source", "https://aweme.snssdk.com/draft/douyin_agreement/open_source.html?hide_nav_bar=1"));
        Map mapMutableMapOf6 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("privacy_policy", "https://lf3-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/douyin_agreement/380006f8-6557-4965-b545-33a97625d9f5.html?hide_nav_bar=1"), TuplesKt.to("user_agreement", "https://lf3-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/douyin_agreement/26cc76ba-c2e5-4213-b59e-d0231b7ff602.html?hide_nav_bar=1"));
        Map mapMutableMapOf7 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("privacy_policy", "https://lf3-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/NowCN/a14c01b4-2078-45ce-aef7-1f38aa776247.html?hide_nav_bar=1"), TuplesKt.to("user_agreement", "https://lf3-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/NowCN/9a409919-c476-4522-be9b-f09241e236e4.html?hide_nav_bar=1"), TuplesKt.to("basic_service", "https://lf9-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/douyin_agreement/3fc2fcc3-2b61-4a81-9933-c4974753a306.html?hide_nav_bar=1"), TuplesKt.to("permission_list", "https://lf3-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/NowCN/e9d67b22-a40d-46e7-8051-e36861e3bc27.html?hide_nav_bar=1"), TuplesKt.to("third_party_list", "https://lf3-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/NowCN/60fb7bc9-db6f-4539-bb75-a4491d5cb6fd.html?hide_nav_bar=1"), TuplesKt.to("privacy_policy_brief", "https://lf3-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/NowCN/231bee9d-9d88-4664-84a1-a963505c682d.html?hide_nav_bar=1"), TuplesKt.to("open_source", "https://aweme.snssdk.com/draft/douyin_agreement/open_source.html?hide_nav_bar=1"));
        linkedHashMap.put("1128", mapMutableMapOf);
        linkedHashMap.put("615883", mapMutableMapOf2);
        linkedHashMap.put("8663", mapMutableMapOf3);
        linkedHashMap.put("568863", mapMutableMapOf4);
        linkedHashMap.put("561124", mapMutableMapOf5);
        linkedHashMap.put("1128os", mapMutableMapOf6);
        linkedHashMap.put("1349", mapMutableMapOf7);
        LIZ = true;
        if (disclosureDetectionServiceLIZJ != null) {
            disclosureDetectionServiceLIZJ.LIZIZ(linkedHashMap);
        }
    }

    public static String LIZ(String protocolKey) {
        IProtocolManagePassService iProtocolManagePassServiceLIZ;
        Intrinsics.checkNotNullParameter(protocolKey, "protocolKey");
        if (!LIZ) {
            return null;
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IProtocolManagePassService.class, false);
        if (serviceFromMap != null) {
            iProtocolManagePassServiceLIZ = (IProtocolManagePassService) serviceFromMap;
        } else {
            iProtocolManagePassServiceLIZ = DefaultProtocolManagePassService.LIZ();
        }
        return iProtocolManagePassServiceLIZ.getProtocol(protocolKey);
    }

    public static String LIZIZ(String appId, String protocolKey) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(protocolKey, "protocolKey");
        Map map = (Map) ((LinkedHashMap) LIZJ).get(appId);
        if (map != null) {
            return (String) map.get(protocolKey);
        }
        return null;
    }
}
