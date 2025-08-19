package X;

import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckybird.incentive.component.pendant.TriggerRuleType;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfNextAction;
import com.ss.android.ugc.campaign.api.coin.fusion.FusionCoinAdapterBean;
import com.ss.android.ugc.campaign.api.coin.fusion.StrongShowStruct;
import com.ss.android.ugc.luckybird.pendant.core.IncentivePendantPresenter;
import com.ss.android.ugc.luckybird.pendant.core.data.parser.FusionCoinExtensionsKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fW7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1134400fW7 {
    public static final C1134400fW7 LIZ = new C1134400fW7();

    /* JADX WARN: Multi-variable type inference failed */
    public final C1135780fYL LIZ(String taskType, String dataSource, Object obj) {
        FusionCoinAdapterBean fusionCoinAdapterBean;
        String guideType;
        boolean z;
        boolean z2;
        boolean z3;
        long jLongValue;
        C1133810fVA c1133810fVALJI;
        Integer animationType;
        String extra;
        CoinPendantConfNextAction nextAction;
        String dialogSchema;
        String strLJFF;
        C1133810fVA c1133810fVALJI2;
        C1133690fUy c1133690fUy;
        Intrinsics.checkNotNullParameter(taskType, "taskType");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult();
            try {
                if (obj instanceof String) {
                    fusionCoinAdapterBean = (FusionCoinAdapterBean) GsonUtil.fromJson((String) obj, FusionCoinAdapterBean.class);
                } else {
                    if (!(obj instanceof FusionCoinAdapterBean)) {
                        return null;
                    }
                    fusionCoinAdapterBean = (FusionCoinAdapterBean) obj;
                }
                if (fusionCoinAdapterBean == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                List<String> pageList = fusionCoinAdapterBean.getPageList();
                if (pageList != null) {
                    Iterator<T> it = pageList.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new C01QK((String) it.next(), null));
                    }
                }
                IncentivePendantPresenter incentivePendantPresenter = IncentivePendantPresenter.LIZ;
                CoinPendantConf coinPendantConf = fusionCoinAdapterBean.getCoinPendantConf();
                if (coinPendantConf != null) {
                    guideType = coinPendantConf.getGuideType();
                } else {
                    guideType = null;
                }
                boolean z4 = false;
                if (!Intrinsics.areEqual(guideType, "f_plan_stop_round_remind")) {
                    z = true;
                } else {
                    z = false;
                }
                incentivePendantPresenter.getClass();
                IncentivePendantPresenter.LJFF = z;
                if (fusionCoinAdapterBean.getHasNext() != 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                IncentivePendantPresenter.LJI = z2;
                C1135790fYM c1135790fYM = C1135790fYM.LIZIZ;
                if (!IncentivePendantPresenter.LJFF) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                c1135790fYM.setNotActivate(z3);
                String value = TriggerRuleType.COUNT_DOWN.getValue();
                Long nextCycleTime = fusionCoinAdapterBean.getNextCycleTime();
                if (nextCycleTime != null) {
                    jLongValue = nextCycleTime.longValue();
                } else {
                    jLongValue = 0;
                }
                C1135960fYd c1135960fYd = new C1135960fYd(value, new C1136010fYi((int) (jLongValue * 1000)));
                C1134720fWd c1134720fWdLIZLLL = FusionCoinExtensionsKt.LIZLLL(fusionCoinAdapterBean);
                if (Intrinsics.areEqual(taskType, "SLIDE_AND_PLAY") && Intrinsics.areEqual(dataSource, "done_read")) {
                    c1134720fWdLIZLLL.LIZJ = true;
                }
                C1133690fUy c1133690fUy2 = c1134720fWdLIZLLL.LIZ;
                if (c1133690fUy2 != null) {
                    c1133810fVALJI = c1133690fUy2.LJI();
                } else {
                    c1133810fVALJI = null;
                }
                if (c1133810fVALJI == null && (c1133690fUy = c1134720fWdLIZLLL.LIZ) != null) {
                    c1133690fUy.LJIIIZ(new C1133810fVA(true, null));
                }
                CoinPendantConf coinPendantConf2 = fusionCoinAdapterBean.getCoinPendantConf();
                if (coinPendantConf2 != null) {
                    animationType = coinPendantConf2.getAnimationType();
                } else {
                    animationType = null;
                }
                C1133690fUy c1133690fUy3 = c1134720fWdLIZLLL.LIZ;
                if (c1133690fUy3 != null && (c1133810fVALJI2 = c1133690fUy3.LJI()) != null) {
                    if (animationType == null || (animationType.intValue() != 20 && animationType.intValue() != 21)) {
                        z4 = true;
                    }
                    c1133810fVALJI2.LIZIZ(z4);
                }
                C962390b2g c962390b2g = new C962390b2g(fusionCoinAdapterBean.isGrey());
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                StrongShowStruct strongShow = fusionCoinAdapterBean.getStrongShow();
                if (strongShow != null) {
                    linkedHashMap.put("strong_show", strongShow);
                }
                C1136920faB subPendant = fusionCoinAdapterBean.getSubPendant();
                if (subPendant != null && (strLJFF = subPendant.LJFF()) != null && IsNotNullOrEmptyKt.isNotNullOrEmpty(strLJFF)) {
                    linkedHashMap.put("sub_pendant", fusionCoinAdapterBean.getSubPendant());
                }
                CoinPendantConf coinPendantConf3 = fusionCoinAdapterBean.getCoinPendantConf();
                if (coinPendantConf3 != null && (nextAction = coinPendantConf3.getNextAction()) != null && (dialogSchema = nextAction.getDialogSchema()) != null) {
                    linkedHashMap.put("dialog_schema", dialogSchema);
                }
                CoinPendantConf coinPendantConf4 = fusionCoinAdapterBean.getCoinPendantConf();
                if (coinPendantConf4 != null && (extra = coinPendantConf4.getExtra()) != null) {
                    linkedHashMap.put("dy_extra", extra);
                }
                C1135780fYL c1135780fYL = new C1135780fYL(c1135960fYd, arrayList, c1134720fWdLIZLLL, c962390b2g, linkedHashMap, 192);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("1231coverFusionCoinToCommonPendantData data ");
                sb.append(obj);
                C1137170faa.LIZ(3, "PendantDataParser", StringBuilderCache.release(sb));
                return c1135780fYL;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.luckybird.pen1.co.dat.par.PendantBizDataParserForDouyin", "coverFusionCoinToCommonPendantData", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }
        return (C1135780fYL) callScope.getCallResult().value;
    }
}
