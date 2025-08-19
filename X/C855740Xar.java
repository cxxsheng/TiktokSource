package X;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2feed.helper.ExitMethod;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.setting.services.C2PreviewSettingImpl;
import com.ss.android.ugc.aweme.setting.ui.ShowC2HomePageClickEntrySettingDialog;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.ALambdaS164S0110000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.ALambdaS957S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xar, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C855740Xar {
    public static Dialog LIZIZ;
    public static Dialog LIZJ;
    public static final C855740Xar LIZ = new C855740Xar();
    public static WeakReference<DuxPopupNotice> LIZLLL = new WeakReference<>(null);

    public static void LJ() {
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            Bundle bundle = new Bundle();
            bundle.putString("enterType", ExitMethod.CLICK_BACK_SINGLE_SNACK_BAR.getMethod());
            bundle.putString("route_cid", "C2PreviewConfigHelper_switchToTabAction");
            topTabAbility.switchToTab("homepage_hot", bundle);
        }
    }

    public static void LJFF() {
        DuxPopupNotice duxPopupNotice;
        if (LIZLLL.get() == null) {
            return;
        }
        DuxPopupNotice duxPopupNotice2 = LIZLLL.get();
        if (duxPopupNotice2 != null && duxPopupNotice2 != null && duxPopupNotice2.isShowing() && (duxPopupNotice = LIZLLL.get()) != null) {
            duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
        LIZLLL.clear();
    }

    public static void LIZIZ(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LIZIZ = C2PreviewSettingImpl.LJ().LIZLLL(context, true, new ALambdaS904S0100000_20((Context) context, 99));
    }

    public static void LIZJ(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LIZJ = C2PreviewSettingImpl.LJ().LIZIZ(context, false, true, "home_view", new ALambdaS957S0100000_20(context, 12));
    }

    public static void LIZ(String enterMethod, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (z) {
            str = "on";
        } else {
            str = "off";
        }
        eventMapBuilderNewBuilder.appendParam("to_status", str);
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("square_homeview_setting_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2feed.helper.C2PreviewConfigHelper", "com.ss.android.ugc.aweme.c2feed.helper.C2PreviewConfigHelper", "mobSwitchClick", "(Ljava/lang/String;Z)V", "0");
    }

    public static Dialog LIZLLL(Activity activity, String enterMethod, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        ShowC2HomePageClickEntrySettingDialog showC2HomePageClickEntrySettingDialogLIZIZ = C2PreviewSettingImpl.LJ().LIZIZ(activity, false, z, enterMethod, new ALambdaS164S0110000_20(z2, activity, 0));
        if (showC2HomePageClickEntrySettingDialogLIZIZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(showC2HomePageClickEntrySettingDialogLIZIZ);
        }
        return showC2HomePageClickEntrySettingDialogLIZIZ;
    }
}
