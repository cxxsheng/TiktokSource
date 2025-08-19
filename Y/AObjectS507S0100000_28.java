package Y;

import X.AbstractActivityC819310VyI;
import X.AbstractC1315490kEC;
import X.C0X1W;
import X.C1327710kXu;
import X.C1337670kny;
import X.C1338700kpd;
import X.C1344990kzm;
import X.C1345050kzs;
import X.C1347880l4R;
import X.C1653940t25;
import X.C1653950t26;
import X.C20279914Gs;
import X.C21604219a1;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ContinuousTimeCalculator;
import com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeLockFragmentFactory;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.detail.ui.DetailFragment;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.widget.MarqueeView;
import com.ss.android.ugc.aweme.qrcode.view.LoadingDialog;
import com.ss.android.ugc.aweme.sticker.prop.fragment.StickerDetailAwemeListProvider;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.LikeLayout;
import com.ss.android.ugc.aweme.tools.external.parse.PublishVideoJumpActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes22.dex */
public class AObjectS507S0100000_28 implements Function0 {
    public final int $t;
    public Object l0;

    public static final Object invoke$13(AObjectS507S0100000_28 aObjectS507S0100000_28) {
        return StickerDetailAwemeListProvider.LIZ((StickerDetailAwemeListProvider) aObjectS507S0100000_28.l0);
    }

    public static final Object invoke$2(AObjectS507S0100000_28 aObjectS507S0100000_28) {
        return ((ContinuousTimeCalculator) aObjectS507S0100000_28.l0).lambda$onAppEnterForeground$0();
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
            default:
                return null;
        }
    }

    public static final Object invoke$4(AObjectS507S0100000_28 aObjectS507S0100000_28) {
        return ((DetailFragment) aObjectS507S0100000_28.l0).n;
    }

    public static final Object invoke$0(AObjectS507S0100000_28 aObjectS507S0100000_28) {
        return ContextCompat.getDrawable(((LikeLayout) aObjectS507S0100000_28.l0).b, R.drawable.__res_0x7f080ebf);
    }

    public static final Object invoke$1(AObjectS507S0100000_28 aObjectS507S0100000_28) {
        return ContextCompat.getDrawable(((LikeLayout) aObjectS507S0100000_28.l0).b, R.drawable.__res_0x7f085dba);
    }

    public static final Object invoke$11(AObjectS507S0100000_28 aObjectS507S0100000_28) {
        C1347880l4R c1347880l4R = (C1347880l4R) aObjectS507S0100000_28.l0;
        c1347880l4R.w = "click_icon";
        c1347880l4R.LJJJJLL("click_icon");
        return Unit.INSTANCE;
    }

    public static final Object invoke$12(AObjectS507S0100000_28 aObjectS507S0100000_28) {
        ((C1327710kXu) aObjectS507S0100000_28.l0).LIZ.requestSearchNearSchool();
        return null;
    }

    public static final Object invoke$16(AObjectS507S0100000_28 aObjectS507S0100000_28) {
        ((Runnable) aObjectS507S0100000_28.l0).run();
        return null;
    }

    public static final Object invoke$5(AObjectS507S0100000_28 aObjectS507S0100000_28) {
        DetailActivity detailActivity = (DetailActivity) aObjectS507S0100000_28.l0;
        detailActivity.getClass();
        C20279914Gs.LJII(detailActivity);
        return null;
    }

    public static final Object invoke$6(AObjectS507S0100000_28 aObjectS507S0100000_28) {
        return C1337670kny.LIZIZ.LIZLLL(((C1338700kpd) aObjectS507S0100000_28.l0).LIZ);
    }

    public static final Object invoke$7(AObjectS507S0100000_28 aObjectS507S0100000_28) {
        ((MarqueeView) ((View) aObjectS507S0100000_28.l0)).LIZIZ();
        return null;
    }

    public static final Object invoke$10(AObjectS507S0100000_28 aObjectS507S0100000_28) {
        C1347880l4R c1347880l4R = (C1347880l4R) aObjectS507S0100000_28.l0;
        c1347880l4R.getClass();
        c1347880l4R.v = Long.valueOf(System.currentTimeMillis());
        c1347880l4R.w = "click_caption";
        c1347880l4R.LJJJJLL("click_caption");
        return Unit.INSTANCE;
    }

    public static final Object invoke$14(AObjectS507S0100000_28 aObjectS507S0100000_28) {
        C1344990kzm c1344990kzm = (C1344990kzm) aObjectS507S0100000_28.l0;
        LoadingDialog loadingDialog = c1344990kzm.LJ.LIZ;
        if (loadingDialog != null) {
            C0X1W.LIZ(loadingDialog);
        }
        C1345050kzs c1345050kzs = c1344990kzm.LJ.LJI;
        if (c1345050kzs != null) {
            c1345050kzs.onFinish(0);
            return null;
        }
        return null;
    }

    public static final Object invoke$3(AObjectS507S0100000_28 aObjectS507S0100000_28) {
        Fragment fragmentLIZLLL = TimeLockFragmentFactory.LIZLLL(false);
        AbstractC1315490kEC abstractC1315490kEC = (AbstractC1315490kEC) aObjectS507S0100000_28.l0;
        if (abstractC1315490kEC.getActivity() instanceof AbstractActivityC819310VyI) {
            ((AbstractActivityC819310VyI) abstractC1315490kEC.getActivity()).X3(fragmentLIZLLL, false);
            return null;
        }
        return null;
    }

    public static final Object invoke$8(AObjectS507S0100000_28 aObjectS507S0100000_28) {
        C1347880l4R c1347880l4R = (C1347880l4R) aObjectS507S0100000_28.l0;
        FeedItemFragmentVM feedItemFragmentVM = c1347880l4R.A;
        if (feedItemFragmentVM != null) {
            feedItemFragmentVM.f10066m.removeObserver(c1347880l4R.C);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$15(AObjectS507S0100000_28 aObjectS507S0100000_28) {
        PublishVideoJumpActivity publishVideoJumpActivity = (PublishVideoJumpActivity) aObjectS507S0100000_28.l0;
        publishVideoJumpActivity.V = PublishVideoJumpActivity.c4(publishVideoJumpActivity.getIntent(), publishVideoJumpActivity.f13117m, "task_key");
        String strC4 = PublishVideoJumpActivity.c4(publishVideoJumpActivity.getIntent(), publishVideoJumpActivity.f13117m, "lite_activity_redpacket_type");
        if (!TextUtils.isEmpty(strC4)) {
            try {
                publishVideoJumpActivity.U = Integer.parseInt(strC4);
                return null;
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.par3.pub2", "lambda$onCreate$2", "java/lang/NumberFormatException", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public static final Object invoke$9(AObjectS507S0100000_28 aObjectS507S0100000_28) {
        View viewLJJIJIL = ((C21604219a1) aObjectS507S0100000_28.l0).b.LJJIJIL();
        C1653950t26 c1653950t26 = C1653940t25.LIZ;
        if (viewLJJIJIL != null) {
            for (Object parent = viewLJJIJIL.getParent(); parent instanceof ViewGroup; parent = ((View) parent).getParent()) {
                C1653940t25.LIZ((View) parent);
            }
            return null;
        }
        return null;
    }

    public AObjectS507S0100000_28(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
