package com.bytedance.android.live.liveinteract;

import com.bytedance.android.live.base.IService;
import java.util.Set;

/* loaded from: classes52.dex */
public interface IMultiCommonService extends IService {
    boolean checkCommonSetting(Set<Integer> set);

    boolean useGalileoData();
}
