package com.bytedance.android.gamecp.host_api.cloudgame;

import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import java.util.List;

/* loaded from: classes35.dex */
public interface ResolutionInfoContext {
    IXPlayApiForLive.IResolutionInfo getBigClosestResolutionInfo();

    IXPlayApiForLive.IResolutionInfo getCurrentResolutionInfo();

    IXPlayApiForLive.IResolutionInfo getLowClosestResolutionInfo();

    IXPlayApiForLive.IResolutionInfo getRealResolutionInfo();

    List<IXPlayApiForLive.IResolutionInfo> getSupportResolutionInfos();

    int getVirtualType();

    void setEnableAutoResolution(boolean z);

    void switchResolutionInfo(IXPlayApiForLive.IResolutionInfo iResolutionInfo, boolean z);
}
