package X;

import com.ss.android.ugc.aweme.im.sdk.workbench.WorkBenchCellModel;
import com.ss.android.ugc.aweme.im.sdk.workbench.WorkBenchMessage;
import java.util.List;

/* renamed from: X.0KHF, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KHF {
    public static final WorkBenchCellModel LIZ(List<WorkBenchCellModel> list) {
        boolean z;
        WorkBenchMessage cardsInfo;
        long jLongValue;
        Long timeStamp;
        Long timeStamp2;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        WorkBenchCellModel workBenchCellModel = null;
        if (z) {
            return null;
        }
        for (WorkBenchCellModel workBenchCellModel2 : list) {
            if (workBenchCellModel2.getCardType() != null && workBenchCellModel2.getCardsInfo() != null && (cardsInfo = workBenchCellModel2.getCardsInfo()) != null && cardsInfo.getTimeStamp() != null) {
                if (workBenchCellModel != null) {
                    WorkBenchMessage cardsInfo2 = workBenchCellModel.getCardsInfo();
                    long jLongValue2 = 0;
                    if (cardsInfo2 != null && (timeStamp2 = cardsInfo2.getTimeStamp()) != null) {
                        jLongValue = timeStamp2.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    WorkBenchMessage cardsInfo3 = workBenchCellModel2.getCardsInfo();
                    if (cardsInfo3 != null && (timeStamp = cardsInfo3.getTimeStamp()) != null) {
                        jLongValue2 = timeStamp.longValue();
                    }
                    if (jLongValue < jLongValue2) {
                    }
                }
                workBenchCellModel = workBenchCellModel2;
            }
        }
        return workBenchCellModel;
    }
}
