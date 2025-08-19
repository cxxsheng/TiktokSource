package X;

import com.bytedance.android.livesdk.message.model.ILotteryEventMessage;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17UY, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17UY {
    public static final C21072517Ro LIZ(ILotteryEventMessage iLotteryEventMessage, long j, InterfaceC1642330sjM roomDataService) {
        boolean z;
        Intrinsics.checkNotNullParameter(iLotteryEventMessage, "<this>");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        if (!roomDataService.isAnchor() && ((Boolean) C21071917Ri.LJIIIIZZ.getValue(null, C21071917Ri.LIZ[7])).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        long lotteryId = iLotteryEventMessage.getLotteryId();
        int lotteryStatus = iLotteryEventMessage.getLotteryStatus();
        long j2 = 1000;
        long jLIZJ = C21072417Rn.LIZJ(iLotteryEventMessage.getLotteryCurrentTime() * j2, j2 * iLotteryEventMessage.getLotteryDrawTime(), j, z);
        int prizeType = iLotteryEventMessage.getPrizeType();
        long prizeCount = iLotteryEventMessage.getPrizeCount();
        long maxRandomDelayDurationByMs = iLotteryEventMessage.getMaxRandomDelayDurationByMs();
        List<Integer> conditionsType = iLotteryEventMessage.getConditionsType();
        boolean useNewDrawInteraction = iLotteryEventMessage.getUseNewDrawInteraction();
        String serverBizData = iLotteryEventMessage.getServerBizData();
        String uiConfig = iLotteryEventMessage.getUiConfig();
        Map<String, String> extra = iLotteryEventMessage.getExtra();
        if (extra == null) {
            extra = MapsKt__MapsKt.emptyMap();
        }
        Intrinsics.checkNotNullParameter(extra, "extra");
        String str = extra.get("ecommerce_coupon");
        if (str == null) {
            str = "";
        }
        return new C21072517Ro(lotteryId, lotteryStatus, jLIZJ, prizeType, prizeCount, maxRandomDelayDurationByMs, conditionsType, useNewDrawInteraction, serverBizData, uiConfig, new C21072617Rp((C21073117Ru) GsonProtectorUtils.fromJson(C0E5W.LIZJ, str, C21073117Ru.class)));
    }
}
