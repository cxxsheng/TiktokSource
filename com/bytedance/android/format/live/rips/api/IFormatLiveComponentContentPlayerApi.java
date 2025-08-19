package com.bytedance.android.format.live.rips.api;

import X.C1E23;
import com.ss.android.ugc.aweme.rips.ExposeApi;
import java.util.Map;

/* loaded from: classes46.dex */
public interface IFormatLiveComponentContentPlayerApi extends ExposeApi {
    void dismissCoverLayer(boolean z);

    C1E23 getHeadLineView();

    C1E23 getOpeningChatView();

    boolean isCoverLayerVisible();

    void setCoverLayerContent(Map<String, ? extends Object> map);

    void setOpeningChatView(C1E23 c1e23);

    void showCoverLayer(boolean z);

    void stopOpeningChat();
}
