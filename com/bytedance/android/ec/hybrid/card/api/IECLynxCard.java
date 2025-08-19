package com.bytedance.android.ec.hybrid.card.api;

import android.view.View;
import java.util.Map;

/* loaded from: classes7.dex */
public interface IECLynxCard {
    void onLoadFailed(String str);

    void onLoadSuccess();

    View optView();

    void release();

    void updateData(ECLynxUpdateParam eCLynxUpdateParam, boolean z);

    void updateGlobalPropsByIncrement(Map<String, ? extends Object> map);

    public static final class DefaultImpls {
        public static /* synthetic */ void updateData$default(IECLynxCard iECLynxCard, ECLynxUpdateParam eCLynxUpdateParam, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    z = true;
                }
                iECLynxCard.updateData(eCLynxUpdateParam, z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateData");
        }
    }
}
