package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

@SettingsKey("deeplink_refactor_list")
/* renamed from: X.01Eq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C342901Eq {

    @Group("deeplink_refactor_list")
    public static final C01FV[] LIZ;

    static {
        Object objFromJson = GsonProtectorUtils.fromJson(new Gson(), "[\n  {\n    \"prefix\": \"snssdk1128://aweme/detail_list\",\n    \"refactor_enable\": true\n  },\n  {\n    \"prefix\": \"sslocal://aweme/detail_list\",\n    \"refactor_enable\": true\n  },\n  {\n    \"prefix\": \"snssdk1128://item_slide\",\n    \"refactor_enable\": true\n  },\n  {\n    \"prefix\": \"snssdk1128://user/profile/videos\",\n    \"refactor_enable\": true\n  },\n  {\n    \"prefix\": \"sslocal://user/profile/videos\",\n    \"refactor_enable\": true\n  },\n  {\n    \"prefix\": \"snssdk1128://social/game\",\n    \"refactor_enable\": true\n  },\n  {\n    \"prefix\": \"sslocal://social/game\",\n    \"refactor_enable\": true\n  },\n  {\n    \"prefix\": \"snssdk1128://im/FansGroup/GuestStatePage\",\n    \"refactor_enable\": true\n  },\n  {\n    \"prefix\": \"snssdk1128://im/group/commandinvite\",\n    \"refactor_enable\": true\n  },\n  {\n    \"prefix\": \"sslocal://schoolStory\",\n    \"refactor_enable\": true\n  },\n  {\n    \"prefix\": \"snssdk1128://xtab/jump\",\n    \"refactor_enable\": true\n  },\n  {\n    \"prefix\": \"snssdk1128://topic/detail\",\n    \"refactor_enable\": true\n  },\n  {\n    \"prefix\": \"snssdk1128://mall/xtab\",\n    \"refactor_enable\": true\n  },\n  {\n    \"prefix\": \"sslocal://mall/xtab\",\n    \"refactor_enable\": true\n  },\n  {\n    \"prefix\": \"snssdk2329://mall/xtab\",\n    \"refactor_enable\": true\n  },\n  {\n    \"prefix\": \"snssdk1128://im/poi/customer_message_detail\",\n    \"refactor_enable\": true\n  },\n  {\n    \"prefix\": \"sslocal://im/poi/customer_message_detail\",\n    \"refactor_enable\": true\n  },\n  {\n    \"prefix\": \"snssdk2329://im/poi/customer_message_detail\",\n    \"refactor_enable\": true\n  }\n]", (Class<Object>) C01FV[].class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        LIZ = (C01FV[]) objFromJson;
    }

    @JvmStatic
    public static final C01FV LIZ(String str) {
        if (str == null) {
            return null;
        }
        C01FV[] c01fvArr = new C01FV[0];
        try {
            c01fvArr = (C01FV[]) SettingsManager.getInstance().getValueSafely("deeplink_refactor_list", C01FV[].class, LIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.ex.dee19", "gdee1ref6alllifrem1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (c01fvArr != null) {
            for (C01FV c01fv : c01fvArr) {
                if (StringsKt__StringsJVMKt.startsWith$default(str, c01fv.LIZIZ(), false, 2, null)) {
                    return c01fv;
                }
            }
        }
        return null;
    }
}
