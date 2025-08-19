package com.bytedance.android.live.lynx;

import com.bytedance.android.live.base.IService;
import com.lynx.tasm.behavior.Behavior;
import java.util.List;

/* loaded from: classes26.dex */
public interface ILynxModuleService extends IService {
    List<Behavior> getBehaviorList();

    Behavior getLynxPullRefreshView();
}
