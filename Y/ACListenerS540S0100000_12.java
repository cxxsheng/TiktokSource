package Y;

import X.C527750Kg6;
import X.C536610KuO;
import X.C540020Kzt;
import X.InterfaceC1745400vPb;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.classroom_host_impl.platform.ClassroomHostFilePicker;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.timon.permission_keeper.PermissionKeeperBusinessService;
import com.im.platform.PlatformAbility;
import com.ss.android.common.lib.MobClickCombiner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.playlist.edit.MusicPlaylistTextEditActivity;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.FilePreviewActivity;
import com.ss.android.ugc.aweme.im.filescan.FileDownloadAndScanActivity;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.panel.ShootExecutor;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.teen.profile.editprofile.base.TeenProfileEditInputFragment;
import com.ss.android.ugc.aweme.teen.profile.editprofile.crop.TeenProfileCoverPreviewActivity;
import com.ss.android.ugc.aweme.teen.profile.editprofile.item.TeenHeaderDetailActivity;
import com.ss.android.ugc.aweme.teen.profile.editprofile.item.TeenProfileEditNicknameFragment;
import com.ss.android.ugc.aweme.teen.profile.editprofile.item.TeenProfileEditSignatureFragment;
import com.ss.android.ugc.aweme.utils.FactoryPermissionUtils;
import com.ss.android.ugc.aweme.xemoji.record.XmojiFaceRecordPermissionActivity;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class ACListenerS540S0100000_12 implements DialogInterface.OnClickListener {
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
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                onClick$45(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                onClick$46(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS540S0100000_12(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$10(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        ((FileDownloadAndScanActivity) aCListenerS540S0100000_12.l0).finish();
    }

    public static final void onClick$14(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        FactoryPermissionUtils.openSettingActivity((Activity) aCListenerS540S0100000_12.l0);
    }

    public static final void onClick$15(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS540S0100000_12.l0).invoke();
    }

    public static final void onClick$16(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS540S0100000_12.l0).invoke();
    }

    public static final void onClick$17(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS540S0100000_12.l0).invoke();
    }

    public static final void onClick$18(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS540S0100000_12.l0).invoke();
    }

    public static final void onClick$21(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS540S0100000_12.l0).invoke();
    }

    public static final void onClick$22(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS540S0100000_12.l0).invoke();
    }

    public static final void onClick$23(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS540S0100000_12.l0).invoke();
    }

    public static final void onClick$24(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS540S0100000_12.l0).invoke();
    }

    public static final void onClick$25(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        FactoryPermissionUtils.openSettingActivity((Activity) aCListenerS540S0100000_12.l0);
    }

    public static final void onClick$26(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        FactoryPermissionUtils.openSettingActivity((Activity) aCListenerS540S0100000_12.l0);
    }

    public static final void onClick$28(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        FactoryPermissionUtils.openSettingActivity((Context) aCListenerS540S0100000_12.l0);
    }

    public static final void onClick$31(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        ((Activity) aCListenerS540S0100000_12.l0).finish();
    }

    public static final void onClick$33(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        ((TeenProfileEditInputFragment) aCListenerS540S0100000_12.l0).dismiss();
    }

    public static final void onClick$35(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        ((TeenProfileEditNicknameFragment) aCListenerS540S0100000_12.l0).dismiss();
    }

    public static final void onClick$38(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        FactoryPermissionUtils.openSettingActivity((TeenHeaderDetailActivity) aCListenerS540S0100000_12.l0);
    }

    public static final void onClick$39(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        ((XmojiFaceRecordPermissionActivity) aCListenerS540S0100000_12.l0).finish();
    }

    public static final void onClick$41(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS540S0100000_12.l0).invoke();
    }

    public static final void onClick$42(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS540S0100000_12.l0).invoke();
    }

    public static final void onClick$43(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        FactoryPermissionUtils.openSettingActivity((TeenProfileCoverPreviewActivity) aCListenerS540S0100000_12.l0);
    }

    public static final void onClick$44(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        ((Activity) aCListenerS540S0100000_12.l0).finish();
    }

    public static final void onClick$45(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        FactoryPermissionUtils.openSettingActivity((Activity) aCListenerS540S0100000_12.l0);
    }

    public static final void onClick$46(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        FactoryPermissionUtils.openSettingActivity((Activity) aCListenerS540S0100000_12.l0);
    }

    public static final void onClick$0(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((ClassroomHostFilePicker) aCListenerS540S0100000_12.l0).LIZLLL = null;
    }

    public static final void onClick$1(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        ((Runnable) aCListenerS540S0100000_12.l0).run();
        dialogInterface.dismiss();
    }

    public static final void onClick$19(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        C527750Kg6.LIZ = false;
        ((Function0) aCListenerS540S0100000_12.l0).invoke();
    }

    public static final void onClick$2(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        ((Runnable) aCListenerS540S0100000_12.l0).run();
        dialogInterface.dismiss();
    }

    public static final void onClick$20(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        C527750Kg6.LIZ = false;
        ((Function0) aCListenerS540S0100000_12.l0).invoke();
    }

    public static final void onClick$3(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        FactoryPermissionUtils.openSettingActivity(((C536610KuO) aCListenerS540S0100000_12.l0).LIZ);
    }

    public static final void onClick$30(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        FactoryPermissionUtils.openSettingActivity(((ShootExecutor) aCListenerS540S0100000_12.l0).LIZ);
    }

    public static final void onClick$37(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        FragmentActivity activity = ((TeenProfileEditSignatureFragment) aCListenerS540S0100000_12.l0).getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public static final void onClick$4(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        FactoryPermissionUtils.openSettingActivity(((C536610KuO) aCListenerS540S0100000_12.l0).LIZ);
    }

    public static final void onClick$40(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        CreativePermissionManager.LJJ((XmojiFaceRecordPermissionActivity) aCListenerS540S0100000_12.l0, null);
        ((XmojiFaceRecordPermissionActivity) aCListenerS540S0100000_12.l0).finish();
    }

    public static final void onClick$5(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((MusicPlaylistTextEditActivity) aCListenerS540S0100000_12.l0).c4();
    }

    public static final void onClick$6(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((MusicPlaylistTextEditActivity) aCListenerS540S0100000_12.l0).finish();
    }

    public static final void onClick$7(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        FactoryPermissionUtils.openSettingActivity((Activity) aCListenerS540S0100000_12.l0);
        dialogInterface.dismiss();
    }

    public static final void onClick$8(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        FactoryPermissionUtils.openSettingActivity((Activity) aCListenerS540S0100000_12.l0);
        dialogInterface.dismiss();
    }

    public static final void onClick$9(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        ((FilePreviewActivity) aCListenerS540S0100000_12.l0).finish();
        dialogInterface.dismiss();
    }

    public static final void onClick$11(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        InterfaceC1745400vPb account = PlatformAbility.LIZIZ.getAccount();
        Activity activity = (Activity) aCListenerS540S0100000_12.l0;
        Intrinsics.checkNotNull(activity);
        account.LJIIJJI(activity, null, null);
    }

    public static final void onClick$12(final ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ViewUtil$1_onClick_handler");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0Jft
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Function1 function1 = (Function1) this.a.l0;
                if (function1 != null) {
                    function1.invoke(Boolean.TRUE);
                }
            }
        }, 500L);
    }

    public static final void onClick$13(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        AsyncService asyncServiceFrom = AsyncService.from(IExternalService.class);
        asyncServiceFrom.withDialog((Activity) aCListenerS540S0100000_12.l0);
        asyncServiceFrom.execute(new AObjectS187S0200000_12(aCListenerS540S0100000_12, (Activity) aCListenerS540S0100000_12.l0, 4));
    }

    public static final void onClick$32(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        if (((TeenProfileEditInputFragment) aCListenerS540S0100000_12.l0).localCheckInput()) {
            ((TeenProfileEditInputFragment) aCListenerS540S0100000_12.l0).returnProfileInfo();
            ((TeenProfileEditInputFragment) aCListenerS540S0100000_12.l0).dismiss();
        } else {
            dialogInterface.dismiss();
        }
    }

    public static final void onClick$34(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        if (((TeenProfileEditNicknameFragment) aCListenerS540S0100000_12.l0).localCheckInput()) {
            ((TeenProfileEditNicknameFragment) aCListenerS540S0100000_12.l0).returnProfileInfo();
        } else {
            dialogInterface.dismiss();
        }
    }

    public static final void onClick$36(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        if (((TeenProfileEditSignatureFragment) aCListenerS540S0100000_12.l0).localCheckInput()) {
            ((TeenProfileEditSignatureFragment) aCListenerS540S0100000_12.l0).returnProfileInfo();
        } else {
            dialogInterface.dismiss();
        }
    }

    public static final void onClick$27(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("package:");
        sb.append(((Activity) aCListenerS540S0100000_12.l0).getPackageName());
        Uri uri = Uri.parse(StringBuilderCache.release(sb));
        Intent intentLIZIZ = PermissionKeeperBusinessService.LIZ().LIZIZ();
        if (intentLIZIZ == null) {
            intentLIZIZ = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", uri);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult((Activity) aCListenerS540S0100000_12.l0, intentLIZIZ, 1911);
        dialogInterface.dismiss();
    }

    public static final void onClick$29(ACListenerS540S0100000_12 aCListenerS540S0100000_12, DialogInterface dialogInterface, int i) {
        if (TextUtils.isEmpty(((C540020Kzt) aCListenerS540S0100000_12.l0).LJFF)) {
            DmtToast.makeNegativeToast(((C540020Kzt) aCListenerS540S0100000_12.l0).LIZJ, R.string.__res_0x7f1177ce).show();
        } else if (i != 0) {
            MobClickCombiner.onEvent(((C540020Kzt) aCListenerS540S0100000_12.l0).LIZJ, "live_image_popup", "cancel");
        } else {
            ((C540020Kzt) aCListenerS540S0100000_12.l0).LJIIJ(1);
        }
    }
}
