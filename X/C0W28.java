package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W28, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W28 {
    public static volatile boolean LIZ;

    public static void LIZLLL() {
        if (LIZ) {
            return;
        }
        LIZ = true;
        C2397761Imx.LIZIZ.getPushSettingsManager().LIZLLL(new C0W5X() { // from class: X.0W29
            @Override // X.C0W5X
            public final boolean S() {
                return false;
            }

            @Override // X.C0W5X
            public final void onFailed(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                C0W28.LIZ = false;
            }

            @Override // X.C0W5X
            public final void onSuccess(PushSettings settings) {
                Intrinsics.checkNotNullParameter(settings, "settings");
                C0W28.LIZ = false;
            }
        }, false, false, "");
    }

    public static void LIZ(String enterFrom, String itemId) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        LIZIZ("click", enterFrom, itemId);
    }

    public static void LIZJ(String enterFrom, String itemId) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        LIZIZ("show", enterFrom, itemId);
    }

    public static void LIZIZ(String str, String str2, String str3) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("event_type", str);
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam("item_id", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("privacy_setting_opt", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.utils.PrivacySettingOptHelper", "com.ss.android.ugc.aweme.setting.utils.PrivacySettingOptHelper", "mobInner", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
