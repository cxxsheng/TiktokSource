package Y;

import X.C1131490fRQ;
import X.C1156290g5Q;
import X.C1156440g5f;
import X.C1156450g5g;
import X.C1160410gC4;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradePageWhitelistServiceImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IPageWhitelistService;
import com.ss.android.ugc.aweme.main.BaseMainHelper;
import com.ss.android.ugc.aweme.main.experiment.BackFakeQuitExp;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import com.ss.android.ugc.pendant_base.presenter.TopViewPresenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS35S0010000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class AObjectS504S0100000_25 implements Function0 {
    public final int $t;
    public Object l0;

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
            default:
                return null;
        }
    }

    public static final Object invoke$4(AObjectS504S0100000_25 aObjectS504S0100000_25) {
        ((TopViewPresenter) aObjectS504S0100000_25.l0).hidePendant(false, false);
        IVideoPendant iVideoPendantLIZIZ = PendantFactoryImpl.LJII().LIZIZ();
        if (iVideoPendantLIZIZ != null) {
            iVideoPendantLIZIZ.showPendant(false, false);
        }
        int i = C1131490fRQ.LIZ;
        C1131490fRQ.LJ = false;
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS504S0100000_25 aObjectS504S0100000_25) {
        boolean z = C1156450g5g.LIZ;
        C1156440g5f c1156440g5f = (C1156440g5f) aObjectS504S0100000_25.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAppSettingsUpdatePreload, ");
        sb.append(C1156290g5Q.LIZ());
        C1160410gC4.LIZJ("LuckyForestPreloadManager", StringBuilderCache.release(sb));
        C1156450g5g.LIZ(new ALambdaS35S0010000_25(C1156290g5Q.LIZ(), 0), AFLambdaS383S0000000_25.get$arr$(234), c1156440g5f, false);
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS504S0100000_25 aObjectS504S0100000_25) {
        boolean z;
        BaseMainHelper baseMainHelper = (BaseMainHelper) aObjectS504S0100000_25.l0;
        baseMainHelper.getClass();
        if (System.currentTimeMillis() - Keva.getRepo("crossPlatformStorageItem").getLong("retain_dialog_close_time", 0L) <= 2000) {
            if (BackFakeQuitExp.LIZ()) {
                baseMainHelper.LIZ();
            } else {
                baseMainHelper.LIZIZ();
            }
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static final Object invoke$0(AObjectS504S0100000_25 aObjectS504S0100000_25) {
        boolean z = C1156450g5g.LIZ;
        C1156440g5f c1156440g5f = (C1156440g5f) aObjectS504S0100000_25.l0;
        C1160410gC4.LIZJ("LuckyForestPreloadManager", "onFeedFinishPreload start");
        if (C1156450g5g.LIZ) {
            C1160410gC4.LIZJ("LuckyForestPreloadManager", "already feed finish");
        } else {
            LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
            if (!luckyCatConfigManager.isBulletInit()) {
                C1160410gC4.LIZJ("LuckyForestPreloadManager", "isBulletInit is false");
            } else {
                C1156450g5g.LIZIZ = System.currentTimeMillis();
                C1156450g5g.LIZJ.clear();
                C1156450g5g.LIZ(AFLambdaS383S0000000_25.get$arr$(235), AFLambdaS383S0000000_25.get$arr$(236), c1156440g5f, true);
                C1156450g5g.LIZ = true;
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS504S0100000_25 aObjectS504S0100000_25) {
        DetailActivity detailActivity = (DetailActivity) aObjectS504S0100000_25.l0;
        detailActivity.getClass();
        IPageWhitelistService iPageWhitelistServiceLIZ = DowngradePageWhitelistServiceImpl.LIZ();
        boolean zBooleanValue = detailActivity.L4().booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canShowFloatOnDylite, isEnterFromXtab=");
        sb.append(zBooleanValue);
        sb.append(" showContentTab=");
        sb.append(iPageWhitelistServiceLIZ.shouldShowInPage("multiple_content"));
        sb.append(" showDetail=");
        sb.append(iPageWhitelistServiceLIZ.shouldShowInPage("video_detail"));
        ALog.i("DetailActivity", StringBuilderCache.release(sb));
        if (zBooleanValue) {
            return Boolean.valueOf(iPageWhitelistServiceLIZ.shouldShowInPageFromContentX("video_detail"));
        }
        return Boolean.valueOf(iPageWhitelistServiceLIZ.shouldShowInPage("video_detail"));
    }

    public AObjectS504S0100000_25(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
