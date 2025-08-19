package X;

import Y.AConsumerS131S0100000_44;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedParam;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedRewardModel;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api.DrawRewardDoneApi;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.draw.api.IDrawRewardAdDelegateProvider;
import com.ss.android.ugc.aweme.rewarded_ad.draw.DrawRewardAdDelegateProviderDefaultImpl;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19OY, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19OY extends AbstractC21573019Ob<AdDetailFeedParam> {
    public boolean j;
    public final C19OX k;

    @Override // X.AbstractC21573019Ob
    public final C19OA T() {
        int iIntValue;
        int iIntValue2;
        IDrawRewardAdDelegateProvider iDrawRewardAdDelegateProviderLIZ;
        AdDetailFeedRewardModel adDetailFeedRewardModel = getFeedParam().getAdDetailFeedRewardModel();
        if (adDetailFeedRewardModel == null) {
            return null;
        }
        Integer rewardAmount = adDetailFeedRewardModel.getRewardAmount();
        if (rewardAmount != null) {
            iIntValue = rewardAmount.intValue();
        } else {
            iIntValue = 0;
        }
        Integer realRewardTime = adDetailFeedRewardModel.getRealRewardTime();
        if (realRewardTime != null) {
            iIntValue2 = realRewardTime.intValue();
        } else {
            iIntValue2 = 0;
        }
        C21537719Am c21537719Am = new C21537719Am(iIntValue, iIntValue2, getFeedParam().getTrackModel());
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDrawRewardAdDelegateProvider.class, false);
        if (serviceFromMap != null) {
            iDrawRewardAdDelegateProviderLIZ = (IDrawRewardAdDelegateProvider) serviceFromMap;
        } else {
            iDrawRewardAdDelegateProviderLIZ = DrawRewardAdDelegateProviderDefaultImpl.LIZ();
        }
        if (iDrawRewardAdDelegateProviderLIZ == null) {
            return null;
        }
        return iDrawRewardAdDelegateProviderLIZ.create(getDetailFeedContext().getActivity(), getFeedContext().feedDataContext().v3(), c21537719Am, this.k);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.19OX] */
    public C19OY(IDetailFeedContext<AdDetailFeedParam> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.k = new C19OM() { // from class: X.19OX
            @Override // X.C19OM
            public final void LIZ(C19OU params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C19OM
            public final void LIZIZ(C21542119Ce params) {
                String enterFrom;
                Intrinsics.checkNotNullParameter(params, "params");
                C19OY c19oy = this.LIZ;
                boolean z = params.LIZ;
                c19oy.b = z;
                c19oy.c = params.LIZIZ;
                if (z && !c19oy.j) {
                    c19oy.getFeedParam().setTasksCompleted(true);
                    C19OY c19oy2 = this.LIZ;
                    c19oy2.j = true;
                    DrawRewardDoneApi.ReadApi readApi = DrawRewardDoneApi.LIZ;
                    AdDetailFeedRewardModel adDetailFeedRewardModel = c19oy2.getFeedParam().getAdDetailFeedRewardModel();
                    if (adDetailFeedRewardModel == null || (enterFrom = adDetailFeedRewardModel.getEnterFrom()) == null) {
                        enterFrom = "";
                    }
                    DrawRewardDoneApi.LIZ(1, enterFrom, null, null, false).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(c19oy2, 40), 14), new AConsumerS131S0100000_44((Function1) AFLambdaS383S0000000_25.get$arr$(259), 14));
                    return;
                }
                InterfaceC21574319Oo adDetailFeedCallback = c19oy.getFeedParam().getAdDetailFeedCallback();
                if (adDetailFeedCallback == null) {
                    return;
                }
                adDetailFeedCallback.LIZJ(new C969820bEf(5, "DRAW_REWARD_AD_SKIP", 4));
            }
        };
    }
}
