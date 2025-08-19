package Y;

import X.C1102690egy;
import X.C1102730eh2;
import X.C1102850ehE;
import X.InterfaceC1102830ehC;
import bolts.Task;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomCreatorCoinPresenter;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomCreatorCoinModule;
import com.ss.android.ugc.campaign.api.coin.ICoinShareManagerService;
import com.ss.android.ugc.campaign.api.coin.bean.CoinReplaceTaskData;
import com.ss.android.ugc.campaign.api.coin.common.type.CoinReplaceTaskStatus;
import com.ss.android.ugc.campaign.api.coin.common.type.ReplaceType;
import com.ss.android.ugc.campaign.coin.task.follow.CoinFollowTaskManager;
import com.ss.android.ugc.campaign.coin.task.service.CoinShareManagerServiceImpl;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class ACallableS13S0210000_25 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS13S0210000_25 aCallableS13S0210000_25) {
        CoinFollowTaskManager coinFollowTaskManager;
        InterfaceC1102830ehC interfaceC1102830ehC;
        String strLJFF;
        ICoinShareManagerService iCoinShareManagerServiceLJJIJLIJ = CoinShareManagerServiceImpl.LJJIJLIJ();
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("follow_task_status: ");
        ReplaceType replaceType = ReplaceType.F_COIN_FEED;
        sb.append(iCoinShareManagerServiceLJJIJLIJ.LJIJI(replaceType));
        campaignLogger.d("CoinFollowTaskManager", StringBuilderCache.release(sb));
        if (iCoinShareManagerServiceLJJIJLIJ.LJIJI(replaceType) != CoinReplaceTaskStatus.EXECUTING && (interfaceC1102830ehC = (coinFollowTaskManager = (CoinFollowTaskManager) aCallableS13S0210000_25.l0).followTaskConnector) != null) {
            C1102850ehE c1102850ehE = (C1102850ehE) aCallableS13S0210000_25.l1;
            if (c1102850ehE != null) {
                CoinReplaceTaskData coinReplaceTaskData = coinFollowTaskManager.coinReplaceTaskData;
                if (coinReplaceTaskData != null) {
                    strLJFF = coinReplaceTaskData.LJFF();
                } else {
                    strLJFF = null;
                }
                c1102850ehE.LIZIZ = strLJFF;
            }
            interfaceC1102830ehC.LIZ(c1102850ehE, new ALambdaS909S0100000_25((CoinFollowTaskManager) aCallableS13S0210000_25.l0, 261), aCallableS13S0210000_25.z2, AFLambdaS383S0000000_25.get$arr$(614));
        }
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS13S0210000_25 aCallableS13S0210000_25) {
        boolean zAreEqual;
        C1102730eh2 c1102730eh2LIZIZ;
        Boolean boolValueOf;
        C1102730eh2 c1102730eh2LIZIZ2;
        C1102690egy c1102690egy = (C1102690egy) aCallableS13S0210000_25.l0;
        if (c1102690egy != null && (c1102730eh2LIZIZ2 = c1102690egy.LIZIZ()) != null) {
            zAreEqual = Intrinsics.areEqual(c1102730eh2LIZIZ2.LJ(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            C1102690egy c1102690egy2 = (C1102690egy) aCallableS13S0210000_25.l0;
            if (c1102690egy2 == null || (c1102730eh2LIZIZ = c1102690egy2.LIZIZ()) == null) {
                return null;
            }
            FeedBottomCreatorCoinModule feedBottomCreatorCoinModule = (FeedBottomCreatorCoinModule) aCallableS13S0210000_25.l1;
            boolean z = aCallableS13S0210000_25.z2;
            FeedBottomCreatorCoinPresenter feedBottomCreatorCoinPresenter = feedBottomCreatorCoinModule.d;
            if (feedBottomCreatorCoinPresenter != null) {
                feedBottomCreatorCoinPresenter.s = c1102730eh2LIZIZ;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("determineShouldShowBar: title: ");
            String strLIZJ = c1102730eh2LIZIZ.LIZJ();
            if (strLIZJ != null) {
                boolValueOf = Boolean.valueOf(StringUtilKt.isNotNullOrEmpty(strLIZJ));
            } else {
                boolValueOf = null;
            }
            sb.append(boolValueOf);
            StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("friend digg bottom bar visible updateAfterPublishSuccess:");
            sb2.append(z);
            ALog.i("CreatorFCoin", StringBuilderCache.release(sb2));
            feedBottomCreatorCoinModule.getUiManager().setVisibility(FeedBottomCreatorCoinModule.class, 0);
            FeedBottomCreatorCoinPresenter feedBottomCreatorCoinPresenter2 = feedBottomCreatorCoinModule.d;
            if (feedBottomCreatorCoinPresenter2 == null) {
                return null;
            }
            feedBottomCreatorCoinPresenter2.LJJLIIIJLJLI(z);
            return Unit.INSTANCE;
        }
        FeedBottomCreatorCoinModule feedBottomCreatorCoinModule2 = (FeedBottomCreatorCoinModule) aCallableS13S0210000_25.l1;
        Exception exc = new Exception("coin feedbar not enabled");
        feedBottomCreatorCoinModule2.getClass();
        Task.call(new ACallableS120S0200000_25(exc, feedBottomCreatorCoinModule2, 2), Task.UI_THREAD_EXECUTOR);
        ALog.e("CreatorFCoin", "friend digg bottom bar gone");
        return Unit.INSTANCE;
    }

    public ACallableS13S0210000_25(Object obj, Object obj2, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.z2 = z;
    }
}
