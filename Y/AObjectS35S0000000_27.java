package Y;

import X.C1241690iJA;
import X.C1241700iJB;
import X.C1271920j5v;
import X.C1289080jXb;
import X.C1293250jeK;
import X.C1BBK;
import X.C840820Wrt;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.NoDidFeedServerOptAB;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.android.ugc.aweme.feed.FeedParamsDelayComposeHelper;
import com.ss.android.ugc.aweme.feed.api.FeedApi;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legou.biz.api.quality.LegouExperimentServiceDefault;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes21.dex */
public class AObjectS35S0000000_27 implements Function0 {
    public final int $t;

    public static final Object invoke$1(AObjectS35S0000000_27 aObjectS35S0000000_27) {
        return Boolean.TRUE;
    }

    public static final Object invoke$11(AObjectS35S0000000_27 aObjectS35S0000000_27) {
        return null;
    }

    public static final Object invoke$2(AObjectS35S0000000_27 aObjectS35S0000000_27) {
        return Boolean.FALSE;
    }

    public static final Object invoke$27(AObjectS35S0000000_27 aObjectS35S0000000_27) {
        int i = C1271920j5v.LIZ;
        return "wx809ad5a0fecef5e8";
    }

    public static final Object invoke$28(AObjectS35S0000000_27 aObjectS35S0000000_27) {
        int i = C1271920j5v.LIZ;
        return "wx76fdd06dde311af3";
    }

    public static final Object invoke$3(AObjectS35S0000000_27 aObjectS35S0000000_27) {
        return Boolean.TRUE;
    }

