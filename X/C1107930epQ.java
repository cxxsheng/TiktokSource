package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.api.coin.fusion.IFusionNewCoinServiceApi;
import com.ss.android.ugc.luckybird.pendant.core.data.source.FusionNewCoinServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0epQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1107930epQ implements IFusionNewCoinServiceApi {
    public static final C1107930epQ LIZIZ = new C1107930epQ();
    public final /* synthetic */ IFusionNewCoinServiceApi LIZ;

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionNewCoinServiceApi
    public final void updatePendant(CoinPendantConf coinPendantConf, String str) {
        Intrinsics.checkNotNullParameter(coinPendantConf, "coinPendantConf");
        this.LIZ.updatePendant(coinPendantConf, "douyin_assistant");
    }

    public C1107930epQ() {
        IFusionNewCoinServiceApi iFusionNewCoinServiceApiLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFusionNewCoinServiceApi.class, false);
        if (serviceFromMap != null) {
            iFusionNewCoinServiceApiLIZ = (IFusionNewCoinServiceApi) serviceFromMap;
        } else {
            iFusionNewCoinServiceApiLIZ = FusionNewCoinServiceImpl.LIZ();
        }
        this.LIZ = iFusionNewCoinServiceApiLIZ;
    }
}
