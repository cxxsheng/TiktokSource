package com.bytedance.android.live.liveinteract;

import X.C0Q6W;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public class MultiCommonService implements IMultiCommonService {
    @Override // com.bytedance.android.live.liveinteract.IMultiCommonService
    public boolean useGalileoData() {
        if (((Number) C0Q6W.LLLLLLZZ.getValue(null, C0Q6W.LIZ[200])).intValue() > 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.IMultiCommonService
    public boolean checkCommonSetting(Set<Integer> scenes) {
        Intrinsics.checkNotNullParameter(scenes, "scenes");
        if (!LiveFlavorUtils.isDouyinOrHuoshan || !scenes.contains(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()))) {
            return false;
        }
        return true;
    }
}
