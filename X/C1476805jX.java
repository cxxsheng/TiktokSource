package X;

import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.data.AutoPlayRepo;
import com.ss.android.ugc.aweme.setting.ui.SettingPlayerManagerActivity;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS415S0000000_2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05jX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1476805jX {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        if (!C1669160tQd.LIZIZ()) {
            return false;
        }
        return AutoPlayRepo.LIZIZ().getBoolean("ap_pip_switch", false);
    }

    public static void LIZIZ(SettingPlayerManagerActivity context) {
        final String str;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = !LIZ();
        if (z && !C1669160tQd.LIZIZ() && !C1669160tQd.LIZ(context)) {
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
            duxAlertDialogBuilder.message("请前往设置页授予抖音悬浮窗权限");
            duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f111e60, AFLambdaS415S0000000_2.get$arr$(25));
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuilder.build());
        }
        if (z) {
            str = "on";
        } else {
            str = "off";
        }
        Task.callInBackground(new Callable() { // from class: X.01xP
            @Override // java.util.concurrent.Callable
            public final Object call() {
                TrackerAttributionWrapper.mobClickHelperOnEventV3("autoslide_small_window_mode_setting", (Map<String, String>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("to_status", str)), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.utils.AutoPlayTracker", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.utils.AutoPlayTracker$reportPIPSwitch$1", "call", "()V", "0");
                return Unit.INSTANCE;
            }
        });
        AutoPlayRepo.LIZIZ().storeBoolean("ap_pip_switch", z);
    }
}
