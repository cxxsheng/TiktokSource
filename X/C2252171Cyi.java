package X;

import Y.ACallableS434S0100000_48;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.metrics.MobClickHelperV3$TrickEvent;
import com.ss.android.ugc.aweme.setting.ui.DiskDeepCleanActivity;
import com.ss.android.ugc.aweme.setting.ui.DiskManagerActivity;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cyi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2252171Cyi extends C852090XOa {
    public static final /* synthetic */ int q = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2252171Cyi(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
    }

    @Override // X.C852090XOa
    public final void LJJJLL(InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) throws Resources.NotFoundException {
        Intent intent;
        boolean zLIZ = C479601n5.LIZ();
        C0XJ1 c0xj1 = C0XJ1.LIZIZ;
        String msg = "clickClearCache enableSettingDiskManager: " + zLIZ;
        c0xj1.getClass();
        Intrinsics.checkNotNullParameter(msg, "msg");
        c0xj1.LIZ.LIZLLL("SideBarCleanCacheComponent", msg);
        final FragmentActivity activity = this.a.LIZ.getActivity();
        if (activity != null) {
            if (zLIZ) {
                if (C01DO.LIZ) {
                    intent = new Intent(activity, (Class<?>) DiskDeepCleanActivity.class);
                    intent.putExtra("enter_from", this.p.LJ());
                } else {
                    intent = new Intent(activity, (Class<?>) DiskManagerActivity.class);
                    intent.putExtra("enter_from", this.p.LJ());
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", this.p.LJ());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_storage_space", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.sidebar.SideBarCleanCacheComponent", "com.ss.android.ugc.aweme.setting.ui.sidebar.SideBarCleanCacheComponent", "clickClearCache", "()V", "0");
                return;
            }
            MobClickHelperV3$TrickEvent mobClickHelperV3$TrickEvent = new MobClickHelperV3$TrickEvent("click_clean_cache_button");
            mobClickHelperV3$TrickEvent.LJ("enter_from", this.p.LJ(), InterfaceC1992507kW.LIZ);
            mobClickHelperV3$TrickEvent.post();
            C0H0B.LIZ();
            try {
                String[] stringArray = activity.getResources().getStringArray(R.array.__res_0x7f030012);
                Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new AlertDialog.Builder(activity).setItems(stringArray, new DialogInterface.OnClickListener() { // from class: X.1BrU
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        if (i == 0) {
                            Task taskCallInBackground = Task.callInBackground(new ACallableS434S0100000_48(activity, 18));
                            final Activity activity2 = activity;
                            final C2252171Cyi c2252171Cyi = this;
                            taskCallInBackground.continueWith(new Continuation() { // from class: X.1BrT
                                @Override // bolts.Continuation
                                public final Object then(Task task) {
                                    if (task.isCompleted()) {
                                        DmtToast.makePositiveToast(activity2, R.string.__res_0x7f111478);
                                        c2252171Cyi.LJJJZ("0KB");
                                    }
                                    return Unit.INSTANCE;
                                }
                            }, Task.UI_THREAD_EXECUTOR);
                        }
                    }
                }).create());
            } catch (WindowManager.BadTokenException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.si.SideBarCleanCacheComponent", "clecanodis3man", "android/view/WindowManager$BadTokenException", ProfileManager.VERSION);
                C0XJ1 c0xj12 = C0XJ1.LIZIZ;
                c0xj12.getClass();
                c0xj12.LIZ.LIZ("SideBarCleanCacheComponent", "clear cache without disk manager failed");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
