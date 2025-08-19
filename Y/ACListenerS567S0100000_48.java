package Y;

import X.C0G0T;
import X.C0GKK;
import X.C1D8Q;
import X.C1DB3;
import X.C2255381D9h;
import X.C2255821DAz;
import X.C2255861DBd;
import X.C2255871DBe;
import X.InterfaceC2255831DBa;
import X.InterfaceC2255891DBg;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.enterprise.certification.UploadBusinessLicenseActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hubble.api.service.DefaultHubbleSearchServiceImpl;
import com.ss.android.ugc.aweme.openplatform.auth.AuthUIHelper;
import com.ss.android.ugc.aweme.privacy.PublishPermissionDialog;
import com.ss.android.ugc.aweme.privacy.partsee.PartSeeManager;
import com.ss.android.ugc.aweme.privacy.view.NewPermissionSettingItem;
import com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity;
import com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity;
import com.ss.android.ugc.aweme.share.improve.ui.BottomSheetDeleteDialog;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS97S1000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public class ACListenerS567S0100000_48 implements DialogInterface.OnClickListener {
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
        }
    }

    public ACListenerS567S0100000_48(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$14(ACListenerS567S0100000_48 aCListenerS567S0100000_48, DialogInterface dialogInterface, int i) {
        ((DouYinSettingNewVersionActivity) aCListenerS567S0100000_48.l0).V4();
    }

    public static final void onClick$0(ACListenerS567S0100000_48 aCListenerS567S0100000_48, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((UploadBusinessLicenseActivity) aCListenerS567S0100000_48.l0).c4("cancel");
    }

    public static final void onClick$10(ACListenerS567S0100000_48 aCListenerS567S0100000_48, DialogInterface dialogInterface, int i) {
        InterfaceC2255831DBa interfaceC2255831DBa = ((C2255821DAz) aCListenerS567S0100000_48.l0).LIZJ;
        if (interfaceC2255831DBa != null) {
            interfaceC2255831DBa.LIZJ();
        }
        dialogInterface.dismiss();
    }

    public static final void onClick$11(ACListenerS567S0100000_48 aCListenerS567S0100000_48, DialogInterface dialogInterface, int i) {
        DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) aCListenerS567S0100000_48.l0;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, i);
        }
    }

    public static final void onClick$12(ACListenerS567S0100000_48 aCListenerS567S0100000_48, DialogInterface dialogInterface, int i) {
        DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) aCListenerS567S0100000_48.l0;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, i);
        }
    }

    public static final void onClick$16(ACListenerS567S0100000_48 aCListenerS567S0100000_48, DialogInterface dialogInterface, int i) {
        BottomSheetDeleteDialog.showChargeAwemeConfirmDialog$mob((Aweme) aCListenerS567S0100000_48.l0, "paidvideo_delete_popclick", "cancel");
    }

    public static final void onClick$17(ACListenerS567S0100000_48 aCListenerS567S0100000_48, DialogInterface dialogInterface, int i) {
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) aCListenerS567S0100000_48.l0;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, i);
        }
    }

    public static final void onClick$18(ACListenerS567S0100000_48 aCListenerS567S0100000_48, DialogInterface dialogInterface, int i) {
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) aCListenerS567S0100000_48.l0;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, i);
        }
    }

    public static final void onClick$19(ACListenerS567S0100000_48 aCListenerS567S0100000_48, DialogInterface dialogInterface, int i) {
        DialogInterface.OnClickListener onClickListener = ((C0GKK) aCListenerS567S0100000_48.l0).LIZ.LJIIJ;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, i);
        }
    }

    public static final void onClick$4(ACListenerS567S0100000_48 aCListenerS567S0100000_48, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((PublishPermissionDialog) aCListenerS567S0100000_48.l0).mobUpdateDialog("rejct");
    }

    public static final void onClick$7(ACListenerS567S0100000_48 aCListenerS567S0100000_48, DialogInterface dialogInterface, int i) {
        PartSeeManager partSeeManager = PartSeeManager.LIZ;
        C1D8Q c1d8q = (C1D8Q) aCListenerS567S0100000_48.l0;
        partSeeManager.getClass();
        PartSeeManager.LIZ(c1d8q);
    }

    public static final void onClick$1(ACListenerS567S0100000_48 aCListenerS567S0100000_48, DialogInterface dialogInterface, int i) {
        UploadBusinessLicenseActivity uploadBusinessLicenseActivity = (UploadBusinessLicenseActivity) aCListenerS567S0100000_48.l0;
        uploadBusinessLicenseActivity.getClass();
        uploadBusinessLicenseActivity.setResult(0, new Intent());
        uploadBusinessLicenseActivity.finish();
        ((UploadBusinessLicenseActivity) aCListenerS567S0100000_48.l0).c4("dropout");
    }

    public static final void onClick$13(ACListenerS567S0100000_48 aCListenerS567S0100000_48, DialogInterface dialogInterface, int i) {
        DefaultHubbleSearchServiceImpl.LJIIL().LJIIIZ();
        ((SettingCommonProtocolActivity) aCListenerS567S0100000_48.l0).T.setChecked(false);
    }

    public static final void onClick$15(ACListenerS567S0100000_48 aCListenerS567S0100000_48, DialogInterface dialogInterface, int i) {
        DouYinSettingNewVersionActivity douYinSettingNewVersionActivity = (DouYinSettingNewVersionActivity) aCListenerS567S0100000_48.l0;
        douYinSettingNewVersionActivity.getClass();
        if (i == 0) {
            Task.callInBackground(new ACallableS434S0100000_48(douYinSettingNewVersionActivity, 16)).continueWith(new AContinuationS692S0100000_48(douYinSettingNewVersionActivity, 7), Task.UI_THREAD_EXECUTOR);
        }
    }

    public static final void onClick$5(ACListenerS567S0100000_48 aCListenerS567S0100000_48, DialogInterface dialogInterface, int i) {
        ((PublishPermissionDialog) aCListenerS567S0100000_48.l0).openCloseFriendsInviteDialog();
        ((PublishPermissionDialog) aCListenerS567S0100000_48.l0).mobUpdateDialog("confirm");
    }

    public static final void onClick$6(ACListenerS567S0100000_48 aCListenerS567S0100000_48, DialogInterface dialogInterface, int i) {
        try {
            dialogInterface.dismiss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pri.partsee.PartSeeManager$showFirstChangeToPartSeeDialog$dialog$2", "ocl", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        PartSeeManager partSeeManager = PartSeeManager.LIZ;
        C1D8Q c1d8q = (C1D8Q) aCListenerS567S0100000_48.l0;
        partSeeManager.getClass();
        PartSeeManager.LIZ(c1d8q);
    }

    public static final void onClick$8(ACListenerS567S0100000_48 aCListenerS567S0100000_48, DialogInterface dialogInterface, int i) {
        try {
            dialogInterface.dismiss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pri.partsee.PartSeeManager$showSecretDialog$dialog$2", "ocl", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        PartSeeManager partSeeManager = PartSeeManager.LIZ;
        C1D8Q c1d8q = (C1D8Q) aCListenerS567S0100000_48.l0;
        partSeeManager.getClass();
        PartSeeManager.LIZ(c1d8q);
    }

    public static final void onClick$2(ACListenerS567S0100000_48 aCListenerS567S0100000_48, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((AuthUIHelper) aCListenerS567S0100000_48.l0).LIZ.yl1("aweme_auth_risk_push_click", new ALambdaS97S1000000_48("refuse", 1), true);
        ((AuthUIHelper) aCListenerS567S0100000_48.l0).LIZ.Al1();
    }

    public static final void onClick$3(ACListenerS567S0100000_48 aCListenerS567S0100000_48, DialogInterface dialogInterface, int i) {
        C2255861DBd c2255861DBd;
        C2255871DBe c2255871DBe;
        InterfaceC2255891DBg interfaceC2255891DBg;
        View targetView;
        if (((PublishPermissionDialog) aCListenerS567S0100000_48.l0).isUseMateIsolatePanel()) {
            C1DB3 c1db3 = ((PublishPermissionDialog) aCListenerS567S0100000_48.l0).matePanel;
            if (c1db3 != null && (c2255861DBd = c1db3.LIZ) != null && (c2255871DBe = (C2255871DBe) ((LinkedHashMap) c2255861DBd.b).get("close_friend")) != null && (interfaceC2255891DBg = c2255871DBe.LIZIZ) != null && (targetView = interfaceC2255891DBg.getTargetView()) != null) {
                targetView.performClick();
            }
        } else {
            NewPermissionSettingItem permissionItemCloseFriends = ((PublishPermissionDialog) aCListenerS567S0100000_48.l0).getPermissionItemCloseFriends();
            if (permissionItemCloseFriends != null) {
                permissionItemCloseFriends.performClick();
            }
        }
        dialogInterface.dismiss();
    }

    public static final void onClick$9(ACListenerS567S0100000_48 aCListenerS567S0100000_48, DialogInterface dialogInterface, int i) {
        try {
            dialogInterface.dismiss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pri.partsee.PartSeeManager$showSetPublicDialog$dialog$2", "ocl", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C1D8Q c1d8q = (C1D8Q) aCListenerS567S0100000_48.l0;
        Aweme aweme = c1d8q.LIZ;
        if (aweme != null) {
            final Function0<Unit> function0 = c1d8q.LIZJ;
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            if (!NetworkUtils.isNetworkAvailable(appContextManager.getApplicationContext())) {
                DmtToast.makeNeutralToast(appContextManager.getApplicationContext(), "网络不佳").show();
                return;
            }
            final Context applicationContext = appContextManager.getApplicationContext();
            C2255381D9h c2255381D9h = new C2255381D9h(applicationContext) { // from class: X.1D8N
                @Override // X.C2255381D9h, X.C2244551CmQ, X.InterfaceC410620Fwf
                public final void onSuccess() {
                    super.onSuccess();
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                    AppContextManager appContextManager2 = AppContextManager.INSTANCE;
                    DmtToast.makeNegativeToast(appContextManager2.getApplicationContext(), appContextManager2.getApplicationContext().getString(R.string.__res_0x7f118d46)).show();
                }

                @Override // X.C2255381D9h, X.C2244551CmQ, X.InterfaceC410620Fwf
                public final void onFailed(Exception e2) throws Resources.NotFoundException {
                    Intrinsics.checkNotNullParameter(e2, "e");
                    super.onFailed(e2);
                    Throwable thLIZIZ = C819590Vyk.LIZIZ(e2);
                    if (thLIZIZ instanceof ApiServerException) {
                        ApiServerException apiServerException = (ApiServerException) thLIZIZ;
                        if (apiServerException.getErrorCode() == 2752) {
                            C819590Vyk.LJI(AppContextManager.INSTANCE.getApplicationContext(), (Exception) thLIZIZ, R.string.__res_0x7f1156b1);
                        }
                        if (!TextUtils.isEmpty(apiServerException.getErrorMsg())) {
                            DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), apiServerException.getErrorMsg()).show();
                        } else {
                            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), "当前网络不佳，请稍后重试").show();
                        }
                    }
                }
            };
            c2255381D9h.h = true;
            c2255381D9h.bindModel(new C0G0T());
            c2255381D9h.LJJJJL(0, aweme);
            c2255381D9h.sendRequest(aweme.getAid(), 1, null, 0, null, Boolean.FALSE);
        }
    }
}
