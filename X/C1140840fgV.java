package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0fgV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1140840fgV {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ() {
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility == null) {
            return "";
        }
        return topTabAbility.getEnterFrom(topTabAbility.currentShowTab(), true);
    }

    @JvmStatic
    public static final void LIZIZ(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("byte_free_toast", new JSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", LIZ()), TuplesKt.to(MiPushMessage.KEY_TITLE, title))), "com.ss.android.ugc.aweme.detail.FreeFlowToast.FreeFlowToastReporter", "com.ss.android.ugc.aweme.detail.FreeFlowToast.FreeFlowToastReporter", "reportFreeFlowToastShow", "(Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LIZJ(boolean z) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("no_wifi_toast", new JSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", LIZ()), TuplesKt.to("is_free_traffic_show", Integer.valueOf(z ? 1 : 0)))), "com.ss.android.ugc.aweme.detail.FreeFlowToast.FreeFlowToastReporter", "com.ss.android.ugc.aweme.detail.FreeFlowToast.FreeFlowToastReporter", "reportNoWifiToastShow", "(Z)V", ProfileManager.VERSION);
    }
}
