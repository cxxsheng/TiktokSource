package X;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.floatview.VideoFloatWindowGuideDialog;
import com.bytedance.android.livesdk.floatview.mob.VideoFloatWindowLogger;
import com.bytedance.android.livesdk.floatwindow.PermissionUtil;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aSn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C940140aSn {
    public static boolean LIZ;
    public static final boolean LIZIZ;
    public static final List<String> LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;
    public static boolean LJFF;

    public static boolean LIZIZ() {
        if (LiveFlavorUtils.isDouyin && !LIZLLL()) {
            return true;
        }
        return false;
    }

    static {
        boolean zBooleanValue;
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0Oob
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        if (value != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        LIZIZ = zBooleanValue;
        LIZJ = CollectionsKt__CollectionsKt.mutableListOf("ecom_order", "ecom_consulting", "ecom_product_detail");
    }

    public static boolean LIZ() {
        Integer value = new SSettingKey<Integer>() { // from class: X.0Ofz
        }.getValue();
        if (value != null && value.intValue() == 1) {
            return false;
        }
        Boolean value2 = new SSettingKey<Boolean>() { // from class: X.0aSr
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        return value2.booleanValue();
    }

    public static boolean LJ() {
        if (LIZLLL() && LivePluginProperties.LIVE_FLOAT_WINDOW_OPEN.LIZ().booleanValue() && PermissionUtil.hasPipPermission(C442650HHg.LIZ())) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL() {
        if (!LiveFlavorUtils.isDouyin || Build.VERSION.SDK_INT < 26 || !new SSettingKey<Boolean>() { // from class: X.0aSp
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue() || !C442650HHg.LIZ().getPackageManager().hasSystemFeature("android.software.picture_in_picture")) {
            return false;
        }
        if (!LIZLLL) {
            if (!new SSettingKey<Boolean>() { // from class: X.0aSo
                {
                    Boolean bool = Boolean.FALSE;
                }
            }.getValue().booleanValue()) {
                return false;
            }
            List<? extends String> value = new SSettingKey<List<? extends String>>() { // from class: X.0Osb
                {
                    new ArrayList();
                    new ArrayList();
                }
            }.getValue();
            if (C940190aSs.LIZ == null) {
                if (!TextUtils.isEmpty(C02UJ.LIZ("ro.miui.ui.version.name"))) {
                    C02UJ.LIZ("ro.miui.ui.version.name");
                    C940190aSs.LIZ = "MIUI";
                } else if (!TextUtils.isEmpty(C02UJ.LIZ("ro.build.version.emui"))) {
                    C02UJ.LIZ("ro.build.version.emui");
                    C940190aSs.LIZ = "EMUI";
                } else if (!TextUtils.isEmpty(C02UJ.LIZ("ro.build.version.opporom"))) {
                    C02UJ.LIZ("ro.build.version.opporom");
                    C940190aSs.LIZ = "OPPO";
                } else if (!TextUtils.isEmpty(C02UJ.LIZ("ro.vivo.os.version"))) {
                    C02UJ.LIZ("ro.vivo.os.version");
                    C940190aSs.LIZ = "VIVO";
                } else if (!TextUtils.isEmpty(C02UJ.LIZ("ro.smartisan.version"))) {
                    C02UJ.LIZ("ro.smartisan.version");
                    C940190aSs.LIZ = "SMARTISAN";
                } else if (Build.DISPLAY.toUpperCase().contains("FLYME")) {
                    C940190aSs.LIZ = "FLYME";
                } else {
                    C940190aSs.LIZ = Build.MANUFACTURER.toUpperCase();
                }
                C940190aSs.LIZ.equals("");
            }
            if (value.contains(C940190aSs.LIZ)) {
                return false;
            }
        }
        return true;
    }

    public static void LJFF(Context context) {
        LJ = true;
        C940200aSt.LIZ = "91101698";
        C940200aSt.LIZIZ = LIZIZ;
        PermissionUtil.jumpOverlayPermissionPage(context);
    }

    public static boolean LIZJ(Context context) {
        if (LIZIZ() && LivePluginProperties.LIVE_FLOAT_WINDOW_OPEN.LIZ().booleanValue() && PermissionUtil.hasOverlayPermission(context)) {
            return true;
        }
        return false;
    }

    public static void LJII(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new VideoFloatWindowGuideDialog(activity));
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_FLOAT_WINDOW_GUIDE;
        Boolean bool = Boolean.TRUE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        Lazy<VideoFloatWindowLogger> lazy = VideoFloatWindowLogger.LIZ;
        C04KN.LIZ().getClass();
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live_view";
        c274780Aj3.LIZIZ = "live_detail";
        iLiveLoggerLIZLLL.sendLog("mini_window_guide_show", null, c274780Aj3, Room.class);
    }

    public static void LJI(FragmentActivity fragmentActivity) {
        if (!LIZLLL() ? !(!LIZIZ() || !C940170aSq.LIZ.getValue().booleanValue() || LivePluginProperties.LIVE_FLOAT_WINDOW_GUIDE.LIZ().booleanValue() || !LIZ || LivePluginProperties.LIVE_FLOAT_WINDOW_OPEN.LIZ().booleanValue()) : !(LivePluginProperties.LIVE_FLOAT_WINDOW_GUIDE.LIZ().booleanValue() || !LIZ || LivePluginProperties.LIVE_FLOAT_WINDOW_OPEN.LIZ().booleanValue())) {
            if (fragmentActivity != null) {
                if (!fragmentActivity.isFinishing()) {
                    try {
                        LJII(fragmentActivity);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.flo2.VideoFloatWindowHelper", "onAudienceInteractionFragmentResume", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            } else {
                return;
            }
        } else if (fragmentActivity == null) {
            return;
        }
        if (OrientationUtils.LJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(fragmentActivity))) {
            LIZLLL = ScreenUtils.isNavBarVisible(fragmentActivity);
        }
    }
}
