package X;

import android.content.Context;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.listener.IDesktopInstallListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.AppWidgetMappingsUtil;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.RomStatusUtil;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0et4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1110190et4 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL() {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_desktop_app_authorize_show", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(TuplesKt.to("authorize_type", "shortcut")), "com.bytedance.android.ug.legacy.desktopguide.mob.DesktopAppMob", "com.bytedance.android.ug.legacy.desktopguide.mob.DesktopAppMob", "logDesktopAppAuthorizeShow", "(Ljava/lang/String;)V", "0");
    }

    public static void LIZJ(String clickTarget) {
        Intrinsics.checkNotNullParameter(clickTarget, "clickTarget");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_desktop_app_authorize_click", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(TuplesKt.to("authorize_type", "shortcut"), TuplesKt.to("click_target", clickTarget)), "com.bytedance.android.ug.legacy.desktopguide.mob.DesktopAppMob", "com.bytedance.android.ug.legacy.desktopguide.mob.DesktopAppMob", "logDesktopAppAuthorizeClick", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZ(Map params, C1110200et5 c1110200et5) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (c1110200et5 != null) {
            if (StringExtKt.isNotNullOrEmpty(c1110200et5.LIZ)) {
                params.put("ui_type", c1110200et5.LIZ);
            }
            if (StringExtKt.isNotNullOrEmpty(c1110200et5.LIZIZ)) {
                params.put("mid_ui_type", c1110200et5.LIZIZ);
            }
            if (StringExtKt.isNotNullOrEmpty(c1110200et5.LIZJ)) {
                params.put("is_authorized_before_guide", c1110200et5.LIZJ);
            }
        }
    }

    public static void LIZIZ(String sceneName, String enterFrom, String guideMidType, String installType, String installName, String popType, String popupType) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(guideMidType, "guideMidType");
        Intrinsics.checkNotNullParameter(installType, "installType");
        Intrinsics.checkNotNullParameter(installName, "installName");
        Intrinsics.checkNotNullParameter(popType, "popType");
        Intrinsics.checkNotNullParameter(popupType, "popupType");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_desktop_client_add_success_popup_show", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(TuplesKt.to("scene_name", sceneName), TuplesKt.to("enter_from", enterFrom), TuplesKt.to("guide_mid_type", guideMidType), TuplesKt.to("install_type", installType), TuplesKt.to("install_name", installName), TuplesKt.to("popup_type", popupType), TuplesKt.to("pop_type", popType)), "com.bytedance.android.ug.legacy.desktopguide.mob.DesktopAppMob", "com.bytedance.android.ug.legacy.desktopguide.mob.DesktopAppMob", "logDesktopAppAddSuccessPopupShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJFF(String sceneName, String enterFrom, String installType, String installName, String popType, String str, HashMap map) {
        String jSONString;
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(installType, "installType");
        Intrinsics.checkNotNullParameter(installName, "installName");
        Intrinsics.checkNotNullParameter(popType, "popType");
        Pair[] pairArr = new Pair[8];
        pairArr[0] = TuplesKt.to("scene_name", sceneName);
        pairArr[1] = TuplesKt.to("enter_from", enterFrom);
        pairArr[2] = TuplesKt.to("install_type", installType);
        pairArr[3] = TuplesKt.to("install_name", installName);
        pairArr[4] = TuplesKt.to("pop_type", popType);
        pairArr[5] = TuplesKt.to("growth_deepevent", ProfileManager.VERSION);
        pairArr[6] = TuplesKt.to("pitaya_trace_id", str);
        if (map != null) {
            jSONString = FormatExtensionKtKt.toJSONString(map);
        } else {
            jSONString = null;
        }
        pairArr[7] = TuplesKt.to(MiPushMessage.KEY_EXTRA, jSONString);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_desktop_app_guide_show", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(pairArr), "com.bytedance.android.ug.legacy.desktopguide.mob.DesktopAppMob", "com.bytedance.android.ug.legacy.desktopguide.mob.DesktopAppMob", "logDesktopAppGuideShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Ljava/lang/String;)V", "0");
    }

    public static void LJ(String sceneName, String enterFrom, String installType, String installName, String popType, String clickTarget, String str, HashMap map) {
        String jSONString;
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(installType, "installType");
        Intrinsics.checkNotNullParameter(installName, "installName");
        Intrinsics.checkNotNullParameter(popType, "popType");
        Intrinsics.checkNotNullParameter(clickTarget, "clickTarget");
        Pair[] pairArr = new Pair[9];
        pairArr[0] = TuplesKt.to("scene_name", sceneName);
        pairArr[1] = TuplesKt.to("enter_from", enterFrom);
        pairArr[2] = TuplesKt.to("install_type", installType);
        pairArr[3] = TuplesKt.to("install_name", installName);
        pairArr[4] = TuplesKt.to("pop_type", popType);
        pairArr[5] = TuplesKt.to("click_target", clickTarget);
        pairArr[6] = TuplesKt.to("pitaya_trace_id", str);
        pairArr[7] = TuplesKt.to("growth_deepevent", ProfileManager.VERSION);
        if (map != null) {
            jSONString = FormatExtensionKtKt.toJSONString(map);
        } else {
            jSONString = null;
        }
        pairArr[8] = TuplesKt.to(MiPushMessage.KEY_EXTRA, jSONString);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_desktop_app_guide_click", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(pairArr), "com.bytedance.android.ug.legacy.desktopguide.mob.DesktopAppMob", "com.bytedance.android.ug.legacy.desktopguide.mob.DesktopAppMob", "logDesktopAppGuideClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Ljava/lang/String;)V", "0");
    }

    public static void LJIIJ(String sceneName, String enterFrom, String guideMidType, String installType, String installName, String popType, HashMap map, String str, C1110200et5 c1110200et5) {
        String jSONString;
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(guideMidType, "guideMidType");
        Intrinsics.checkNotNullParameter(installType, "installType");
        Intrinsics.checkNotNullParameter(installName, "installName");
        Intrinsics.checkNotNullParameter(popType, "popType");
        Pair[] pairArr = new Pair[10];
        pairArr[0] = TuplesKt.to("scene_name", sceneName);
        pairArr[1] = TuplesKt.to("enter_from", enterFrom);
        pairArr[2] = TuplesKt.to("guide_mid_type", guideMidType);
        pairArr[3] = TuplesKt.to("install_type", installType);
        pairArr[4] = TuplesKt.to("install_name", installName);
        pairArr[5] = TuplesKt.to("pop_type", popType);
        pairArr[6] = TuplesKt.to("load_status", String.valueOf(1));
        pairArr[7] = TuplesKt.to("pitaya_trace_id", str);
        pairArr[8] = TuplesKt.to("growth_deepevent", ProfileManager.VERSION);
        if (map != null) {
            jSONString = FormatExtensionKtKt.toJSONString(map);
        } else {
            jSONString = null;
        }
        pairArr[9] = TuplesKt.to(MiPushMessage.KEY_EXTRA, jSONString);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        LIZ(mapMutableMapOf, c1110200et5);
        RomStatusUtil romStatus = AppWidgetUtils.LIZ.getRomStatus();
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        romStatus.getClass();
        int iLIZJ = RomStatusUtil.LIZJ(applicationContext);
        if (iLIZJ > 0) {
            mapMutableMapOf.put("ug_vivo_launcher_version", String.valueOf(iLIZJ));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_desktop_app_mid_show", (Map<String, String>) mapMutableMapOf, "com.bytedance.android.ug.legacy.desktopguide.mob.DesktopAppMob", "com.bytedance.android.ug.legacy.desktopguide.mob.DesktopAppMob", "logDesktopAppMidShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/HashMap;Ljava/lang/String;Lcom/bytedance/android/ug/legacy/api/desktopguide/ExtraUgCustomMobParams;)V", "0");
    }

    public static void LJIIIIZZ(String sceneName, String enterFrom, String guideMidType, String installType, String installName, String popType, String clickTarget, HashMap map, String str, C1110200et5 c1110200et5) {
        String jSONString;
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(guideMidType, "guideMidType");
        Intrinsics.checkNotNullParameter(installType, "installType");
        Intrinsics.checkNotNullParameter(installName, "installName");
        Intrinsics.checkNotNullParameter(popType, "popType");
        Intrinsics.checkNotNullParameter(clickTarget, "clickTarget");
        Pair[] pairArr = new Pair[10];
        pairArr[0] = TuplesKt.to("scene_name", sceneName);
        pairArr[1] = TuplesKt.to("enter_from", enterFrom);
        pairArr[2] = TuplesKt.to("guide_mid_type", guideMidType);
        pairArr[3] = TuplesKt.to("install_type", installType);
        pairArr[4] = TuplesKt.to("install_name", installName);
        pairArr[5] = TuplesKt.to("pop_type", popType);
        pairArr[6] = TuplesKt.to("click_target", clickTarget);
        pairArr[7] = TuplesKt.to("growth_deepevent", ProfileManager.VERSION);
        pairArr[8] = TuplesKt.to("pitaya_trace_id", str);
        if (map != null) {
            jSONString = FormatExtensionKtKt.toJSONString(map);
        } else {
            jSONString = null;
        }
        pairArr[9] = TuplesKt.to(MiPushMessage.KEY_EXTRA, jSONString);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        LIZ(mapMutableMapOf, c1110200et5);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_desktop_app_mid_click", (Map<String, String>) mapMutableMapOf, "com.bytedance.android.ug.legacy.desktopguide.mob.DesktopAppMob", "com.bytedance.android.ug.legacy.desktopguide.mob.DesktopAppMob", "logDesktopAppMidClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Ljava/lang/String;Lcom/bytedance/android/ug/legacy/api/desktopguide/ExtraUgCustomMobParams;)V", "0");
        AppWidgetKey appWidgetKeyLIZIZ = C1117860f5R.LIZIZ(installName);
        if (appWidgetKeyLIZIZ != null) {
            AppWidgetMappingsUtil.LIZ.getClass();
            if ((AppWidgetMappingsUtil.LIZ(appWidgetKeyLIZIZ) instanceof AbstractC1113270ey2) && Intrinsics.areEqual(clickTarget, IDesktopInstallListener.WidgetAuthClickType.CLICK_INSTALL_TYPE.getType())) {
                C1110300etF c1110300etF = new C1110300etF(null, installType, installName, "install", "user_operation", System.currentTimeMillis(), 65);
                C1110260etB c1110260etB = new C1110260etB(installName, "widget", popType, guideMidType, sceneName, enterFrom, 192);
                DesktopAppManager.INSTANCE.getClass();
                DesktopAppManager.LJIILLIIL(c1110300etF, c1110260etB);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, long r8, java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.util.HashMap r14) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1110190et4.LJI(java.lang.String, java.lang.String, java.lang.String, java.lang.String, long, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.HashMap):void");
    }
}
