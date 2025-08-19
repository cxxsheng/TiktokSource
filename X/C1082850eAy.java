package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.experiment.ShareVideoAddPercentSettings;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.share.model.IncentiveFeedShareTask;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eAy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1082850eAy {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v29, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Boolean] */
    public static void LIZ(Map eventMap) {
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        Lazy lazy = ShareVideoAddPercentSettings.LIZ;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = Boolean.valueOf(((Boolean) ShareVideoAddPercentSettings.LIZ.getValue()).booleanValue());
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        if (((Boolean) callScope.getCallResult().value).booleanValue()) {
            if (((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration() > 0) {
                String str = String.format("%.4f", Arrays.copyOf(new Object[]{Float.valueOf(((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition() / ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration())}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                eventMap.put("percent", str);
            }
            eventMap.put("percent_duration", String.valueOf(((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition()));
        }
    }

    public static void LIZIZ(Map map, SharePackage sharePackage, IMContact iMContact) {
        List<Long> listEmptyList;
        String uidS;
        IncentiveFeedShareTask.Companion.getClass();
        IncentiveFeedShareTask incentiveFeedShareTaskLIZ = C1082410eAG.LIZ(sharePackage);
        if (incentiveFeedShareTaskLIZ == null || (listEmptyList = incentiveFeedShareTaskLIZ.getFriendWhiteList()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (iMContact != null) {
            uidS = iMContact.getUidS();
        } else {
            uidS = null;
        }
        if (listEmptyList.contains(Long.valueOf(C0G0H.LIZIZ(uidS)))) {
            map.put("is_incentive_share", ProfileManager.VERSION);
        }
    }
}
