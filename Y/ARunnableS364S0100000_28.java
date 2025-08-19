package Y;

import X.AbstractC1330750kco;
import X.C1315530kEG;
import X.C1326670kWE;
import X.C1326680kWF;
import X.C1326690kWG;
import X.C1326740kWL;
import X.C1326750kWM;
import X.C1326760kWN;
import X.C1327820kY5;
import X.C1327910kYE;
import X.C1345970l1M;
import X.C1347880l4R;
import X.C1348890l64;
import X.C1348950l6A;
import X.C1349060l6L;
import X.C1349080l6N;
import X.C2026907q4;
import X.C707770Rim;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.backflow.invitefriends.InviteFriendResponseDialog;
import com.ss.android.ugc.aweme.backflow.invitefriends.SmsInviteFriendDialog;
import com.ss.android.ugc.aweme.challenge.ui.dialog.NationalTaskDialog;
import com.ss.android.ugc.aweme.commercialize.PoiCouponRedeemActivity;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.detail.ui.DetailFragment;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.follow_shoot.AbstractDetailHalfFragment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.ui.SchoolShowRangeDialog;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeImpl;
import com.ss.android.ugc.aweme.qrcode.view.ScanQRCodeActivityV2;
import com.ss.android.ugc.aweme.shortvideo.view.AwemeProgressDialog;
import com.ss.android.ugc.aweme.story.metrics.base.BaseMetricsEvent;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.DiggAnimationView;
import com.ss.android.ugc.aweme.tools.external.parse.PublishVideoJumpActivity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class ARunnableS364S0100000_28 implements Runnable {
    public final int $t;
    public Object l0;

    public static final void run$15(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        ((AbstractDetailHalfFragment) aRunnableS364S0100000_28.l0).lambda$startAnimator$0();
    }

    public static final void run$2(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        ((InviteFriendResponseDialog) aRunnableS364S0100000_28.l0).dismissWrap();
    }

    public static final void run$21(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        ((AwemeProgressDialog) aRunnableS364S0100000_28.l0).lambda$dismiss$0();
    }

    public static final void run$22(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        ((BaseMetricsEvent) aRunnableS364S0100000_28.l0).lambda$post$0();
    }

    public static final void run$23(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        Worker.postWorker((Runnable) aRunnableS364S0100000_28.l0);
    }

    public static final void run$3(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        ((InviteFriendResponseDialog) aRunnableS364S0100000_28.l0).lambda$onConfirmButtonClick$0();
    }

    public static final void run$4(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        ((SmsInviteFriendDialog) aRunnableS364S0100000_28.l0).lambda$onConfirmButtonClick$0();
    }

    public static final void run$6(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        C1315530kEG c1315530kEG = (C1315530kEG) aRunnableS364S0100000_28.l0;
        super/*X.0kCm*/.zV(c1315530kEG.c);
    }

    public static final void run$7(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        ((AbstractC1330750kco) aRunnableS364S0100000_28.l0).lambda$startAnimator$0();
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
            case 12:
                run$12(this);
                break;
            case 13:
                run$13(this);
                break;
            case 14:
                run$14(this);
                break;
            case 15:
                run$15(this);
                break;
            case 16:
                run$16(this);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                run$17(this);
                break;
            case 18:
                run$18(this);
                break;
            case 19:
                run$19(this);
                break;
            case 20:
                run$20(this);
                break;
            case 21:
                run$21(this);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                run$22(this);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                run$23(this);
                break;
            case 24:
                run$24(this);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                run$25(this);
                break;
            case 26:
                run$26(this);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                run$27(this);
                break;
            case 28:
                run$28(this);
                break;
            case 29:
                run$29(this);
                break;
            case 30:
                run$30(this);
                break;
            case 31:
                run$31(this);
                break;
            case 32:
                run$32(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                run$33(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                run$34(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                run$35(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                run$36(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                run$37(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                run$38(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                run$39(this);
                break;
            case 40:
                run$40(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                run$41(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                run$42(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$12(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        ((DetailActivity) aRunnableS364S0100000_28.l0).V4();
    }

    public static final void run$25(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        ((PublishVideoJumpActivity) aRunnableS364S0100000_28.l0).Z3();
    }

    public static final void run$26(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        ((PublishVideoJumpActivity) aRunnableS364S0100000_28.l0).finish();
    }

    public static final void run$13(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        ((DetailActivity) aRunnableS364S0100000_28.l0).h.setVisibility(8);
    }

    public static final void run$17(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        ((SchoolShowRangeDialog) ((ACListenerS65S0100000_28) aRunnableS364S0100000_28.l0).l0).dismiss();
    }

    public static final void run$18(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        ((SchoolShowRangeDialog) ((ACListenerS65S0100000_28) aRunnableS364S0100000_28.l0).l0).dismiss();
    }

    public static final void run$19(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        ((SchoolShowRangeDialog) ((ACListenerS65S0100000_28) aRunnableS364S0100000_28.l0).l0).dismiss();
    }

    public static final void run$20(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        ScanQRCodeActivityV2 scanQRCodeActivityV2 = (ScanQRCodeActivityV2) aRunnableS364S0100000_28.l0;
        if (!scanQRCodeActivityV2.isFinishing()) {
            scanQRCodeActivityV2.finish();
        }
    }

    public static final void run$24(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        ((C1345970l1M) aRunnableS364S0100000_28.l0).LIZ("[ImageDuet] not image & video, error");
    }

    public static final void run$34(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        ((C1349080l6N) aRunnableS364S0100000_28.l0).LIZ.finish();
    }

    public static final void run$36(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        ((C1348950l6A) aRunnableS364S0100000_28.l0).LIZIZ.finish();
    }

    public static final void run$37(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        C1326670kWE c1326670kWE = ((C1326680kWF) aRunnableS364S0100000_28.l0).a;
        c1326670kWE.LIZJ.LJ(c1326670kWE.LJI);
    }

    public static final void run$38(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        C1326670kWE c1326670kWE = ((C1326690kWG) aRunnableS364S0100000_28.l0).a;
        c1326670kWE.LIZJ.LJ(c1326670kWE.LJI);
    }

    public static final void run$41(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        C1326740kWL c1326740kWL = ((C1326750kWM) aRunnableS364S0100000_28.l0).a;
        c1326740kWL.LIZJ.LJ(c1326740kWL.LJII);
    }

    public static final void run$42(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        C1326740kWL c1326740kWL = ((C1326760kWN) aRunnableS364S0100000_28.l0).a;
        c1326740kWL.LIZJ.LJ(c1326740kWL.LJIIIIZZ);
    }

    public static final void run$5(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        PoiCouponRedeemActivity poiCouponRedeemActivity = (PoiCouponRedeemActivity) aRunnableS364S0100000_28.l0;
        poiCouponRedeemActivity.getClass();
        QrCodeImpl.LJIIJJI().openQRCodeScanActivity(poiCouponRedeemActivity, false);
    }

    public static final void run$8(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        ((DetailActivity) aRunnableS364S0100000_28.l0).g.setVisibility(8);
    }

    public static final void run$9(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        ((DetailActivity) aRunnableS364S0100000_28.l0).k.setVisibility(8);
    }

    public static final void run$0(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        ((DiggAnimationView) aRunnableS364S0100000_28.l0).animate().scaleX(1.0f).scaleY(1.0f).setDuration(80L).start();
    }

    public static final void run$1(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        DmtDefaultView dmtDefaultView = (DmtDefaultView) aRunnableS364S0100000_28.l0;
        if (dmtDefaultView.a != null) {
            if (dmtDefaultView.s) {
                dmtDefaultView.LJI();
            } else {
                dmtDefaultView.LJIIIIZZ();
            }
        }
    }

    public static final void run$11(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        DetailActivity detailActivity = (DetailActivity) aRunnableS364S0100000_28.l0;
        if (detailActivity.M4(detailActivity.o4())) {
            detailActivity.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            C707770Rim.LIZIZ(detailActivity);
        }
    }

    public static final void run$16(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        NationalTaskDialog nationalTaskDialog = (NationalTaskDialog) aRunnableS364S0100000_28.l0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(nationalTaskDialog);
        nationalTaskDialog.setCancelable(false);
        nationalTaskDialog.setButtonListener(new ACListenerS65S0100000_28(nationalTaskDialog, 48));
    }

    public static final void run$27(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        C1349060l6L c1349060l6L = (C1349060l6L) aRunnableS364S0100000_28.l0;
        if (!c1349060l6L.LIZ.isFinishing() && !c1349060l6L.LIZ.isDestroyed()) {
            c1349060l6L.LIZ.Z3();
            c1349060l6L.LIZ.finish();
        }
    }

    public static final void run$28(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        PublishVideoJumpActivity publishVideoJumpActivity = (PublishVideoJumpActivity) aRunnableS364S0100000_28.l0;
        publishVideoJumpActivity.Z3();
        DmtToast.makeNegativeToast(publishVideoJumpActivity.getApplicationContext(), R.string.__res_0x7f112634).show();
        publishVideoJumpActivity.finish();
    }

    public static final void run$29(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        PublishVideoJumpActivity publishVideoJumpActivity = (PublishVideoJumpActivity) aRunnableS364S0100000_28.l0;
        if (publishVideoJumpActivity.l4() || publishVideoJumpActivity.k == 0) {
            CrashlyticsWrapper.log("PublishVideoJumpActivity", "time out failed");
            publishVideoJumpActivity.h4();
        }
    }

    public static final void run$30(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        PublishVideoJumpActivity publishVideoJumpActivity = (PublishVideoJumpActivity) aRunnableS364S0100000_28.l0;
        publishVideoJumpActivity.Z3();
        DmtToast.makeNegativeToast(publishVideoJumpActivity.getApplicationContext(), R.string.__res_0x7f11263d).show();
        publishVideoJumpActivity.finish();
    }

    public static final void run$33(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        PublishVideoJumpActivity publishVideoJumpActivity = (PublishVideoJumpActivity) aRunnableS364S0100000_28.l0;
        UIUtils.displayToast(publishVideoJumpActivity.getApplicationContext(), R.string.__res_0x7f1105cc, 0);
        publishVideoJumpActivity.finish();
    }

    public static final void run$35(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        PublishVideoJumpActivity publishVideoJumpActivity = (PublishVideoJumpActivity) aRunnableS364S0100000_28.l0;
        if (publishVideoJumpActivity.k == 0) {
            CrashlyticsWrapper.log("PublishVideoJumpActivity", "time out failed");
            publishVideoJumpActivity.h4();
        }
    }

    public static final void run$39(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        C1327910kYE c1327910kYE = (C1327910kYE) aRunnableS364S0100000_28.l0;
        if (c1327910kYE.a != null) {
            if (c1327910kYE.n) {
                c1327910kYE.LIZJ();
            } else {
                c1327910kYE.LJ();
            }
        }
    }

    public static final void run$40(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        C1327820kY5 this$0 = (C1327820kY5) aRunnableS364S0100000_28.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.a != null) {
            if (this$0.s) {
                this$0.LJ();
            } else {
                this$0.LJI();
            }
        }
    }

    public static final void run$14(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        C1347880l4R c1347880l4R = (C1347880l4R) aRunnableS364S0100000_28.l0;
        if (!c1347880l4R.r && !c1347880l4R.u.booleanValue()) {
            c1347880l4R.r = true;
            View viewLJJIJIL = c1347880l4R.b.LJIIJ(R.id.rux).LJJIJIL();
            if (viewLJJIJIL != null) {
                c1347880l4R.b.LJJ(new AObjectS507S0100000_28(viewLJJIJIL, 7));
            }
        }
    }

    public static final void run$31(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        int i;
        PublishVideoJumpActivity publishVideoJumpActivity = (PublishVideoJumpActivity) aRunnableS364S0100000_28.l0;
        publishVideoJumpActivity.Z3();
        if (publishVideoJumpActivity.l4()) {
            i = R.string.__res_0x7f111dc7;
        } else {
            i = R.string.__res_0x7f112620;
        }
        DmtToast.makeNegativeToast(publishVideoJumpActivity.getApplicationContext(), i).show();
        publishVideoJumpActivity.finish();
    }

    public static final void run$32(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        C1348890l64 c1348890l64 = (C1348890l64) aRunnableS364S0100000_28.l0;
        c1348890l64.LJ.Z3();
        if (c1348890l64.LJ.j4() || "highlight".equals(c1348890l64.LJ.f13118t)) {
            c1348890l64.LJ.finish();
        }
    }

    public static final void run$10(ARunnableS364S0100000_28 aRunnableS364S0100000_28) {
        DetailFragment detailFragment = (DetailFragment) aRunnableS364S0100000_28.l0;
        FragmentActivity activity = detailFragment.getActivity();
        if (activity != null) {
            if (C2026907q4.LIZIZ(detailFragment.n)) {
                DmtToast.makeNeutralToast(detailFragment.getContext(), C2026907q4.LIZ(R.string.__res_0x7f11b77c, detailFragment.n)).show();
            } else if (detailFragment.n.isImage()) {
                DmtToast.makeNegativeToast(activity, R.string.__res_0x7f114dd9).show();
            } else {
                if (TextUtils.equals(detailFragment.n.getAid(), "auto_expired_story")) {
                    return;
                }
                DmtToast.makeNegativeToast(activity, R.string.__res_0x7f11b77c).show();
            }
        }
    }

    public ARunnableS364S0100000_28(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
