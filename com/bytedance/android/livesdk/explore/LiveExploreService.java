package com.bytedance.android.livesdk.explore;

import X.C1487190oh8;
import com.bytedance.android.livesdkapi.explore.ILiveExploreLynxFragmentCreator;
import com.bytedance.android.livesdkapi.explore.ILiveExploreService;
import com.bytedance.android.livesdkapi.explore.LiveExploreLynxCallback;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class LiveExploreService implements ILiveExploreService {
    @Override // com.bytedance.android.livesdkapi.explore.ILiveExploreService
    public ILiveExploreLynxFragmentCreator getLiveExploreLynxFragmentCreator(boolean z, LiveExploreLynxCallback liveExploreLyncCallback) {
        Intrinsics.checkNotNullParameter(liveExploreLyncCallback, "liveExploreLyncCallback");
        return new C1487190oh8(z, liveExploreLyncCallback);
    }
}
