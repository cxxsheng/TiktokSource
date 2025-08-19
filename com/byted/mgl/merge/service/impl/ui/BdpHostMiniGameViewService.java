package com.byted.mgl.merge.service.impl.ui;

import android.content.Context;
import com.byted.mgl.merge.service.api.ui.IBdpHostMiniGameViewService;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.container.BdpAppContainer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BdpHostMiniGameViewService implements IBdpHostMiniGameViewService {
    @Override // com.byted.mgl.merge.service.api.ui.IBdpHostMiniGameViewService
    public void launchMiniGameView(Context context, String str, BdpAppContainer gameContainer, String str2, String str3, BdpAppStatusListener appStatusListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gameContainer, "gameContainer");
        Intrinsics.checkNotNullParameter(appStatusListener, "appStatusListener");
    }
}
