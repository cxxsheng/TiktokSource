package X;

import Y.ACallableS12S0310000_23;
import android.net.Uri;
import bolts.Task;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.DualStrategyConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bls, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C990410bls implements InterfaceC992120bod {
    public final C985910bec LIZ;
    public final NearbyC2CardData LIZIZ;

    @Override // X.InterfaceC992120bod
    public final void LIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        NearbyC2CardData nearbyC2CardData = this.LIZIZ;
        if (nearbyC2CardData != null && nearbyC2CardData.isFirstLoad()) {
            LIZLLL(uri, true, null);
            NearbyC2CardData nearbyC2CardData2 = this.LIZIZ;
            if (nearbyC2CardData2 != null) {
                nearbyC2CardData2.setFirstLoad(false);
            }
        }
    }

    public C990410bls(C985910bec vhContext, NearbyC2CardData nearbyC2CardData) {
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.LIZ = vhContext;
        this.LIZIZ = nearbyC2CardData;
    }

    @Override // X.InterfaceC992120bod
    public final void LIZIZ(Uri uri, Throwable th) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        NearbyC2CardData nearbyC2CardData = this.LIZIZ;
        if (nearbyC2CardData != null && nearbyC2CardData.isFirstLoad()) {
            LIZLLL(uri, false, th);
            NearbyC2CardData nearbyC2CardData2 = this.LIZIZ;
            if (nearbyC2CardData2 != null) {
                nearbyC2CardData2.setFirstLoad(false);
            }
        }
    }

    public final void LIZLLL(Uri uri, boolean z, Throwable th) {
        Integer optStrategy;
        C787940Uon.LIZ.getClass();
        DualStrategyConfig dualStrategyConfigLIZ = C787940Uon.LIZ();
        if (dualStrategyConfigLIZ != null && (optStrategy = dualStrategyConfigLIZ.getOptStrategy()) != null && optStrategy.intValue() == 3) {
            Task.callInBackground(new ACallableS12S0310000_23(this, uri, z, th, 0));
        } else {
            LIZJ(uri, z, th);
        }
    }

    public final void LIZJ(Uri uri, boolean z, Throwable th) {
        int positionInModule$default;
        String aid;
        Aweme aweme;
        NearbyC2DynamicCard nearbyC2DynamicCard;
        int serverCode = this.LIZ.LIZ.getPageType().getServerCode();
        NearbyC2CardData nearbyC2CardData = this.LIZIZ;
        int cardType = -1;
        String string = null;
        if (nearbyC2CardData != null) {
            positionInModule$default = NearbyC2CardData.getPositionInModule$default(nearbyC2CardData, null, 1, null);
        } else {
            positionInModule$default = -1;
        }
        NearbyC2CardData nearbyC2CardData2 = this.LIZIZ;
        if (nearbyC2CardData2 != null && (nearbyC2DynamicCard = nearbyC2CardData2.getNearbyC2DynamicCard()) != null) {
            cardType = nearbyC2DynamicCard.getCardType();
        }
        String strValueOf = String.valueOf(uri);
        NearbyC2CardData nearbyC2CardData3 = this.LIZIZ;
        if (nearbyC2CardData3 != null && (aweme = nearbyC2CardData3.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (th != null) {
            string = th.toString();
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("result", z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("page_type", serverCode);
        eventMapBuilderNewBuilder.appendParam("card_index", positionInModule$default);
        eventMapBuilderNewBuilder.appendParam("card_type", cardType);
        eventMapBuilderNewBuilder.appendParam("url", strValueOf);
        if (string != null) {
            eventMapBuilderNewBuilder.appendParam("err_msg", string);
        }
        if (aid != null) {
            eventMapBuilderNewBuilder.appendParam("item_id", aid);
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("nearby_feed_dynamic_card_show_result", mapBuilder);
    }
}
