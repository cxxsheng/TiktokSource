package Y;

import X.AnonymousClass0562;
import X.C04YG;
import X.C05GL;
import X.C1148870ftS;
import X.C1162004Zr;
import X.C13462058n;
import X.C1394205Qz;
import X.C1745020vOz;
import X.C1840280xsd;
import X.C1842980xwz;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C639220OvV;
import X.C800460VLl;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702306eo;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.text.Editable;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.BroadcastCastManager;
import com.bytedance.android.live.broadcast.cast.view.CastFloatDialog;
import com.bytedance.android.live.broadcast.dialog.FansClubSettingDetailDialog;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.ui.ec.widget.dialog.ECAlertDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.accountmanager.ThirdAccountInfoActivity;
import com.ss.android.ugc.aweme.compliance.protection.teenintropage.guide.ageselect.TeenNewUserPasswordV3Fragment;
import com.ss.android.ugc.aweme.compliance.protection.widgets.TeenRoundRectEditText;
import com.ss.android.ugc.aweme.environment.DialogWarningTipsActivity;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.face2face.bottomdialog.Face2FaceSettingDialogFragment;
import com.ss.android.ugc.aweme.im.group.impl.business.create.publc.PublicGroupCreateRulesDialog;
import com.ss.android.ugc.aweme.im.sdk.group.GroupDangerMemberFragment;
import com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.AddKeyWordReplyActivity;
import com.ss.android.ugc.aweme.im.sdk.view.ImDiskCleanActivity;
import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.ui.CloudAlbumSettingsDialog;
import com.ss.android.ugc.aweme.memories.ui.guide.PastMemoryGuideFragment;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditEnterpriseVerifyInfoActivity;
import com.ss.android.ugc.aweme.sandbox.dialog.UnbindRemindDialog;
import com.ss.android.ugc.aweme.shortvideo.payment.PaymentInfoSettingActivity;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishFragment;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public class ACListenerS531S0100000_2 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
            case 5:
                onClick$5(this, dialogInterface, i);
                break;
            case 6:
                onClick$6(this, dialogInterface, i);
                break;
            case 7:
                onClick$7(this, dialogInterface, i);
                break;
            case 8:
                onClick$8(this, dialogInterface, i);
                break;
            case 9:
                onClick$9(this, dialogInterface, i);
                break;
            case 10:
                onClick$10(this, dialogInterface, i);
                break;
            case 11:
                onClick$11(this, dialogInterface, i);
                break;
            case 12:
                onClick$12(this, dialogInterface, i);
                break;
            case 13:
                onClick$13(this, dialogInterface, i);
                break;
            case 14:
                onClick$14(this, dialogInterface, i);
                break;
            case 15:
                onClick$15(this, dialogInterface, i);
                break;
            case 16:
                onClick$16(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onClick$17(this, dialogInterface, i);
                break;
            case 18:
                onClick$18(this, dialogInterface, i);
                break;
            case 19:
                onClick$19(this, dialogInterface, i);
                break;
            case 20:
                onClick$20(this, dialogInterface, i);
                break;
            case 21:
                onClick$21(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onClick$22(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onClick$23(this, dialogInterface, i);
                break;
            case 24:
                onClick$24(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onClick$25(this, dialogInterface, i);
                break;
            case 26:
                onClick$26(this, dialogInterface, i);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onClick$27(this, dialogInterface, i);
                break;
            case 28:
                onClick$28(this, dialogInterface, i);
                break;
            case 29:
                onClick$29(this, dialogInterface, i);
                break;
            case 30:
                onClick$30(this, dialogInterface, i);
                break;
            case 31:
                onClick$31(this, dialogInterface, i);
                break;
            case 32:
                onClick$32(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onClick$33(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onClick$34(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                onClick$35(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                onClick$36(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                onClick$37(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                onClick$38(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                onClick$39(this, dialogInterface, i);
                break;
            case 40:
                onClick$40(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                onClick$41(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                onClick$42(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                onClick$43(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                onClick$44(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS531S0100000_2(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$21(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS531S0100000_2.l0).invoke();
    }

    public static final void onClick$26(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        ((ImDiskCleanActivity) aCListenerS531S0100000_2.l0).finish();
    }

    public static final void onClick$27(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS531S0100000_2.l0).invoke();
    }

    public static final void onClick$31(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        ((ProfileEditEnterpriseVerifyInfoActivity) aCListenerS531S0100000_2.l0).a4();
    }

    public static final void onClick$32(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        super/*androidx.activity.ComponentActivity*/.onBackPressed();
    }

    public static final void onClick$34(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS531S0100000_2.l0).invoke();
    }

    public static final void onClick$42(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        ((ECAlertDialog) aCListenerS531S0100000_2.l0).cancel();
    }

    public static final void onClick$1(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((FansClubSettingDetailDialog) aCListenerS531S0100000_2.l0).sendDialogClickEvent(false);
    }

    public static final void onClick$10(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        Function2 function2 = (Function2) aCListenerS531S0100000_2.l0;
        Intrinsics.checkNotNull(dialogInterface);
        function2.invoke(dialogInterface, Integer.valueOf(i));
    }

    public static final void onClick$11(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        Function2 function2 = (Function2) aCListenerS531S0100000_2.l0;
        Intrinsics.checkNotNull(dialogInterface);
        function2.invoke(dialogInterface, Integer.valueOf(i));
    }

    public static final void onClick$12(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        Function2 function2 = (Function2) aCListenerS531S0100000_2.l0;
        Intrinsics.checkNotNull(dialogInterface);
        function2.invoke(dialogInterface, Integer.valueOf(i));
    }

    public static final void onClick$15(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        C800460VLl.LIZIZ().LIZIZ((ThirdAccountInfoActivity) aCListenerS531S0100000_2.l0, "show_no_un_bind", null, null);
    }

    public static final void onClick$18(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        ((DialogWarningTipsActivity) aCListenerS531S0100000_2.l0).getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
    }

    public static final void onClick$20(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        C13462058n c13462058n;
        View.OnClickListener onClickListener;
        if (i == 0 && (onClickListener = (c13462058n = (C13462058n) aCListenerS531S0100000_2.l0).a) != null) {
            onClickListener.onClick(c13462058n.itemView);
        }
    }

    public static final void onClick$23(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        ((GroupDangerMemberFragment) aCListenerS531S0100000_2.l0).hW(true);
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
    }

    public static final void onClick$28(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        ((CloudAlbumSettingsDialog) aCListenerS531S0100000_2.l0).callback.onClose();
    }

    public static final void onClick$29(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        ((CloudAlbumSettingsDialog) aCListenerS531S0100000_2.l0).callback.onCancel();
    }

    public static final void onClick$35(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        CreativePermissionManager.LJJ((PaymentInfoSettingActivity) aCListenerS531S0100000_2.l0, null);
    }

    public static final void onClick$41(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        ((NewInfiniSubtitleScene) aCListenerS531S0100000_2.l0).getUiActions().LIZ.invoke();
    }

    public static final void onClick$8(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        ((AnonymousClass0562) aCListenerS531S0100000_2.l0).onSuccess(null);
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
    }

    public static final void onClick$9(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        ((AnonymousClass0562) aCListenerS531S0100000_2.l0).LIZ(null);
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
    }

    public static final void onClick$13(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        DmtDialog dmtDialog = (DmtDialog) aCListenerS531S0100000_2.l0;
        if (!dmtDialog.isPositiveIntercept) {
            dmtDialog.dismissWithTryCatch(dialogInterface);
        }
        DialogInterface.OnClickListener onClickListener = ((DmtDialog) aCListenerS531S0100000_2.l0).mPositiveListener;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, i);
        }
    }

    public static final void onClick$14(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        DmtDialog dmtDialog = (DmtDialog) aCListenerS531S0100000_2.l0;
        if (!dmtDialog.isNegativeIntercept) {
            dmtDialog.dismissWithTryCatch(dialogInterface);
        }
        DialogInterface.OnClickListener onClickListener = ((DmtDialog) aCListenerS531S0100000_2.l0).mNegativeListener;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, i);
        }
    }

    public static final void onClick$22(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        C05GL c05gl = PublicGroupCreateRulesDialog.Companion;
        Context context = (Context) aCListenerS531S0100000_2.l0;
        c05gl.getClass();
        C05GL.LIZ(context);
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
    }

    public static final void onClick$30(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        Function1<PastMemoryGuideFragment, Unit> onGranted = ((PastMemoryGuideFragment) aCListenerS531S0100000_2.l0).getOnGranted();
        if (onGranted != null) {
            onGranted.invoke((PastMemoryGuideFragment) aCListenerS531S0100000_2.l0);
        }
    }

    public static final void onClick$33(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        ((DuxAlertDialog) ((UnbindRemindDialog) aCListenerS531S0100000_2.l0).LIZIZ.getValue()).dismiss();
        ALog.i("UnbindRemindDialog", "click reject");
    }

    public static final void onClick$36(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        CheckBox checkBox = ((ImagesPublishFragment) aCListenerS531S0100000_2.l0).D;
        if (checkBox != null) {
            checkBox.setChecked(false);
        }
        dialog.dismiss();
    }

    public static final void onClick$37(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        CheckBox checkBox = ((ImagesPublishFragment) aCListenerS531S0100000_2.l0).D;
        if (checkBox != null) {
            checkBox.setChecked(true);
        }
        dialog.dismiss();
    }

    public static final void onClick$38(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        Function0 function0 = (Function0) aCListenerS531S0100000_2.l0;
        if (function0 != null) {
            function0.invoke();
        }
        try {
            dialogInterface.dismiss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.vid175.ui.VideoSyncPanelView$showTipsDialog$1$2", "ocl", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static final void onClick$39(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        ((NewInfiniSubtitleScene) aCListenerS531S0100000_2.l0).getUiActions().LIZJ.invoke(((NewInfiniSubtitleScene) aCListenerS531S0100000_2.l0).z);
        ((NewInfiniSubtitleScene) aCListenerS531S0100000_2.l0).x2 = true;
    }

    public static final void onClick$7(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_face_recognition_cancel_click", (Map) aCListenerS531S0100000_2.l0, new Object[0]);
    }

    public static final void onClick$16(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        TextView textView;
        TeenRoundRectEditText teenRoundRectEditText = ((TeenNewUserPasswordV3Fragment) aCListenerS531S0100000_2.l0).d;
        if (teenRoundRectEditText != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(teenRoundRectEditText, R.id.s4p)) != null) {
            textView.setText((CharSequence) null);
        }
        dialogInterface.dismiss();
        final TeenNewUserPasswordV3Fragment teenNewUserPasswordV3Fragment = (TeenNewUserPasswordV3Fragment) aCListenerS531S0100000_2.l0;
        TeenRoundRectEditText teenRoundRectEditText2 = teenNewUserPasswordV3Fragment.d;
        if (teenRoundRectEditText2 != null) {
            TimonTransmit.android_view_View_postDelayed(teenRoundRectEditText2, new Runnable() { // from class: X.05ec
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View editText;
                    TeenRoundRectEditText teenRoundRectEditText3 = teenNewUserPasswordV3Fragment.d;
                    if (teenRoundRectEditText3 != null && (editText = teenRoundRectEditText3.getEditText()) != null) {
                        editText.requestFocus();
                        TimonTransmit.android_view_View_postDelayed(editText, new RunnableC1446105ea(editText), 200L);
                    }
                }
            }, 200L);
        }
    }

    public static final void onClick$17(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        DialogWarningTipsActivity dialogWarningTipsActivity = (DialogWarningTipsActivity) aCListenerS531S0100000_2.l0;
        int i2 = dialogWarningTipsActivity.a;
        if (i2 == 1) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
        } else {
            if (i2 != 2) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(dialogWarningTipsActivity, new Intent("android.intent.action.VIEW", Uri.parse("https://d.douyin.com/fdYH/")));
            ((DialogWarningTipsActivity) aCListenerS531S0100000_2.l0).getClass();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
        }
    }

    public static final void onClick$19(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        if (((Face2FaceSettingDialogFragment) ((ACListenerS40S0100000_2) aCListenerS531S0100000_2.l0).l0).mActivity != null) {
            new Face2FaceSettingDialogFragment().show(((Face2FaceSettingDialogFragment) ((ACListenerS40S0100000_2) aCListenerS531S0100000_2.l0).l0).mActivity.getSupportFragmentManager(), "Face2FaceSettingDialogFragment");
        }
    }

    public static final void onClick$2(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        Object objCreateFailure;
        try {
            ((Function0) aCListenerS531S0100000_2.l0).invoke();
            if (dialogInterface == null) {
                objCreateFailure = null;
            } else {
                dialogInterface.dismiss();
                objCreateFailure = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.liveexternalcast.LiveExternalCameraService$showThreeBtnDialog$1", "ocl", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            ALogger.i("LiveProDualDeviceService", "");
        }
    }

    public static final void onClick$25(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        int i2;
        Editable text;
        EditText editText = ((C1842980xwz) aCListenerS531S0100000_2.l0).s;
        if (editText != null && (text = editText.getText()) != null && text.length() != 0) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        C1840280xsd.LIZIZ("cancel", String.valueOf(i2 ^ 1));
        dialogInterface.dismiss();
    }

    public static final void onClick$3(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        Object objCreateFailure;
        try {
            ((Function0) aCListenerS531S0100000_2.l0).invoke();
            if (dialogInterface == null) {
                objCreateFailure = null;
            } else {
                dialogInterface.dismiss();
                objCreateFailure = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.liveexternalcast.LiveExternalCameraService$showThreeBtnDialog$2", "ocl", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            ALogger.i("LiveProDualDeviceService", "");
        }
    }

    public static final void onClick$4(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        Object objCreateFailure;
        try {
            ((Function0) aCListenerS531S0100000_2.l0).invoke();
            if (dialogInterface == null) {
                objCreateFailure = null;
            } else {
                dialogInterface.dismiss();
                objCreateFailure = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.liveexternalcast.LiveExternalCameraService$showThreeBtnDialog$3", "ocl", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            ALogger.i("LiveProDualDeviceService", "");
        }
    }

    public static final void onClick$40(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        ((NewInfiniSubtitleScene) aCListenerS531S0100000_2.l0).getUiActions().LJJIJIIJIL.invoke();
        ((NewInfiniSubtitleScene) aCListenerS531S0100000_2.l0).getUiActions().LJJLIIIIJ.invoke(Boolean.TRUE, "delete");
    }

    public static final void onClick$44(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        HashMap map = new HashMap();
        map.put("anchor_id", ((C1148870ftS) aCListenerS531S0100000_2.l0).LIZ.getOwnerUserIdString());
        map.put("room_id", ((C1148870ftS) aCListenerS531S0100000_2.l0).LIZ.getIdStr());
        map.put("action_type", "cancel");
        C2359291HGy.LIZLLL().sendLog("livesdk_screencap_guide_panel_click", map, new Object[0]);
    }

    public static final void onClick$5(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        Object objCreateFailure;
        try {
            ((Function0) aCListenerS531S0100000_2.l0).invoke();
            if (dialogInterface == null) {
                objCreateFailure = null;
            } else {
                dialogInterface.dismiss();
                objCreateFailure = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.liveprocast.se.LiveDualDeviceService$showDialog$1", "ocl", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            ALogger.i("LiveProDualDeviceService", "");
        }
    }

    public static final void onClick$6(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        Object objCreateFailure;
        try {
            ((Function0) aCListenerS531S0100000_2.l0).invoke();
            if (dialogInterface == null) {
                objCreateFailure = null;
            } else {
                dialogInterface.dismiss();
                objCreateFailure = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.liveprocast.se.LiveDualDeviceService$showDialog$2", "ocl", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            ALogger.i("LiveProDualDeviceService", "");
        }
    }

    public static final void onClick$24(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        String string;
        boolean z;
        boolean z2;
        String string2;
        Editable text = ((AddKeyWordReplyActivity) aCListenerS531S0100000_2.l0).X3().getText();
        if (text == null || (string2 = text.toString()) == null || (string = StringsKt__StringsKt.trim((CharSequence) string2).toString()) == null) {
            string = "";
        }
        if (string.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        List<String> value = ((AddKeyWordReplyActivity) aCListenerS531S0100000_2.l0).Y3().a.getValue();
        if (value != null && !value.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z) {
            if (z2) {
                ((AddKeyWordReplyActivity) aCListenerS531S0100000_2.l0).Z3(true);
                return;
            }
        } else if (!z2) {
            ((AddKeyWordReplyActivity) aCListenerS531S0100000_2.l0).Z3(false);
            return;
        }
        if (z && !z2) {
            C1745020vOz.LJII((AddKeyWordReplyActivity) aCListenerS531S0100000_2.l0, R.string.__res_0x7f1148b6, 0, 12);
        } else {
            C1745020vOz.LJII((AddKeyWordReplyActivity) aCListenerS531S0100000_2.l0, R.string.__res_0x7f1148b7, 0, 12);
        }
    }

    public static final void onClick$43(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        Activity activity = ((C1148870ftS) aCListenerS531S0100000_2.l0).LIZIZ;
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                Intent intent = new Intent();
                intent.setAction("android.settings.ALL_APPS_NOTIFICATION_SETTINGS");
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.sec.sec13", "jutapp9not2set", "java/lang/Exception", ProfileManager.VERSION);
                C1148870ftS.LIZ(activity);
            }
        } else {
            C1148870ftS.LIZ(activity);
        }
        dialogInterface.dismiss();
        HashMap map = new HashMap();
        map.put("anchor_id", ((C1148870ftS) aCListenerS531S0100000_2.l0).LIZ.getOwnerUserIdString());
        map.put("room_id", ((C1148870ftS) aCListenerS531S0100000_2.l0).LIZ.getIdStr());
        map.put("action_type", "setup");
        C2359291HGy.LIZLLL().sendLog("livesdk_screencap_guide_panel_click", map, new Object[0]);
    }

    public static final void onClick$0(ACListenerS531S0100000_2 aCListenerS531S0100000_2, DialogInterface dialogInterface, int i) {
        Room value;
        String idString;
        String idStr;
        String str;
        int i2;
        InterfaceC1702306eo<LiveMode> interfaceC1702306eoYl1;
        User owner;
        InterfaceC1162204Zt<Room> room;
        dialogInterface.dismiss();
        Set<Long> set = BroadcastCastManager.i;
        C1394205Qz.LIZ().LJI();
        C04YG c04yg = RoomContext.R9;
        LiveMode value2 = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[6];
        if (value != null && (owner = value.getOwner()) != null) {
            idString = owner.getIdString();
        } else {
            idString = null;
        }
        pairArr[0] = TuplesKt.to("anchor_id", String.valueOf(idString));
        if (value != null) {
            idStr = value.getIdStr();
        } else {
            idStr = null;
        }
        pairArr[1] = TuplesKt.to("room_id", String.valueOf(idStr));
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (interfaceC1702306eoYl1 = roomContextLIZLLL2.Yl1()) != null) {
            value2 = interfaceC1702306eoYl1.getValue();
        }
        pairArr[2] = TuplesKt.to("live_type", C1162004Zr.LIZ(value2));
        if (currentScene == 0) {
            str = "single";
        } else {
            str = "multi";
        }
        pairArr[3] = TuplesKt.to("cast_scene", str);
        pairArr[4] = TuplesKt.to("close_from", "end_icon");
        C639220OvV c639220OvV = ((CastFloatDialog) aCListenerS531S0100000_2.l0).castOptions;
        if (c639220OvV != null) {
            i2 = c639220OvV.LIZ;
        } else {
            i2 = 0;
        }
        pairArr[5] = TuplesKt.to("cast_biz_value", C1162004Zr.LIZIZ(i2));
        iLiveLoggerLIZLLL.sendLog("livesdk_anchor_screenprojection_end_popup_click", MapsKt__MapsKt.mapOf(pairArr), C274780Aj3.class);
    }
}
