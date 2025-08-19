package X;

import Y.ACListenerS50S0200000_38;
import Y.ACListenerS560S0100000_38;
import Y.ARunnableS13S0110000_4;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.api.BlockApi;
import com.ss.android.ugc.aweme.profile.experiment.BlockItSeeMeTextExperiment;
import com.ss.android.ugc.aweme.profile.model.User;
import t.TimonTransmit;

/* renamed from: X.10X2, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10X2 {
    /* JADX WARN: Type inference failed for: r4v0, types: [X.10WN] */
    public static void LIZIZ(Context context, final User user, final Handler handler, final DialogInterface.OnClickListener onClickListener, DialogInterface.OnCancelListener onCancelListener, final C10WS c10ws) {
        if (user != null && handler != null && context != null) {
            ?? r4 = new DialogInterface.OnClickListener() { // from class: X.10WN
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    C10WS c10ws2 = c10ws;
                    User user2 = user;
                    Handler handler2 = handler;
                    DialogInterface.OnClickListener onClickListener2 = onClickListener;
                    if (i != -2) {
                        if (i == -1) {
                            if (c10ws2 != null && !TextUtils.isEmpty(c10ws2.LIZIZ)) {
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("previous_page", c10ws2.LIZ);
                                eventMapBuilderNewBuilder.appendParam("enter_from", c10ws2.LIZIZ);
                                eventMapBuilderNewBuilder.appendParam("to_user_id", user2.getUid());
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("confirm_exclude", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.bussniss.blockseeme.ProfileBlockPeopleDialogManager", "com.ss.android.ugc.aweme.profile.bussniss.blockseeme.ProfileBlockPeopleDialogManager", "lambda$getOnClickListener$0", "(Lcom/ss/android/ugc/aweme/profile/blocksee/BlockPeopleRequestPara;Lcom/ss/android/ugc/aweme/profile/model/User;Landroid/os/Handler;Landroid/content/DialogInterface$OnClickListener;Landroid/content/DialogInterface;I)V", ProfileManager.VERSION);
                                if (TextUtils.equals(c10ws2.LIZIZ, "privacy_setting")) {
                                    PrivacyPermissionService.LIZIZ.LJJIJIIJI(1, "隐私设置页", "点击确认按钮：不让Ta看二次确认", user2.getUid());
                                } else if (TextUtils.equals(c10ws2.LIZIZ, "block_auth")) {
                                    PrivacyPermissionService.LIZIZ.LJJIJIIJI(1, "拉黑确认弹窗", "点击确认按钮：不让Ta看二次确认", user2.getUid());
                                }
                            }
                            BlockApi.LIZIZ(handler2, new BlockApi.BlockRequestBean(user2.getUid(), user2.getSecUid(), 1, 1, c10ws2.LJ));
                            return;
                        }
                        return;
                    }
                    if (c10ws2 != null && !TextUtils.isEmpty(c10ws2.LIZIZ)) {
                        String uid = null;
                        if (TextUtils.equals(c10ws2.LIZIZ, "privacy_setting")) {
                            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                            if (user2 != null) {
                                uid = user2.getUid();
                            }
                            privacyPermissionService.LJJIJIIJI(1, "隐私设置页", "点击取消按钮：不让Ta看二次确认", uid);
                        } else if (TextUtils.equals(c10ws2.LIZIZ, "block_auth")) {
                            PrivacyPermissionService privacyPermissionService2 = PrivacyPermissionService.LIZIZ;
                            if (user2 != null) {
                                uid = user2.getUid();
                            }
                            privacyPermissionService2.LJJIJIIJI(1, "拉黑确认弹窗", "点击取消按钮：不让Ta看二次确认", uid);
                        }
                    }
                    if (onClickListener2 == null) {
                        return;
                    }
                    onClickListener2.onClick(dialogInterface, i);
                }
            };
            String str = String.format(BlockItSeeMeTextExperiment.LIZ().LIZLLL(), C19294910Tw.LIZJ(user, false, true));
            if (c10ws.LIZLLL) {
                String string = context.getResources().getString(R.string.__res_0x7f116d03, AnonymousClass1164.LIZIZ.LJIJI().LIZIZ(user));
                C10X4 c10x4 = new C10X4(context, user);
                c10x4.LIZ = string;
                c10x4.LIZIZ = str;
                String string2 = context.getResources().getString(R.string.__res_0x7f116e32);
                ACListenerS560S0100000_38 aCListenerS560S0100000_38 = new ACListenerS560S0100000_38((C10WN) r4, 18);
                c10x4.LIZJ = string2;
                c10x4.LJI = aCListenerS560S0100000_38;
                String string3 = context.getResources().getString(R.string.__res_0x7f110cca);
                ACListenerS560S0100000_38 aCListenerS560S0100000_382 = new ACListenerS560S0100000_38((C10WN) r4, 19);
                c10x4.LIZLLL = string3;
                c10x4.LJII = aCListenerS560S0100000_382;
                c10x4.LJIIIIZZ = onCancelListener;
                final C10X3 c10x3 = new C10X3(c10x4);
                c10x3.LIZ.setAlpha(0.0f);
                AlertDialog.Builder builder = new AlertDialog.Builder(c10x3.LIZIZ);
                builder.setView(c10x3.LIZ);
                c10x3.LJI.setText(c10x3.LIZJ);
                c10x3.LJII.setText(c10x3.LIZLLL);
                c10x3.LJIIIIZZ.setText(c10x3.LJ);
                c10x3.LJIIIZ.setText(c10x3.LJFF);
                User user2 = c10x3.LJIIJ;
                if (user2 != null && user2.getUid() != null) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(c10x3.LJIIJ.getAvatarLarger()));
                    lightenImageRequestBuilderLoad.into(c10x3.LJIIJJI);
                    lightenImageRequestBuilderLoad.display();
                }
                builder.setOnCancelListener(new DialogInterfaceOnCancelListenerC19295110Ty());
                AlertDialog alertDialogCreate = builder.create();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c10x3.LJIIIIZZ, new ACListenerS50S0200000_38(c10x3, alertDialogCreate, 30));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c10x3.LJIIIZ, new ACListenerS50S0200000_38(c10x3, alertDialogCreate, 31));
                builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.10X5
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        DialogInterface.OnCancelListener onCancelListener2 = c10x3.LJIILJJIL;
                        if (onCancelListener2 != null) {
                            onCancelListener2.onCancel(dialogInterface);
                        }
                    }
                });
                try {
                    View view = c10x3.LIZ;
                    if (view != null) {
                        TimonTransmit.android_view_View_post(view, new ARunnableS13S0110000_4(view, 1));
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(alertDialogCreate);
                    Window window = alertDialogCreate.getWindow();
                    if (window != null) {
                        window.setBackgroundDrawableResource(R.color.SDQuaternary);
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.dimAmount = 0.5f;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 2);
                        attributes.gravity = 1;
                        attributes.width = (int) UIUtils.dip2Px(alertDialogCreate.getContext(), 280.0f);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
                        window.setAttributes(attributes);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.bus10.blo4.blo5", "selayp", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else {
                String string4 = context.getString(R.string.__res_0x7f116d03, AnonymousClass1164.LIZIZ.LJIJI().LIZIZ(user));
                DmtDialog.Builder builder2 = new DmtDialog.Builder(context);
                if (!TextUtils.isEmpty(string4)) {
                    builder2.setTitle(string4);
                }
                if (!TextUtils.isEmpty(str)) {
                    builder2.setMessage(str);
                }
                builder2.setPositiveButton(R.string.__res_0x7f116e32, new ACListenerS560S0100000_38((C10WN) r4, 21));
                builder2.setNegativeButton(R.string.__res_0x7f110cca, new ACListenerS560S0100000_38((C10WN) r4, 20));
                builder2.setOnCancelListener(onCancelListener);
                builder2.create().showDmtDialog();
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", c10ws.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("enter_method", c10ws.LIZJ);
            eventMapBuilderNewBuilder.appendParam("previous_page", c10ws.LIZ);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("exclude_modal_view_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.bussniss.blockseeme.ProfileBlockPeopleDialogManager", "com.ss.android.ugc.aweme.profile.bussniss.blockseeme.ProfileBlockPeopleDialogManager", "mobBlockSeeMeDialogShow", "(Lcom/ss/android/ugc/aweme/profile/blocksee/BlockPeopleRequestPara;)V", "0");
        }
    }

    public static void LIZ(Context context, User user, DialogFragment dialogFragment, C10WS c10ws, Handler handler, DialogInterface.OnClickListener onClickListener, DialogInterface.OnCancelListener onCancelListener) {
        if (context != null && user != null && handler != null) {
            if (!AccountProxyService.userService().isLogin()) {
                AccountProxyService.showLogin(context, c10ws.LIZIZ, "click_block");
                return;
            }
            int userNotShow = user.getUserNotShow();
            if (userNotShow != 1) {
                if (userNotShow == 2) {
                    BlockApi.LIZIZ(handler, new BlockApi.BlockRequestBean(user.getUid(), user.getSecUid(), 1, 0, c10ws.LJ));
                }
            } else {
                LIZIZ(context, user, handler, onClickListener, onCancelListener, c10ws);
            }
            if (dialogFragment != null) {
                dialogFragment.dismissAllowingStateLoss();
            }
        }
    }
}
