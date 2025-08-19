package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

@SettingsKey("deeplink_back_list_v2_landing_pages")
/* renamed from: X.01G9, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01G9 {

    @Group("deeplink_back_list_v2_landing_pages")
    public static final C348101Gq[] LIZ;

    static {
        Object objFromJson = GsonProtectorUtils.fromJson(new Gson(), "[\n    {\n        \"class_name\": \"com.ss.android.ugc.aweme.search.activity.SearchResultActivity\",\n        \"back_to\": \"feed\",\n        \"refactor_enable\": true\n    },\n    {\n        \"class_name\": \"com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity\",\n        \"back_to\": \"feed\",\n        \"refactor_enable\": true\n    },\n    {\n        \"class_name\": \"com.bytedance.ies.ugc.campaign.kit.ui.CampaignBulletContainerActivity\",\n        \"back_to\": \"feed\",\n        \"refactor_enable\": false\n    },\n    {\n        \"class_name\": \"com.ss.android.ugc.aweme.live.LiveDummyActivity\",\n        \"back_to\": \"feed\",\n        \"refactor_enable\": true\n    },\n    {\n        \"class_name\": \"isHookAMSEnabled\",\n        \"back_to\": \"feed\",\n        \"refactor_enable\": true\n    },\n    {\n        \"class_name\": \"onBeforeMethodInvoke\",\n        \"back_to\": \"feed\",\n        \"refactor_enable\": false\n    },\n    {\n        \"class_name\": \"com.ss.android.ugc.aweme.im.sdk.group.fansgroup.OtherFansGroupActivity\",\n        \"back_to\": \"feed\",\n        \"refactor_enable\": true\n    },\n    {\n        \"class_name\": \"com.ss.android.ugc.aweme.friends.ui.RawAddFriendsActivity\",\n        \"back_to\": \"feed\",\n        \"refactor_enable\": true\n    },\n    {\n        \"class_name\": \"com.ss.android.ugc.aweme.mix.MixDetailActivity\",\n        \"back_to\": \"feed\",\n        \"refactor_enable\": true\n    },\n    {\n        \"class_name\": \"com.ss.android.ugc.aweme.life_service.im.chatroom.LsChatRoomActivity\",\n        \"back_to\": \"feed\",\n        \"refactor_enable\": true\n    },\n    {\n        \"class_name\": \"com.android.ttcjpaysdk.base.h5.CJPayH5Activity\",\n        \"back_to\": \"feed\",\n        \"refactor_enable\": true\n    }\n]", (Class<Object>) C348101Gq[].class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        LIZ = (C348101Gq[]) objFromJson;
    }

    @JvmStatic
    public static final C348101Gq LIZ(String str) {
        boolean z;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        try {
            C348101Gq[] c348101GqArr = (C348101Gq[]) C385001Uv.LJ("ab_repo_cold_boot").LJII("deeplink_back_list_v2_landing_pages", "com/ss/android/ugc/aweme/deeplink/back/BackSettingsList", C348101Gq[].class, LIZ, "ExpGroup1");
            if (c348101GqArr != null) {
                for (C348101Gq c348101Gq : c348101GqArr) {
                    if (c348101Gq != null && c348101Gq.LIZ() != null && StringsKt__StringsJVMKt.startsWith$default(str, c348101Gq.LIZ(), false, 2, null)) {
                        return c348101Gq;
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dee.bac4.bac25", "gdee1ref6alllifrem1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return null;
    }
}
