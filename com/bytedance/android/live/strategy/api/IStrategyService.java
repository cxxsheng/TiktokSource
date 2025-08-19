package com.bytedance.android.live.strategy.api;

import androidx.lifecycle.LiveData;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.live.impl.StrategyService")
/* loaded from: classes16.dex */
public interface IStrategyService extends IService {
    <T> LiveData<T> getFactor(String str, T t2, boolean z, boolean z2);

    <T> T getFactor(String str, T t2, String str2, boolean z);

    CombineInfo getShotStrategy(String str);

    void init();

    boolean isSmartSDKInit();

    boolean isStrategyFactor(String str);

    void releaseCache();

    void sendLog(String str, String str2);

    void updateAnchorId(String str);

    /* loaded from: classes23.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ LiveData getFactor$default(IStrategyService iStrategyService, String str, Object obj, boolean z, boolean z2, int i, Object obj2) {
            if (obj2 == null) {
                if ((i & 4) != 0) {
                    z = true;
                }
                if ((i & 8) != 0) {
                    z2 = true;
                }
                return iStrategyService.getFactor(str, (String) obj, z, z2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFactor");
        }
    }
}
