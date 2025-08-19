package X;

import android.os.Bundle;
import com.bytedance.scene.Scene;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0evs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1111930evs {
    public static final C1111930evs LIZ = new C1111930evs();

    public static String LIZ(Bundle bundle) {
        if (bundle == null) {
            return "";
        }
        String string = bundle.getString("show_from");
        if ((string != null || (string = bundle.getString("enter_from")) != null) && string.length() != 0) {
            return string;
        }
        String string2 = bundle.getString(Scene.SCENE_SERVICE);
        if (Intrinsics.areEqual(string2, "mall")) {
            return "ecom_shop_home_page";
        }
        if (!Intrinsics.areEqual(string2, "pay_result")) {
            return "";
        }
        return "pay_finished_page";
    }

    public static void LIZIZ(String str, String target) {
        Intrinsics.checkNotNullParameter(target, "target");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("widget_type", "ug_ecom_widget");
        eventMapBuilderNewBuilder.appendParam("show_from", str);
        eventMapBuilderNewBuilder.appendParam("load_type", "long_picture");
        eventMapBuilderNewBuilder.appendParam("user_id", AccountProxyService.userService().getCurUserId());
        eventMapBuilderNewBuilder.appendParam("device_id", DeviceRegisterManager.getDeviceId());
        eventMapBuilderNewBuilder.appendParam("click_target", target);
        eventMapBuilderNewBuilder.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_widget_guide_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.marketing.impl.utils.ShopWidgetMobHelper", "com.ss.android.ugc.aweme.marketing.impl.utils.ShopWidgetMobHelper", "mobWidgetGuideClick", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
