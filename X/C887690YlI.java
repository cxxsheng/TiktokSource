package X;

import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchDynamicDividerFixForCdnStatusExperiment;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicDataType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YlI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C887690YlI {
    public static final boolean LIZ(DynamicCardData dynamicCardData) {
        Integer hideDivider;
        Integer numValueOf;
        Integer hideDivider2;
        Intrinsics.checkNotNullParameter(dynamicCardData, "<this>");
        SearchCardUiInfo uiInfo = dynamicCardData.getUiInfo();
        if (uiInfo != null) {
            hideDivider = uiInfo.getHideDivider();
        } else {
            hideDivider = null;
        }
        if (hideDivider != null && (hideDivider2 = uiInfo.getHideDivider()) != null && hideDivider2.intValue() == 1) {
            return false;
        }
        if (C3264018h.LIZ) {
            Integer statusHistoryLynxCard = dynamicCardData.getStatusHistoryLynxCard();
            if ((statusHistoryLynxCard != null && statusHistoryLynxCard.intValue() == -1) || C887730YlM.LIZ(dynamicCardData.getStatusHistoryLynxCard())) {
                dynamicCardData.setStatusHistoryLynxCard(Integer.valueOf(C1193230h30.LIZIZ(dynamicCardData.getDynamicPatch(), SearchDynamicDividerFixForCdnStatusExperiment.LIZ())));
            }
            numValueOf = dynamicCardData.getStatusHistoryLynxCard();
        } else {
            numValueOf = Integer.valueOf(C1193230h30.LIZIZ(dynamicCardData.getDynamicPatch(), SearchDynamicDividerFixForCdnStatusExperiment.LIZ()));
        }
        if (C887730YlM.LIZ(numValueOf) && dynamicCardData.getDataType() != DynamicDataType.WEB) {
            return false;
        }
        return dynamicCardData.getNeedDivider();
    }
}
