package Y;

import X.AbstractC21678119lw;
import X.C21677819lt;
import X.C21685819nB;
import X.C21686019nD;
import android.app.Activity;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.goldbooster_api.GoldBoosterDialogDowngradeImpl;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.functions.Function0;

/* loaded from: classes41.dex */
public class AObjectS48S0000000_45 implements Function0 {
    public final int $t;

    public static final Object invoke$10(AObjectS48S0000000_45 aObjectS48S0000000_45) {
        return null;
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
            default:
                return null;
        }
    }

    public AObjectS48S0000000_45(int i) {
        this.$t = i;
    }

    public static final Object invoke$1(AObjectS48S0000000_45 aObjectS48S0000000_45) {
        GlobalGrayManagerOp globalGrayManagerOp = GlobalGrayManagerOp.INSTANCE;
        return new AbstractC21678119lw() { // from class: X.19m2
            @Override // X.AbstractC21678119lw
            public final boolean LIZLLL(Activity activity) {
                return GlobalGrayManagerOp.LIZ.isMainActivity(activity);
            }
        };
    }

    public static final Object invoke$2(AObjectS48S0000000_45 aObjectS48S0000000_45) {
        GlobalGrayManagerOp globalGrayManagerOp = GlobalGrayManagerOp.INSTANCE;
        return new AbstractC21678119lw() { // from class: X.19lz
            @Override // X.AbstractC21678119lw
            public final void LIZJ() {
                GlobalGrayManagerOp.INSTANCE.getClass();
                GlobalGrayManagerOp.LIZJ = GlobalGrayManagerOp.LIZ.LIZLLL();
            }

            @Override // X.AbstractC21678119lw
            public final boolean LIZLLL(Activity activity) {
                return GlobalGrayManagerOp.LIZ.LJFF(activity);
            }
        };
    }

    public static final Object invoke$3(AObjectS48S0000000_45 aObjectS48S0000000_45) {
        GlobalGrayManagerOp globalGrayManagerOp = GlobalGrayManagerOp.INSTANCE;
        return new AbstractC21678119lw() { // from class: X.19ly
            @Override // X.AbstractC21678119lw
            public final void LIZJ() {
                GlobalGrayManagerOp.INSTANCE.getClass();
                GlobalGrayManagerOp.LIZJ = GlobalGrayManagerOp.LIZ.LIZLLL();
            }

            @Override // X.AbstractC21678119lw
            public final boolean LIZLLL(Activity activity) {
                return GlobalGrayManagerOp.LIZ.LJII(activity);
            }
        };
    }

    public static final Object invoke$4(AObjectS48S0000000_45 aObjectS48S0000000_45) {
        GlobalGrayManagerOp globalGrayManagerOp = GlobalGrayManagerOp.INSTANCE;
        return new ActivityStack.OnAppBackGroundListener() { // from class: X.19lx
            public long a = -1;

            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppBackground() {
                this.a = System.currentTimeMillis();
            }

            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppForeground() {
                if (this.a > 0 && System.currentTimeMillis() - this.a > PageSessionHandleDelay.DEFAULT) {
                    GlobalGrayManagerOp globalGrayManagerOp2 = GlobalGrayManagerOp.INSTANCE;
                    if (!GlobalGrayManagerOp.LJIIJ) {
                        globalGrayManagerOp2.getClass();
                    } else {
                        globalGrayManagerOp2.getClass();
                        boolean zLIZJ = GlobalGrayManagerOp.LJ().LIZJ();
                        if (GlobalGrayManagerOp.LJ().LIZ()) {
                            if (zLIZJ) {
                                AbstractC21678119lw abstractC21678119lwLJI = GlobalGrayManagerOp.LJI();
                                abstractC21678119lwLJI.LIZIZ.clear();
                                abstractC21678119lwLJI.LIZLLL = false;
                                GlobalGrayManagerOp.LIZ.log("clearConsumedFeedContent", null);
                            }
                            GlobalGrayManagerOp.LJIIJ(true);
                        }
                    }
                }
                this.a = -1L;
            }
        };
    }

    public static final Object invoke$9(AObjectS48S0000000_45 aObjectS48S0000000_45) {
        return GoldBoosterDialogDowngradeImpl.LIZ();
    }

    public static final Object invoke$0(AObjectS48S0000000_45 aObjectS48S0000000_45) {
        GlobalGrayManager globalGrayManager = GlobalGrayManager.INSTANCE;
        return C21686019nD.LIZIZ.getValue();
    }

    public static final Object invoke$5(AObjectS48S0000000_45 aObjectS48S0000000_45) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C21677819lt c21677819lt = C21686019nD.LIZ;
        Object valueSafely = settingsManager.getValueSafely("douyin_globel_grey_mode_configuration", C21677819lt.class, c21677819lt);
        if (valueSafely != null) {
            return valueSafely;
        }
        return c21677819lt;
    }

    public static final Object invoke$6(AObjectS48S0000000_45 aObjectS48S0000000_45) {
        boolean z = false;
        if (C21685819nB.LIZ().getBoolean("new_statistics_strategy", false) && AppMonitor.INSTANCE.getProcessHelper() != null) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static final Object invoke$7(AObjectS48S0000000_45 aObjectS48S0000000_45) {
        String[] stringArray;
        boolean z = false;
        if (C21685819nB.LIZJ() && (stringArray = C21685819nB.LIZ().getStringArray("process_name_list", null)) != null && stringArray.length != 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static final Object invoke$8(AObjectS48S0000000_45 aObjectS48S0000000_45) {
        boolean z = false;
        if (C21685819nB.LIZJ() && C21685819nB.LIZ().getBoolean("statistics_not_abs_activity", false)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