    public static final Object invoke$8(AObjectS35S0000000_27 aObjectS35S0000000_27) {
        AtomicBoolean atomicBoolean = FeedApi.LIZ;
        return "";
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            default:
                return null;
        }
    }

    public static final Object invoke$15(AObjectS35S0000000_27 aObjectS35S0000000_27) {
        return WorkType.BACKGROUND;
    }

    public static final Object invoke$20(AObjectS35S0000000_27 aObjectS35S0000000_27) {
        return WorkType.BACKGROUND;
    }

    public static final Object invoke$22(AObjectS35S0000000_27 aObjectS35S0000000_27) {
        return WorkType.BACKGROUND;
    }

    public static final Object invoke$24(AObjectS35S0000000_27 aObjectS35S0000000_27) {
        return WorkType.BACKGROUND;
    }

    public static final Object invoke$30(AObjectS35S0000000_27 aObjectS35S0000000_27) {
        return Boolean.FALSE;
    }

    public static final Object invoke$33(AObjectS35S0000000_27 aObjectS35S0000000_27) {
        return WorkType.BACKGROUND;
    }

    public AObjectS35S0000000_27(int i) {
        this.$t = i;
    }

    public static final Object invoke$16(AObjectS35S0000000_27 aObjectS35S0000000_27) {
        return 129;
    }

    public static final Object invoke$17(AObjectS35S0000000_27 aObjectS35S0000000_27) {
        return 1;
    }

    public static final Object invoke$26(AObjectS35S0000000_27 aObjectS35S0000000_27) {
        C1289080jXb.LIZ();
        return Unit.INSTANCE;
    }

    public static final Object invoke$13(AObjectS35S0000000_27 aObjectS35S0000000_27) {
        LegouExperimentServiceDefault.LJIJJ().LIZ();
        return WorkType.BACKGROUND;
    }

    public static final Object invoke$14(AObjectS35S0000000_27 aObjectS35S0000000_27) {
        LegouExperimentServiceDefault.LJIJJ().LIZ();
        return WorkType.BACKGROUND;
    }

    public static final Object invoke$19(AObjectS35S0000000_27 aObjectS35S0000000_27) {
        LegouExperimentServiceDefault.LJIJJ().LIZ();
        return WorkType.BACKGROUND;
    }

    public static final Object invoke$21(AObjectS35S0000000_27 aObjectS35S0000000_27) {
        LegouExperimentServiceDefault.LJIJJ().LJIJ();
        return WorkType.BACKGROUND;
    }

    public static final Object invoke$23(AObjectS35S0000000_27 aObjectS35S0000000_27) {
        LegouExperimentServiceDefault.LJIJJ().LIZ();
        return WorkType.BACKGROUND;
    }

    public static final Object invoke$32(AObjectS35S0000000_27 aObjectS35S0000000_27) {
        if (C1BBK.LIZ().LIZ()) {
            return WorkType.MAIN;
        }
        return WorkType.BACKGROUND;
    }

    public static final Object invoke$4(AObjectS35S0000000_27 aObjectS35S0000000_27) {
        return Boolean.valueOf(PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy());
    }

    public static final Object invoke$7(AObjectS35S0000000_27 aObjectS35S0000000_27) {
        SplashAdServices.LIZ().LJ();
        return "";
    }

    public static final Object invoke$0(AObjectS35S0000000_27 aObjectS35S0000000_27) {
        C1293250jeK c1293250jeK = new C1293250jeK();
        c1293250jeK.LIZ(C1241700iJB.LIZJ(), new C1241690iJA(), FeedParamsDelayComposeHelper.LIZ());
        return c1293250jeK;
    }

    public static final Object invoke$12(AObjectS35S0000000_27 aObjectS35S0000000_27) {
        ALog.i(BaseListFragmentPanel.TAG, "triggerDialogAfterRequestFeed() 冷起弹窗完成，尝试弹出dog弹窗");
        IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
        if (iGoldBoosterServiceLIZ != null) {
            iGoldBoosterServiceLIZ.tryShowPolarisDialog();
            return null;
        }
        return null;
    }

    public static final Object invoke$18(AObjectS35S0000000_27 aObjectS35S0000000_27) {
        try {
            Npth.fixScudoVmaLeak();
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.sys", "lambda$tryFixScudoMemoryLeak$33", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("SysOptimizerTask", th);
            return null;
        }
    }

    public static final Object invoke$29(AObjectS35S0000000_27 aObjectS35S0000000_27) {
        CrashlyticsWrapper.log(4, "DialogManagerHelper", "triggerDialogsAfterSplash() 冷起弹窗完成，尝试弹出dog弹窗");
        IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
        if (iGoldBoosterServiceLIZ != null) {
            iGoldBoosterServiceLIZ.tryShowPolarisDialog();
            return null;
        }
        return null;
    }

    public static final Object invoke$31(AObjectS35S0000000_27 aObjectS35S0000000_27) {
        ((IAwemeJingxuanService) ServiceManager.get().getService(IAwemeJingxuanService.class)).LIZ();
        return WorkType.BACKGROUND;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invoke$5(Y.AObjectS35S0000000_27 r0) {
        /*
            int r0 = X.C1238930iEi.LIZ
            if (r0 != 0) goto L12
            java.lang.String r0 = X.C1IIL.LIZ
            boolean r0 = com.ss.android.ugc.aweme.experiment.NoDidFeedServerOptAB.LIZ()
            if (r0 != 0) goto L12
            r0 = 0
        Ld:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L12:
            r0 = 1
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS35S0000000_27.invoke$5(Y.AObjectS35S0000000_27):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invoke$6(Y.AObjectS35S0000000_27 r0) {
        /*
            java.lang.Boolean r0 = com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils.isFirstInstallAndFirstLaunch()
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L1c
            int r0 = X.C1238930iEi.LIZ
            if (r0 != 0) goto L1c
            java.lang.String r0 = X.C1IIL.LIZ
            boolean r0 = com.ss.android.ugc.aweme.experiment.NoDidFeedServerOptAB.LIZ()
            if (r0 != 0) goto L1c
            r0 = 0
        L17:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L1c:
            r0 = 1
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS35S0000000_27.invoke$6(Y.AObjectS35S0000000_27):java.lang.Object");
    }

    public static final Object invoke$9(AObjectS35S0000000_27 aObjectS35S0000000_27) {
        boolean z = true;
        if (!NoDidFeedServerOptAB.LIZ() && !ABManager.getInstance().getBooleanValue(true, "no_wait_cookie_manager_init_option", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static final Object invoke$10(AObjectS35S0000000_27 aObjectS35S0000000_27) {
        boolean z = true;
        if (!NoDidFeedServerOptAB.LIZ() && Feed0VVManagerUtils.isFirstInstallAndFirstLaunch().booleanValue() && !ABManager.getInstance().getBooleanValue(true, "no_wait_cookie_manager_init_option", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static final Object invoke$25(AObjectS35S0000000_27 aObjectS35S0000000_27) {
        boolean z;
        String channel = C840820Wrt.LIZ().getChannel();
        if (!TextUtils.equals(channel, "local_test") && !TextUtils.equals(channel, "daily_monkey_test") && !TextUtils.equals(channel, "monkey")) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
