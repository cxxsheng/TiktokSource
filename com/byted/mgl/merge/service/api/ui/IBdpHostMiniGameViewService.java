package com.byted.mgl.merge.service.api.ui;

import android.content.Context;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.container.BdpAppContainer;
import com.bytedance.bdp.bdpbase.service.IBdpService;

/* loaded from: classes4.dex */
public interface IBdpHostMiniGameViewService extends IBdpService {
    void launchMiniGameView(Context context, String str, BdpAppContainer bdpAppContainer, String str2, String str3, BdpAppStatusListener bdpAppStatusListener);
}
